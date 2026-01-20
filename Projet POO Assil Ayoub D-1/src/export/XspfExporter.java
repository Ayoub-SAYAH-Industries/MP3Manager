package export;

import java.io.File;
import java.io.IOException;
import modele.Playlist;
import modele.Musique;

/**
 * Exportateur de playlist au format XSPF (XML).
 * Génère un fichier compatible avec les lecteurs multimédias.
 */
public class XspfExporter extends AbstractPlaylistExporter {

    /**
     * Crée un exportateur XSPF avec l'encodage choisi.
     *
     * @param encodage encodage utilisé pour l’écriture du fichier
     */
    public XspfExporter(String encodage) {
        super(encodage);
    }

    /**
     * Exporte une playlist dans un fichier XSPF.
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
     * Génère le contenu XML de la playlist au format XSPF.
     * Chaque musique est convertie en balise track.
     *
     * @param playlist playlist à convertir
     * @return contenu XML formaté
     */
    @Override
    protected String getFormattedContent(Playlist playlist) {
        StringBuilder xml = new StringBuilder();

        xml.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        xml.append("<playlist version=\"1\" xmlns=\"http://xspf.org/ns/0/\">\n");
        
      
        xml.append("  <title>").append(escapeXml(playlist.getNom())).append("</title>\n");
        xml.append("  <trackList>\n");

        for (Musique m : playlist.getMusiques()) {
            xml.append("    <track>\n");

            
            File f = new File(m.getCheminFichier());
            xml.append("      <location>").append(f.toURI().toString()).append("</location>\n");
            xml.append("      <creator>").append(escapeXml(m.getArtiste())).append("</creator>\n");
            xml.append("      <title>").append(escapeXml(m.getTitre())).append("</title>\n");
            xml.append("      <album>").append(escapeXml(m.getAlbum())).append("</album>\n");
            
           
            long dureeMs = m.getDuree() * 1000L;
            if (dureeMs > 0) {
                xml.append("      <duration>").append(dureeMs).append("</duration>\n");
            }
            
            xml.append("    </track>\n");
        }

        xml.append("  </trackList>\n");
        xml.append("</playlist>");

        return xml.toString();
    }


    /**
     * Échappe les caractères spéciaux pour le format XML.
     *
     * @param text texte à sécuriser
     * @return texte avec caractères XML échappés
     */
    private String escapeXml(String text) {
        if (text == null) return "";
        return text.replace("&", "&amp;")
                   .replace("<", "&lt;")
                   .replace(">", "&gt;")
                   .replace("\"", "&quot;")
                   .replace("'", "&apos;");
    }
}
