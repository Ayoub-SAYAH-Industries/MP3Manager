package modele;

/**
 * Représente une musique (piste MP3) avec ses métadonnées principales.
 * Stocke le chemin du fichier, le titre, l'artiste, l'album et la durée.
 */
public class Musique {
    private String cheminFichier;
    private String titre;
    private String artiste;
    private String album;
    private int duree; // en secondes

    /**
     * Crée une musique à partir du chemin du fichier MP3.
     *
     * @param cheminFichier chemin du fichier MP3
     */
    public Musique(String cheminFichier) {
        this.cheminFichier = cheminFichier;
    }
    

    /**
     * Constructeur vide (utile si on remplit ensuite avec les setters).
     */
    public Musique() {
		super();
	}


	//LES SETTERS Pour modifier les données
    /**
     * Modifie le titre de la musique.
     *
     * @param titre nouveau titre
     */
    public void setTitre(String titre) {
    	this.titre = titre; 
    	}

    /**
     * Modifie l'artiste de la musique.
     *
     * @param artiste nouvel artiste
     */
    public void setArtiste(String artiste) { 
    	this.artiste = artiste; 
    	}

    /**
     * Modifie l'album de la musique.
     *
     * @param album nouvel album
     */
    public void setAlbum(String album) { 
    	this.album = album; 
    	}

    /**
     * Modifie la durée de la musique (en secondes).
     *
     * @param duree durée en secondes
     */
    public void setDuree(int duree) { 
    	this.duree = duree; 
    	}

    
    /**
     * Retourne le chemin du fichier MP3.
     *
     * @return chemin du fichier
     */
    public String getCheminFichier() { 
    	return cheminFichier; 
    	}

    /**
     * Retourne le titre.
     *
     * @return titre de la musique
     */
    public String getTitre() { 
    	return titre; 
    	}

    /**
     * Retourne l'artiste.
     *
     * @return artiste
     */
    public String getArtiste() { 
    	return artiste; 
    	}

    /**
     * Retourne l'album.
     *
     * @return album
     */
    public String getAlbum() { 
    	return album; 
    	}

    /**
     * Retourne la durée (en secondes).
     *
     * @return durée en secondes
     */
    public int getDuree() { 
    	return duree; 
    	}


	/**
	 * Renvoie une représentation texte des métadonnées de la musique.
	 *
	 * @return description de la musique
	 */
	@Override
	public String toString() {
		return "Musique : artiste= " + artiste + "\n 	  "
				+ "titre= " + titre + "\n 	  "
						+ "album= " + album + "\n 	  "
								+ "duree= " + duree+ "s";
	}

	
  
}
