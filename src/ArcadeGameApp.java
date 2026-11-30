import java.awt.CardLayout;
import java.awt.Dimension;
import javax.swing.*;

public class ArcadeGameApp {

	// Programm start durch main-
	public static void main(String[] args) {

		DBUtil2.initDatabase();
		
		// Erstellt ein Programm Fenster 
		JFrame frame = new JFrame();
		frame.setTitle("Arcade Game");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);	//Default operation -> Frame schliesst auch wirklich bei lick auf das rote kruez 
		frame.setPreferredSize(new Dimension(700, 700));		// Wir setzen die frame größe 700 pixel breit und 700 pixel hoch 

		CardLayout cards = new CardLayout();		//Wir erstellen ein Layout Typ vom typ CardLayout (Java swing)
													// Es können mehrere Panels (oberflächen übereinander gestapelt werden aber nur eins kann angezeigt werden 
		//esrtellen ein Objekt vom Typ JPanel
		// Main panel welches alle die anderen Panels enthält
		JPanel mainPanel = new JPanel(cards);

		 
		/*Instanz und Objekte sind synonyme
		 * sie beschreiben das gleiche aber aus einem aderen Sichtwinkel
		 * Ein objekt beschreibt das konkrete Ding im Speicher
		 * Eine Instanz beschreibt die Beziehung zur Klasse
		 */
//	    Instanz der Spiellogik 
		GameLogic gameLogic = new GameLogic("");
		
		GameOverPanel gameOverPanel = new GameOverPanel(cards, gameLogic, mainPanel);		// Im Konstruktoor stehen die Referenzen
																							// sie werdn später mit this. im Objekt gespeichert 
		GamePanel gamePanel = new GamePanel(cards, gameLogic, mainPanel, gameOverPanel);	// es werden durch den Konstruktor keine eigenen Objekte erstellt 
		
		MenuPanel menuPanel = new MenuPanel(cards, gameLogic, mainPanel, gamePanel);		// reihenfolge des Kunstruktors der Klasse
																							// beachten		
		LoginPanel loginPanel = new LoginPanel(cards, mainPanel, gameLogic);
		
		RankingPanel rankingPanel = new RankingPanel (cards, mainPanel, gameLogic);
		
		/* mainPanel benutzt ein CardLayout
		 * add.(Component, Object)
		 * add registtiert die objekte beim cardLayout
		 * es werden keine neuen Objekte erstellt
		 */
		mainPanel.add(loginPanel, "login");
		mainPanel.add(menuPanel, "menu");
		mainPanel.add(gamePanel, "game");
		mainPanel.add(gameOverPanel, "gameOver");
		mainPanel.add(rankingPanel, "ranking");
		frame.add(mainPanel);	//mainPanel, welches alle anderen Pnels enthält wird dem JFrame hinzugefügt
		frame.revalidate();		//Swing muss das layout neu berechen 
		frame.pack();			//Fenster passt sich der röße seiner Komponenten an 
		frame.setLocationRelativeTo(null);	//Positioniert das Fenster Zentral in der mitte 
		frame.setVisible(true);				//lässt das frame sichtbar werden 
	
	
		cards.show(mainPanel, "login");

	}
}
