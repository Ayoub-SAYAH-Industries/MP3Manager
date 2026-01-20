package test;

import modele.Musique;
import modele.Playlist;

public class TestPlaylist {
    public static void main(String[] args) {
        
        
        Musique m1 = new Musique("/Users/assilregaigui/Desktop/Musique/Mariah_Carey_-_All_I_Want_for_Christmas_Is_You.mp3");
        Musique m2 = new Musique("/Users/assilregaigui/Desktop/Musique/Mozart_-_Lacrimosa.mp3");

        
        Playlist playlist1 = new Playlist("Mes tests");

        
        playlist1.ajouterMusique(m1);
        playlist1.ajouterMusique(m2);

       
        System.out.println(playlist1.toString()); 

        System.out.println("Contenu de la playlist:");
        for (Musique m : playlist1.getMusiques()) {
            System.out.println("-> " + m.getCheminFichier());
        }

    }
}