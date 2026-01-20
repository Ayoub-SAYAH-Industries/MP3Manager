Projet MP3 – Métadonnées et Playlists

—>Informations générales

Projet réalisé dans le cadre du module Programmation Orientée Objet / Java  
Licence 2 Informatique – CY Cergy Paris Université

Étudiants :  
- Assil REGAIGUI 
- Ayoub SAYAH

Groupe de TD : TD D1

---

—>Description du projet

Cette application permet de manipuler des fichiers musicaux au format MP3.  
Elle offre la possibilité d’extraire les métadonnées d’un fichier MP3, de parcourir un dossier contenant des fichiers MP3 et de générer une playlist à partir des fichiers trouvés.

L’application peut être utilisée en mode console (CLI) ou en mode graphique (GUI).

---

—>Prérequis

- Java SE 21 (ou version compatible)
- Un dossier contenant des fichiers MP3

---

—>Utilisation – Mode console (CLI)

L’application se lance depuis un terminal avec la commande suivante :


—>Options disponibles

java -jar cli.jar -h  
Affiche l’aide et la liste des options disponibles.

java -jar cli.jar -f <chemainAbsolu>
ou : java -jar cli.jar -f <cheminRelatif> 
ou : java -jar cli.jar -f <fichier.mp3>

Analyse un fichier MP3 et affiche ses métadonnées dans la console.

Exemple :

java -jar cli.jar -d <dossier>
Parcourt un dossier et l’ensemble de ses sous-dossiers afin de rechercher les fichiers MP3 et d’afficher le nombre de musiques présente dans le dossier .

Exemple :

--xspf 
Indique que la playlist doit être générée au format XSPF.

-o <fichier_sortie> 
Permet de sauvegarder la playlist générée dans un fichier.

Exemple :

java -jar cli.jar -d ./Musique/ --xspf -o playlist.xspf

—>Remarques

- Les options -f et -d sont exclusives.
- Si aucun paramètre n’est fourni, un message d’erreur est affiché.
- Si un dossier est passé avec l’option -f, le programme affiche une erreur.
- Seuls les fichiers MP3 sont pris en compte lors de l’exploration des dossiers.

---

—>Utilisation – Mode graphique (GUI)

L’interface graphique se lance avec la commande suivante :

java -jar gui.jar

En mode graphique, l’utilisateur peut :
- parcourir un dossier contenant des fichiers MP3
- afficher les principales métadonnées d’un fichier MP3
- générer une playlist à partir des fichiers sélectionnés
- sauvegarder une playlist au format XSPF

---

—>Formats supportés

- Fichiers audio : MP3  
- Format de playlist : XSPF,JSPF,M3U8

---

—>Conclusion

Ce projet met en œuvre les principes de la programmation orientée objet en Java.

---
