package export;

import java.io.IOException;
import modele.Musique;
import modele.Playlist;

/**
 * Exportateur de playlist au format JSPF (JSON).
 * Transforme une playlist en contenu JSON puis l'écrit dans un fichier.
 */
public class JspfExporter extends AbstractPlaylistExporter {


    /**
     * Crée un exportateur JSPF avec l'encodage choisi.
     *
     * @param encodage encodage utilisé pour l’écriture du fichier (ex : UTF-8)
     */
    public JspfExporter(String encodage) {
        super(encodage); 
    }

    
    /**
     * Exporte la playlist vers un fichier JSPF.
     * Le contenu est généré en JSON puis écrit dans le fichier.
     *
     * @param playlist playlist à exporter
     * @param nomFichier fichier de sortie
     * @throws IOException en cas d’erreur d’écriture
     */
    @Override
    public void exporter(Playlist playlist, String nomFichier) throws IOException {
       
        String contenu = getFormattedContent(playlist);
        
       
        ecrireFichier(contenu, nomFichier); 
    }

    /**
     * Génère la représentation JSON (JSPF) d’une playlist.
     * Chaque musique est convertie en objet avec location, creator, title et duration.
     *
     * @param playlist playlist à convertir
     * @return contenu JSON au format JSPF
     */
    @Override
    protected String getFormattedContent(Playlist playlist) {
        StringBuilder json = new StringBuilder();

        json.append("{\n  \"playlist\": {\n");
        json.append("    \"title\": \"").append(playlist.getNom()).append("\",\n");
        json.append("    \"track\": [\n");

        for (int i = 0; i < playlist.getMusiques().size(); i++) {
            Musique m = playlist.getMusiques().get(i);
            json.append("      {\n");
            json.append("        \"location\": \"").append(m.getCheminFichier()).append("\",\n");
            json.append("        \"creator\": \"").append(m.getArtiste()).append("\",\n");
            json.append("        \"title\": \"").append(m.getTitre()).append("\",\n");
            json.append("        \"duration\": ").append(m.getDuree() * 1000).append("\n");
            json.append("      }");
            
            if (i < playlist.getMusiques().size() - 1) {
                json.append(",");
            }
            json.append("\n");
        }

        json.append("    ]\n  }\n}");
        return json.toString();
    }
}
