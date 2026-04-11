# java-BatailleNavale

## Description

Bataille Navale is a Java implementation of the classic Battleship strategy game.

The project demonstrates object-oriented programming concepts such as abstraction, inheritance, polymorphism, and separation between game logic and graphical interface.

Players place ships on a grid and take turns attacking coordinates to find and destroy the opponent’s fleet.
The game supports different types of players, including automated players and graphical interface players.

## Project Structure
```
BatailleNavale.java        → main class, launches the game
Coordonnee.java            → represents coordinates on the grid
Navire.java                → ship model

GrilleNavale.java          → game logic for the grid
GrilleGraphique.java       → graphical grid display
GrilleNavaleGraphique.java → graphical version of naval grid

Joueur.java                → abstract player class
JoueurAvecGrille.java      → player with personal grid
JoueurTexte.java           → player using text interface
JoueurGraphique.java       → player using GUI
JoueurAuto.java            → automatic player (AI)

FenetreJoueur.java         → graphical window for the player
```


## Game Rules
Each player has a grid containing several ships.
Ships occupy multiple consecutive cells either horizontally or vertically.
Players take turns attacking coordinates on the opponent's grid.
The game indicates whether the attack is:
Hit
Miss
Ship sunk
The first player to sink all opponent ships wins.


## Compilation

Compile all files:

```bash
javac *.java
```

Execution

Run the program:

```bash
java BatailleNavale
```
