package export;

import modele.Playlist;
import java.io.IOException;

/**
 * Interface définissant le comportement commun des exportateurs de playlists.
 * Chaque implémentation permet d’écrire une playlist dans un fichier.
 */
public interface PlaylistExporter {
	
    /**
     * Exporte une playlist vers un fichier.
     *
     * @param playlist playlist à exporter
     * @param nomFichier nom du fichier de sortie
     * @throws IOException en cas d’erreur d’écriture
     */
	 public abstract void exporter(Playlist playlist, String nomFichier) throws IOException;
	 
}
