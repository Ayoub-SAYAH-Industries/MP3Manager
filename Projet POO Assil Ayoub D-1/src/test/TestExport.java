package test;

import java.io.IOException;
import modele.Musique;
import modele.Playlist;
import export.XspfExporter;
import export.JspfExporter;
import export.M3u8Exporter;

/**
 * Classe de test pour vérifier l'export des playlists.
 * Crée une playlist manuellement puis génère des fichiers XSPF, JSPF et M3U8.
 */
public class TestExport {

    /**
     * Point d'entrée du test.
     * Construit une playlist avec quelques musiques et lance les exports.
     *
     * @param args arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        
        Playlist maPlaylist = new Playlist("Ma Selection");

        Musique m1 = new Musique("C:/Musique/pnl_au_dd.mp3");
        m1.setTitre("Au DD");
        m1.setArtiste("PNL");
        m1.setAlbum("Deux Frères");
        m1.setDuree(240); 

        Musique m2 = new Musique("C:/Musique/michael_jackson.mp3");
        m2.setTitre("Smooth Criminal");
        m2.setArtiste("Michael Jackson");
        m2.setDuree(257);

     
        maPlaylist.ajouterMusique(m1);
        maPlaylist.ajouterMusique(m2);


        try {
           
            XspfExporter xspf = new XspfExporter("UTF-8");
            xspf.exporter(maPlaylist, "test_vlc.xspf");
            
           
            JspfExporter jspf = new JspfExporter("UTF-8");
            jspf.exporter(maPlaylist, "test_web.jspf");

            
            M3u8Exporter m3u = new M3u8Exporter("UTF-8");
            m3u.exporter(maPlaylist, "test_mobile.m3u8");

            System.out.println(" Succès ! Les 3 fichiers ont été créés à la racine du projet.");

        } catch (IOException e) {
            System.err.println(" Erreur E/S : " + e.getMessage());
        }
    }
}
