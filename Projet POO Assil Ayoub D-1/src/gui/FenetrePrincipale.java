package gui;

import java.awt.BorderLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.util.ArrayList;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;

import service.*;
import modele.*;
import export.*;

@SuppressWarnings("serial")
/**
 * Fenêtre principale de l'application graphique.
 * Permet de scanner un dossier MP3, afficher les musiques et exporter une playlist.
 */
public class FenetrePrincipale extends JFrame {

    // Modèle de données pour le tableau (Colonnes : Titre, Artiste, Durée)
    private DefaultTableModel modele = new DefaultTableModel(new String[]{"Titre", "Artiste", "Durée"}, 0);
    
    // Nos services
    private ScannerRepertoire scanner = new ScannerRepertoire();
    private LecteurMP3 lecteur = new LecteurMP3();
    
    // Liste pour garder les objets Musique en mémoire (utile pour l'export et les détails)
    private ArrayList<Musique> maPlaylist = new ArrayList<>();

    /**
     * Constructeur de la fenêtre principale.
     * Initialise l'interface graphique et les actions utilisateur.
     */
    public FenetrePrincipale() {
        super("MP3 Manager");
        setSize(800, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centrer à l'écran

        // --- 1. BARRE D'OUTILS (HAUT) ---
        JButton btnOuvrir = new JButton("Ouvrir Dossier");
        JButton btnExport = new JButton("Exporter");
        
        btnOuvrir.setToolTipText("Scanner un dossier contenant des fichiers MP3");
        btnExport.setToolTipText("Exporter la playlist dans un fichier");

        
        JPanel panelHaut = new JPanel();
        panelHaut.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        panelHaut.add(btnOuvrir);
        panelHaut.add(btnExport);
        add(panelHaut, BorderLayout.NORTH);

        // --- 2. TABLEAU (CENTRE) ---
        // On crée une JTable non éditable
        JTable table = new JTable(modele) {
            public boolean isCellEditable(int row, int col) { return false; }
        };
        table.setAutoCreateRowSorter(true);

        
        // Gestion du Double-Clic pour ouvrir les détails
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) { // Double clic
                    int row = table.getSelectedRow();
                    if (row != -1) {
                        Musique m = maPlaylist.get(row);
                        ouvrirDetails(m.getCheminFichier());
                    }
                }
            }
        });
        
        // Ajout du tableau dans un ascenseur (scroll)
        add(new JScrollPane(table), BorderLayout.CENTER);

        // --- 3. ACTIONS DES BOUTONS ---
        
        // Action : SCANNER UN DOSSIER
        btnOuvrir.addActionListener(e -> {
        	

            JFileChooser ch = new JFileChooser();
            ch.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
            if (ch.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                charger(ch.getSelectedFile());
            }
        });

        // Action : EXPORTER LA PLAYLIST
        btnExport.addActionListener(e -> {
            if (maPlaylist.isEmpty()) {
                JOptionPane.showMessageDialog(this, "La liste est vide !");
                return;
            }
            
            JFileChooser ch = new JFileChooser();
            ch.setSelectedFile(new File("ma_playlist.xspf")); // Nom par défaut
            
            // Filtres pour choisir le format
            ch.setFileFilter(new FileNameExtensionFilter("Fichier XSPF (*.xspf)", "xspf"));
            ch.addChoosableFileFilter(new FileNameExtensionFilter("Fichier M3U8 (*.m3u8)", "m3u8"));
            ch.addChoosableFileFilter(new FileNameExtensionFilter("Fichier JSPF (*.jspf)", "jspf"));

            if (ch.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                sauvegarder(ch.getSelectedFile());
            }
        });

        setVisible(true);
    }

    /**
     * Charge les fichiers MP3 d'un dossier sélectionné.
     * Met à jour le tableau graphique et la playlist interne.
     *
     * @param dir dossier à analyser
     */
    private void charger(File dir) {
        modele.setRowCount(0); // Vide le tableau graphique
        maPlaylist.clear();    // Vide la liste mémoire
        
        ArrayList<String> fichiers = scanner.listerFichiersMP3(dir.getAbsolutePath());
        
        for (String path : fichiers) {
            Musique m = lecteur.lireMusique(path);
            if (m != null) {
                maPlaylist.add(m);
                modele.addRow(new Object[]{m.getTitre(), m.getArtiste(), m.getDuree() + "s"});
            }
        }
    }

   
    /**
     * Exporte la playlist actuelle dans un fichier choisi par l'utilisateur.
     * Le format est déterminé par l'extension du fichier.
     *
     * @param fichier fichier de sortie
     */
    private void sauvegarder(File fichier) {
        try {
            Playlist p = new Playlist("Ma Sélection");
            for(Musique m : maPlaylist) p.ajouterMusique(m);

            String nom = fichier.getName().toLowerCase();
            PlaylistExporter exporter;

            
            if (nom.endsWith(".m3u8")) {
                exporter = new M3u8Exporter("UTF-8");
            } else if (nom.endsWith(".jspf")) {
                exporter = new JspfExporter("UTF-8");
            } else {
                exporter = new XspfExporter("UTF-8");
                if (!nom.endsWith(".xspf")) {
                    fichier = new File(fichier.getAbsolutePath() + ".xspf");
                }
            }

            exporter.exporter(p, fichier.getAbsolutePath());
            JOptionPane.showMessageDialog(this, "Export réussi !");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erreur : " + ex.getMessage());
        }
    }

    /**
     * Ouvre une fenêtre affichant les métadonnées détaillées d’un fichier MP3.
     *
     * @param chemin chemin du fichier MP3 sélectionné
     */
    private void ouvrirDetails(String chemin) {
        // Crée la fenêtre, lance l'analyse et l'affiche
        Mp3MetadataGUI details = new Mp3MetadataGUI("Détails");
        details.analyserFichier(chemin); // Méthode à ajouter dans Mp3MetadataGUI
        details.setVisible(true);
    }
}
