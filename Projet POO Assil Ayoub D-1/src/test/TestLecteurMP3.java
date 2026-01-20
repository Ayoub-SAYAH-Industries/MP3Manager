package test;

import service.LecteurMP3;
import modele.Musique;

public class TestLecteurMP3 {

    public static void main(String[] args) {

        LecteurMP3 lecteur = new LecteurMP3();

        // Tests de l'extension MP3
        System.out.println("Test null       : " + lecteur.estFichierMP3(null));
        System.out.println("Test .txt       : " + lecteur.estFichierMP3("document.txt"));
        System.out.println("Test .mp3       : " + lecteur.estFichierMP3("chanson.mp3"));

        // Test avec un fichier MP3 inexistant
        Musique m1 = lecteur.lireMusique("fichier_inexistant.mp3");
        if (m1 != null) {
            System.out.println("Fichier inexistant - Titre : " + m1.getTitre());
        } else {
            System.out.println("Fichier inexistant : lecture impossible.");
        }

        // Test avec un vrai fichier MP3 (adapter le chemin à la machine)
        String cheminReel =
                "/Users/assilregaigui/Desktop/Musique/Michael_Jackson_-_Billie_Jean.mp3";

        Musique m2 = lecteur.lireMusique(cheminReel);

        if (m2 != null) {
            System.out.println("Titre   : " + m2.getTitre());
            System.out.println("Artiste : " + m2.getArtiste());
            System.out.println("Album   : " + m2.getAlbum());
            System.out.println("Durée   : " + m2.getDuree() + " sec");
        } else {
            System.out.println("Erreur : fichier MP3 introuvable ou non valide.");
        }
    }
}
