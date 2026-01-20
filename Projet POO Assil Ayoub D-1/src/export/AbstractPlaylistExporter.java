package export;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import modele.Playlist;

/**
 * Classe abstraite servant de base aux exportateurs de playlists.
 * Elle définit le comportement commun pour écrire une playlist dans un fichier.
 */
public abstract class AbstractPlaylistExporter implements PlaylistExporter {

    
    /**
     * Encodage utilisé pour l’écriture du fichier (ex : UTF-8).
     * Permet de gérer correctement les caractères spéciaux.
     */
    private String encodage; //permet de savoir comment les caractères spéciaux (comme les accents) sont enregistrés

    
    /**
     * Constructeur de l’exportateur abstrait.
     *
     * @param encodage encodage utilisé pour l’écriture du fichier
     */
    public AbstractPlaylistExporter(String encodage) {
        this.encodage = encodage;
    }

    /**
     * Exporte une playlist vers un fichier.
     * Le contenu est formaté puis écrit dans le fichier de sortie.
     *
     * @param playlist playlist à exporter
     * @param nomFichier nom du fichier de sortie
     * @throws IOException en cas d’erreur d’écriture
     */
    @Override
    public  void exporter(Playlist playlist, String nomFichier) throws IOException {
        String contenu = getFormattedContent(playlist);
        ecrireFichier(contenu, nomFichier);
    }

    /**
     * Génère le contenu formaté de la playlist
     * La méthode est implémentée par chaque exportateur concret
     *
     * @param playlist playlist à formater
     * @return contenu de la playlist sous forme de chaîne de caractères
     */
    protected abstract String getFormattedContent(Playlist playlist); //seul l'exportateur peux avoir acces 

    
    /**
     * Écrit le contenu fourni dans un fichier en respectant l’encodage choisi.
     *
     * @param contenu texte à écrire dans le fichier
     * @param nomFichier nom du fichier de sortie
     * @throws IOException en cas d’erreur lors de l’écriture
     */
    protected void ecrireFichier(String contenu, String nomFichier) throws IOException {
        File fichier = new File(nomFichier);
        
   
        try (
            FileOutputStream fos = new FileOutputStream(fichier);
            OutputStreamWriter osw = new OutputStreamWriter(fos, Charset.forName(encodage));// Pour gérer l'encodage ex: UTF-8
            BufferedWriter bw = new BufferedWriter(osw)
        ) {
            bw.write(contenu);
            bw.flush(); //assure que la fin du fichier ne sera pas coupée
        }
    }
}
