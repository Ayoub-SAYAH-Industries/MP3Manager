package service;

import java.io.File;
import java.util.ArrayList;

/**
 * Service permettant de scanner un dossier et de trouver les fichiers MP3.
 * Le parcours est récursif (dossiers + sous-dossiers).
 */
public class ScannerRepertoire {

    
    /**
     * Lecteur utilisé pour vérifier si un fichier est bien un MP3 valide.
     */
    private LecteurMP3 lecteur = new LecteurMP3();

    
    /**
     * Liste tous les fichiers MP3 présents dans un dossier (récursivement).
     *
     * @param cheminDossier chemin du dossier à analyser
     * @return liste des chemins absolus des fichiers MP3 trouvés
     */
    public ArrayList<String> listerFichiersMP3(String cheminDossier) {
        ArrayList<String> resultat = new ArrayList<String>();
        File dossier = new File(cheminDossier);

        if (dossier.exists() && dossier.isDirectory()) {
            parcourirDossier(dossier, resultat);
        }
        return resultat;
    }

   
    /**
     * Parcourt un dossier et ajoute dans la liste résultat tous les fichiers MP3 trouvés.
     *
     * @param dossier dossier à parcourir
     * @param resultat liste dans laquelle on ajoute les chemins des MP3
     */
    private void parcourirDossier(File dossier, ArrayList<String> resultat) {
        File[] fichiers = dossier.listFiles();
        if (fichiers == null) {
            return;
        }

        for (File f : fichiers) {
            if (f.isDirectory()) {
                parcourirDossier(f, resultat); 
            } else {
                
                if (lecteur.estFichierMP3(f.getAbsolutePath())) {
                    resultat.add(f.getAbsolutePath());
                }
            }
        }
    }
}
