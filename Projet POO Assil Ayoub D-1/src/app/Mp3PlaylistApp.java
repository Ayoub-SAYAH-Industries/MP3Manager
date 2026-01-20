package app;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

import export.JspfExporter;
import export.M3u8Exporter;
import export.PlaylistExporter;
import export.XspfExporter;
import modele.Musique;
import modele.Playlist;
import service.GestionnaireArgumentsCLI;
import service.LecteurMP3;
import service.ScannerRepertoire;

/**
 * Application principale en mode console.
 * Permet d'analyser un fichier MP3 ou un dossier, puis de générer une playlist exportable.
 */
public class Mp3PlaylistApp {

    /**
     * Point d'entrée de l'application en ligne de commande.
     * Gère les options (-h, -f, -d, export) et lance les traitements associés.
     *
     * @param args arguments de la ligne de commande
     */
    public static void main(String[] args) {

        GestionnaireArgumentsCLI gestionnaire = new GestionnaireArgumentsCLI();
        gestionnaire.analyserArguments(args);

        //AIDE
        if (gestionnaire.isAideDemandee()) {
            gestionnaire.afficherAide();
            return;
        }

        //ANALYSE D'UN FICHIER MP3 (-f)
        if (gestionnaire.getCheminFichier() != null) {
            LecteurMP3 lecteur = new LecteurMP3();
            Musique m = lecteur.lireMusique(gestionnaire.getCheminFichier());

            if (m != null) {
                System.out.println("Titre   : " + m.getTitre());
                System.out.println("Artiste : " + m.getArtiste());
                System.out.println("Album   : " + m.getAlbum());
                System.out.println("Durée   : " + m.getDuree() + " sec");
            }else {
                System.err.println("Erreur : Le fichier n'est pas un MP3 valide ou est introuvable.");
                System.err.println("Vérifiez l'extension et le format du fichier.");
            }
            return;
            }

        //ANALYSE D'UN DOSSIER (-d)
        if (gestionnaire.getCheminDossier() == null) {
            System.out.println("Erreur : aucun dossier spécifié. Utilisez -d <dossier> ou -h.");
            return;
        } else {
        	File dossierVerif = new File(gestionnaire.getCheminDossier());
        	if(!dossierVerif.exists() || !dossierVerif.isDirectory()) {
        		System.err.println("Erreur : Le dossier spécifié n'existe pas ou n'est pas un dossier : " + gestionnaire.getCheminDossier());
        		return;
        	}
        }

        ScannerRepertoire scanner = new ScannerRepertoire();
        ArrayList<String> cheminsTrouves = scanner.listerFichiersMP3(gestionnaire.getCheminDossier());

        // Cas : -d seul → afficher le nombre de musiques
        if (gestionnaire.getNomFichierSortie() == null) {
            System.out.println("Nombre de fichiers MP3 trouvés : " + cheminsTrouves.size());
            return;
        }

        //CONSTRUCTION DE LA PLAYLIST
        Playlist playlist = new Playlist("Ma Playlist Générée");

        for (String path : cheminsTrouves) {
            Musique musique = new Musique(path);
            playlist.ajouterMusique(musique);
        }

        Iterator<Musique> it = playlist.getMusiques().iterator();
        while (it.hasNext()) {
            Musique m = it.next();
            System.out.println("Ajouté : " + m.getCheminFichier());
        }

        //CHOIX DE L'EXPORTATEUR 
        PlaylistExporter monExporter;
        String format = gestionnaire.getFormatExport();
        String nomSortie = gestionnaire.getNomFichierSortie();

        if (nomSortie == null) {
            nomSortie = "playlist_generee";
        }

        if ("xspf".equals(format)) {
            monExporter = new XspfExporter("UTF-8");
            if (!nomSortie.endsWith(".xspf")) {
                nomSortie += ".xspf";
            }

        } else if ("jspf".equals(format)) {
            monExporter = new JspfExporter("UTF-8");
            if (!nomSortie.endsWith(".jspf")) {
                nomSortie += ".jspf";
            }

        } else { // format par défaut : m3u8
            monExporter = new M3u8Exporter("UTF-8");
            if (!nomSortie.endsWith(".m3u8")) {
                nomSortie += ".m3u8";
            }
        }

        
        //VÉRIFICATION FICHIER EXISTANT
        File fichierSortie = new File(nomSortie);
        
        // Sécurité : On vérifie si le fichier existe déjà pour ne pas l'écraser
        if (fichierSortie.exists()) {
            System.err.println("Erreur : le fichier '" + fichierSortie.getAbsolutePath() + "' existe déjà.");
            System.out.println("Veuillez choisir un autre nom ou supprimer le fichier existant.");
            return;
        }

        //EXPORT
        try {
            // On lance l'export vers le chemin choisi par l'utilisateur
            monExporter.exporter(playlist, fichierSortie.getAbsolutePath());
            System.out.println("Succès ! Playlist générée ici : " + fichierSortie.getAbsolutePath());

        } catch (IOException e) {
            System.err.println("Erreur d'écriture : " + e.getMessage());
        }
   }
}
