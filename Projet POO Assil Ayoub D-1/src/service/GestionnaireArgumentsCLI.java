package service;


import java.nio.file.Path;
import java.nio.file.Paths;



/**
 * Gère l'analyse des arguments de la ligne de commande.
 * Stocke les options (-h, -d, -f, -o) et le format d'export demandé.
 */
public class GestionnaireArgumentsCLI {
	
	private String cheminFichier;
	private String cheminDossier;
	private String nomFichierSortie;
	private String formatExport;
	private boolean aideDemandee;


	/**
	 * Constructeur complet permettant d'initialiser tous les champs.
	 *
	 * @param cheminFichier chemin du fichier MP3
	 * @param cheminDossier chemin du dossier à scanner
	 * @param nomFichierSortie nom du fichier de sortie
	 * @param formatExport format d'export demandé (xspf/jspf/m3u8)
	 * @param aideDemandee true si l'aide est demandée
	 */
	public GestionnaireArgumentsCLI(String cheminFichier, String cheminDossier, String nomFichierSortie,
			String formatExport, boolean aideDemandee) {
		super();
		this.cheminFichier = cheminFichier;
		this.cheminDossier = cheminDossier;
		this.nomFichierSortie = nomFichierSortie;
		this.formatExport = formatExport;
		this.aideDemandee = aideDemandee;
	}
	
	
    /**
     * Constructeur par défaut.
     */
    public GestionnaireArgumentsCLI() {
		super();
	}


    /**
     * Analyse les arguments passés en ligne de commande.
     * Remplit les champs (fichier, dossier, sortie, format) et détecte l'aide.
     *
     * @param arguments tableau des arguments (args du main)
     */
    public void analyserArguments(String[] arguments) {
		
        if (arguments == null || arguments.length == 0) {
            System.out.println("Veuillez entrer des arguments\n" + "Exemple : -h ou --help pour Afficher l'aide");
            return;
        }

        for (int i = 0; i < arguments.length; i++) {
            String arg = arguments[i];

            if ("-h".equals(arg) || "--help".equals(arg)) {
                aideDemandee = true;
            }
            
            else if ("-d".equals(arg)) {
            	if (i + 1 < arguments.length) {
                    // AMÉLIORATION : Conversion en chemin absolu
            		this.cheminDossier = resoudreChemin(arguments[i+1]);
            		i++;
            	}
            	else {
            		System.out.println("-d nécessite un chemin de dossier après");
            		aideDemandee = true ;
            	}
            }
            
            else if("-f".equals(arg)) {  
            	if(i+1 < arguments.length) {
                    // AMÉLIORATION : Conversion en chemin absolu
            		this.cheminFichier = resoudreChemin(arguments[i+1]);
            		i++;
            	}
            	else {
            		aideDemandee = true ;
            	}
            }	
            else if("-o".equals(arg)) {
                if(i+1 < arguments.length) {
                	nomFichierSortie = arguments[i+1];
                	i++;
                	}
                else{
                	aideDemandee = true ;
                }	
            }    
            else if ("--xspf".equals(arg)) {
                    formatExport = "xspf";
            }
            else if ("--jspf".equals(arg)) {
                    formatExport = "jspf";
            }
            else if ("--m3u8".equals(arg)) {
                    formatExport = "m3u8";
            }    
        }
    }
    
    /**
     * Méthode utilitaire pour convertir un chemin (relatif ou absolu)
     * en chemin absolu normalisé.
     *
     * @param cheminBrut chemin fourni par l'utilisateur
     * @return chemin absolu normalisé (ou le chemin brut si erreur)
     */
    private String resoudreChemin(String cheminBrut) {
        try {
            // Paths.get gère "." et ".." automatiquement
            Path path = Paths.get(cheminBrut);
            // toAbsolutePath() ajoute le dossier courant si nécessaire
            
            return path.toAbsolutePath().normalize().toString(); // normalize() nettoie les ".." (ex: /a/b/../c devient /a/c)
        } catch (Exception e) {
            // En cas d'erreur (caractères invalides), on retourne le brut
            // L'erreur sera gérée plus tard lors de la lecture du fichier
            return cheminBrut;
        }
    }
    
    
    
    /**
     * Affiche l'aide d'utilisation de l'application (options disponibles).
     */
    public void afficherAide() {
        System.out.println("	Usage de Mp3PlaylistApp :\n");
        System.out.println(" -h   ou  --help    	: Afficher l'aide\n");
        System.out.println(" -d <dossier> 		: Scanner un dossier\n");
        System.out.println(" -f <fichier> 		: Lire un fichier MP3\n");
        System.out.println(" -o <fichier> 		: Nom du fichier de sortie (playlist)\n");
        System.out.println(" --xspf      		: Exporter en format XSPF\n");
        System.out.println(" --jspf      		: Exporter en format JSPF\n");
        System.out.println(" --m3u8      		: Exporter en format M3U8\n");
    }
    
    
    
    
    /**
     * Retourne le chemin du fichier MP3 (option -f).
     *
     * @return chemin du fichier
     */
    public String getCheminFichier() {
    	return cheminFichier;
    }
    
    /**
     * Retourne le chemin du dossier à scanner (option -d).
     *
     * @return chemin du dossier
     */
    public String getCheminDossier() {
    	return cheminDossier;
    }
    
    /**
     * Retourne le nom du fichier de sortie (option -o).
     *
     * @return nom du fichier de sortie
     */
    public String getNomFichierSortie() {
    	return nomFichierSortie;
    }
    
    /**
     * Retourne le format d'export demandé (--xspf, --jspf, --m3u8).
     *
     * @return format d'export
     */
    public String getFormatExport() {
        return formatExport;
    }
    
    /**
     * Indique si l'aide a été demandée (-h / --help).
     *
     * @return true si l'aide est demandée
     */
    public boolean isAideDemandee() {
    	return aideDemandee;
    }
}
