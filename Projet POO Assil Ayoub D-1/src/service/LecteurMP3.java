package service;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.IOException;

import modele.Musique;

import com.mpatric.mp3agic.Mp3File;
import com.mpatric.mp3agic.ID3v1;
import com.mpatric.mp3agic.ID3v2;
import com.mpatric.mp3agic.InvalidDataException;
import com.mpatric.mp3agic.UnsupportedTagException;

/**
 * Service chargé de lire un fichier MP3 et d'en extraire les métadonnées.
 * Utilise la librairie mp3agic (ID3v1 / ID3v2) pour récupérer titre, artiste, album, durée, etc.
 */
public class LecteurMP3 {

    /**
     * Constructeur par défaut.
     */
    public LecteurMP3() {
        super();
    }

    /**
     * Vérifie si un fichier est bien un MP3 valide.
     * Teste l'extension puis le type MIME du fichier.
     *
     * @param cheminFichier chemin du fichier à vérifier
     * @return true si le fichier correspond à un MP3, sinon false
     */
    public boolean estFichierMP3(String cheminFichier) {
    	if (cheminFichier == null || !cheminFichier.toLowerCase().endsWith(".mp3")) {
            return false;
        }

        // 2. Vérification du type MIME (contenu réel)
        try {
            String mimeType = Files.probeContentType(Paths.get(cheminFichier));
            // On accepte audio/mpeg (standard) ou audio/mp3
            return mimeType != null && (mimeType.equals("audio/mpeg") || mimeType.equals("audio/mp3"));
        } catch (IOException e) {
            System.err.println("Erreur vérification MIME : " + e.getMessage());
            return false;
        }
    }

    /**
     * Lit un fichier MP3 et crée un objet Musique à partir de ses métadonnées.
     * Si certaines infos sont absentes, des valeurs par défaut sont appliquées.
     *
     * @param cheminFichier chemin du fichier MP3
     * @return objet Musique rempli, ou null si le fichier n'est pas valide
     */
    public Musique lireMusique(String cheminFichier) {

        if (!estFichierMP3(cheminFichier)) {
            return null;
        }

        Musique musique = new Musique(cheminFichier);

        try {
            Mp3File mp3 = new Mp3File(cheminFichier);

            // Durée en secondes
            musique.setDuree((int) mp3.getLengthInSeconds());

            if (mp3.hasId3v2Tag()) {
                ID3v2 tag = mp3.getId3v2Tag();
                musique.setTitre(tag.getTitle());
                musique.setArtiste(tag.getArtist());
                musique.setAlbum(tag.getAlbum());

            } else if (mp3.hasId3v1Tag()) {
                ID3v1 tag = mp3.getId3v1Tag();
                musique.setTitre(tag.getTitle());
                musique.setArtiste(tag.getArtist());
                musique.setAlbum(tag.getAlbum());
            }

        } catch (IOException | UnsupportedTagException | InvalidDataException e) {
            System.err.println("Erreur lecture MP3 : " + e.getMessage());
        }

        // Valeurs par défaut si manquantes
        if (musique.getTitre() == null) {
            musique.setTitre(new File(cheminFichier).getName());
        }
        if (musique.getArtiste() == null) {
            musique.setArtiste("Artiste inconnu");
        }
        if (musique.getAlbum() == null) {
            musique.setAlbum("Album inconnu");
        }

        return musique;
    }

    // 
    // NOUVELLE MÉTHODE : pochette
    // 

    /**
     * Lit la pochette (image d'album) d'un fichier MP3, si elle existe.
     * La pochette est récupérée depuis le tag ID3v2.
     *
     * @param cheminFichier chemin du fichier MP3
     * @return tableau de bytes de l'image, ou null si absente / fichier invalide
     */
    public byte[] lirePochette(String cheminFichier) {

        if (!estFichierMP3(cheminFichier)) {
            return null;
        }

        try {
            Mp3File mp3 = new Mp3File(cheminFichier);

            if (mp3.hasId3v2Tag()) {
                ID3v2 tag = mp3.getId3v2Tag();
                return tag.getAlbumImage(); // peut être null
            }

        } catch (IOException | UnsupportedTagException | InvalidDataException e) {
            System.err.println("Erreur lecture pochette : " + e.getMessage());
        }

        return null;
    }
}
