package export;

import java.io.IOException;
import modele.Musique;
import modele.Playlist;

/**
 * Exportateur de playlist au format M3U8.
 * Génère un fichier texte compatible avec les lecteurs multimédias.
 */
public class M3u8Exporter extends AbstractPlaylistExporter {

    
    /**
     * Crée un exportateur M3U8 avec l'encodage choisi.
     *
     * @param encodage encodage utilisé pour l’écriture du fichier
     */
    public M3u8Exporter(String encodage) {
        super(encodage); 
    }


    /**
     * Exporte une playlist dans un fichier M3U8.
     *
     * @param playlist playlist à exporter
     * @param nomFichier nom du fichier de sortie
     * @throws IOException en cas d’erreur d’écriture
     */
    @Override
    public void exporter(Playlist playlist, String nomFichier) throws IOException {
      
        String contenu = getFormattedContent(playlist);
        
       ecrireFichier(contenu, nomFichier);
    }

   
    /**
     * Génère le contenu de la playlist au format M3U8.
     * Chaque musique est décrite par sa durée, son artiste et son titre.
     *
     * @param playlist playlist à convertir
     * @return contenu formaté au format M3U8
     */
    @Override
    protected String getFormattedContent(Playlist playlist) {
        StringBuilder m3u = new StringBuilder();

        m3u.append("#EXTM3U\n");

        for (Musique m : playlist.getMusiques()) {
            m3u.append("#EXTINF:")
               .append(m.getDuree())
               .append(",")
               .append(m.getArtiste())
               .append(" - ")
               .append(m.getTitre())
               .append("\n");

            // Ligne du chemin : l'emplacement du fichier MP3
            m3u.append(m.getCheminFichier()).append("\n");
        }

        return m3u.toString();
    }
}
