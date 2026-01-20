package gui;

import java.awt.Color;
import java.awt.Container;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.ImageIcon;

import modele.Musique;
import service.LecteurMP3;

@SuppressWarnings("serial")
/**
 * Fenêtre graphique permettant d'afficher les métadonnées d'un fichier MP3.
 * Affiche le titre, l'artiste, l'album, la durée et la pochette.
 */
public class Mp3MetadataGUI extends JFrame {

    private JLabel fileLabel = new JLabel("Fichier MP3 : ");
    private JTextField fileField = new JTextField(30);
    private JButton readButton = new JButton("Lecture metadonnées");

    private JLabel titleLabel = new JLabel("Titre : ");
    private JLabel artistLabel = new JLabel("Artiste : ");
    private JLabel albumLabel = new JLabel("Album : ");
    private JLabel durationLabel = new JLabel("Durée en seconde : ");

    private JTextField titleField = new JTextField(25);
    private JTextField artistField = new JTextField(25);
    private JTextField albumField = new JTextField(25);
    private JTextField durationField = new JTextField(25);

    private JLabel coverLabel = new JLabel();
    private JLabel messageLabel = new JLabel(" ");

    private Font labelFont = new Font(Font.MONOSPACED, Font.BOLD, 16);
    private Font valueFont = new Font(Font.MONOSPACED, Font.PLAIN, 16);

    private LecteurMP3 lecteur;

    /**
     * Constructeur de la fenêtre de métadonnées MP3.
     *
     * @param title titre de la fenêtre
     */
    public Mp3MetadataGUI(String title) {
        super(title);
        lecteur = new LecteurMP3();
        init();
     // IMPORTANT : Changez ceci pour ne pas tuer l'app principale
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }
    

    /**
     * Initialise les composants graphiques de la fenêtre.
     */
    private void init() {

        Container contentPane = getContentPane();
        contentPane.setLayout(new GridLayout(8, 2, 5, 5));
        contentPane.setBackground(new Color(230, 230, 250));

        // Ligne 1 : fichier
        fileLabel.setFont(labelFont);
        contentPane.add(fileLabel);
        fileField.setFont(valueFont);
        contentPane.add(fileField);

        // Ligne 2 : bouton
        contentPane.add(new JLabel(""));
        readButton.setFont(labelFont);
        readButton.setBackground(new Color(200, 200, 255));
        readButton.addActionListener(new ReadAction());
        contentPane.add(readButton);

        // Ligne 3 : titre
        addRow(contentPane, titleLabel, titleField);

        // Ligne 4 : artiste
        addRow(contentPane, artistLabel, artistField);

        // Ligne 5 : album
        addRow(contentPane, albumLabel, albumField);

        // Ligne 6 : durée
        addRow(contentPane, durationLabel, durationField);

        // Ligne 7 : pochette
        JLabel coverTitle = new JLabel("Pochette : ");
        coverTitle.setFont(labelFont);
        contentPane.add(coverTitle);
        contentPane.add(coverLabel);

        // Ligne 8 : message
        JLabel msgTitle = new JLabel("Message : ");
        msgTitle.setFont(labelFont);
        contentPane.add(msgTitle);

        messageLabel.setFont(labelFont);
        messageLabel.setForeground(Color.BLUE);
        contentPane.add(messageLabel);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setSize(900, 500);
        setVisible(true);
    }

    /**
     * Ajoute une ligne composée d’un label et d’un champ texte non éditable.
     *
     * @param pane conteneur graphique
     * @param label label à afficher
     * @param field champ de texte associé
     */
    private void addRow(Container pane, JLabel label, JTextField field) {
        label.setFont(labelFont);
        pane.add(label);

        field.setFont(valueFont);
        field.setEditable(false);
        field.setBackground(Color.WHITE);
        pane.add(field);
    }

    /**
     * Vide tous les champs d'affichage.
     */
    private void clearFields() {
        titleField.setText("");
        artistField.setText("");
        albumField.setText("");
        durationField.setText("");
        coverLabel.setIcon(null);
    }

    /**
     * Action déclenchée lors du clic sur le bouton de lecture des métadonnées.
     */
    private class ReadAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {

            String chemin = fileField.getText();
            File f = new File(chemin);

            if (!f.exists()) {
                messageLabel.setText("Fichier non trouvé.");
                messageLabel.setForeground(Color.RED);
                clearFields();
                return;
            }

            Musique m = lecteur.lireMusique(chemin);

            if (m != null) {
                titleField.setText(m.getTitre());
                artistField.setText(m.getArtiste());
                albumField.setText(m.getAlbum());
                durationField.setText(String.valueOf(m.getDuree()));

                byte[] imageBytes = lecteur.lirePochette(chemin);
                if (imageBytes != null) {
                    ImageIcon icon = new ImageIcon(imageBytes);
                    Image img = icon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
                    coverLabel.setIcon(new ImageIcon(img));
                } else {
                    coverLabel.setIcon(null);
                }

                messageLabel.setText("OK");
                messageLabel.setForeground(new Color(0, 128, 0));

            } else {
                messageLabel.setText("Not a MP3 file.");
                messageLabel.setForeground(Color.RED);
                clearFields();
            }
        }
    }
    
    
    /**
     * Lance automatiquement l’analyse d’un fichier MP3 donné.
     *
     * @param chemin chemin du fichier MP3
     */
    public void analyserFichier(String chemin) {
        fileField.setText(chemin);
        readButton.doClick();
    }
    
    

    /**
     * Point d’entrée de test pour la fenêtre de métadonnées.
     *
     * @param args arguments de la ligne de commande
     */
    public static void main(String[] args) {
        new Mp3MetadataGUI("MP3 Metadata GUI");
    }
}
