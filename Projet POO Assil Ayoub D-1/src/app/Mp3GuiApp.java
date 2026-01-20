package app;

import gui.FenetrePrincipale;

/**
 * Classe principale de l'application en mode graphique
 * Elle sert de point d’entrée et lance la fenêtre principale
 */
public class Mp3GuiApp {

    /**
     * Méthode principale de l'application
     * Crée la fenêtre graphique et la rend visible
     *
     * @param args arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        // On crée simplement l'objet fenêtre
        FenetrePrincipale fenetre = new FenetrePrincipale();
        
        // On la rend visible
        fenetre.setVisible(true);
    }
}
