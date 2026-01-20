package modele;

import java.util.ArrayList;

/**
 * Représente une playlist contenant une liste de musiques.
 * Permet d'ajouter des musiques et d'accéder aux informations principales.
 */
public class Playlist {
    private String nom;
    private ArrayList<Musique> listmusiques;
    
    /**
     * Crée une playlist avec un nom et une liste vide de musiques.
     *
     * @param nom nom de la playlist
     */
    public Playlist(String nom) {
        this.nom = nom;
        this.listmusiques = new ArrayList<Musique>();
        
    }
    
    
    /**
     * Ajoute une musique à la playlist si elle n'est pas nulle.
     *
     * @param musique musique à ajouter
     */
    public void ajouterMusique(Musique musique) {
    	if (musique != null) {
    		listmusiques.add(musique);
    	}
    	
    }
    
    
    /**
     * Retourne la liste des musiques de la playlist.
     *
     * @return liste des musiques
     */
    public ArrayList<Musique> getMusiques(){
        return listmusiques;
    }
    
    
    /**
     * Retourne le nombre de musiques dans la playlist.
     *
     * @return taille de la liste
     */
    public int getTailleList() {
        return listmusiques.size(); //méthode de ArrayList
    }
    
    /**
     * Retourne le nom de la playlist.
     *
     * @return nom de la playlist
     */
    public String getNom() {
        return nom;
    }
    
    /**
     * Modifie le nom de la playlist.
     *
     * @param nom nouveau nom
     */
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    /**
     * Renvoie une description simple de la playlist (nombre de titres).
     *
     * @return description de la playlist
     */
    @Override
    public String toString() {
        return "Il y a " + getTailleList() + " titres dans la Playlist.";
    }

    
}
