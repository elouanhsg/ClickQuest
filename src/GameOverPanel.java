import java.awt.CardLayout;
import java.awt.Component;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import javax.swing.*;

public class GameOverPanel extends JPanel {

	// Instanz Variblen deklarieren -> sie gehören zur Klasse und zu jedem objekt 
	JLabel gameOverLabel;
	JButton back3;
	JLabel finalPointsLabel;
	JLabel finalDiffLabel;
	JButton ranking2;
	
	public GameOverPanel(CardLayout cardLayout, GameLogic gameLogic, JPanel mainPanel) {

		setBackground(UITheme.MAINPANELS);		// Wir nuttzen UITheme um Backround color zu stezen 

		setLayout(new GridBagLayout());			// wir nutzen GridbagLayout (erzeugt raster mit Zellen (zellen haben keine feste görße und können mehrere koomponente leichzeitig haben n))
		
		// Wir setzen die GridBagConstrains (Pflicht !!!)
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 0;

	
		// wir erzeugen ein jPanel mit der methode aus UITheme 
		JPanel card = UITheme.createCard();
		
		// erzeugen ein JLabel und designen es Mit UITheme Klassenzugriff
		gameOverLabel = new JLabel("GAME OVER");
		gameOverLabel.setFont(UITheme.TITLE);
		gameOverLabel.setForeground(UITheme.TEXT);
		gameOverLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

		
		// erzeugen ein neues JPanel mit methode aus UITheme
		JPanel finalresultHub = UITheme.resultHub();
		
		int finalPoints = gameLogic.getPoints();			// wir holen die Punkte aus der gaemLogic und übergeben sie der Instanzvariable finalPoints 
		String finalDiff = gameLogic.getDifficulty();		// Wir holen uns die Schwierigkeit aus der gameLogic und übergeben sie der InstanzVariable
		
		// erzeugen neues Jlabek Objekt und übergeben im die InstanzVariable finalPoints (wir designen sie mit zugriff auf UITheme Klasse)	
		 finalPointsLabel = new JLabel("Points: " + finalPoints);
		 finalPointsLabel.setFont(UITheme.LABEL);
		 finalPointsLabel.setForeground(UITheme.TEXTDARKER);
		 finalPointsLabel.setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 14));
		 
		 //erzeugen ein neues Jlabel und übergeben doe Instanzvariable finalDiff
		 finalDiffLabel = new JLabel("Difficulty: " + finalDiff);
		 finalDiffLabel.setFont(UITheme.LABEL);
		 finalDiffLabel.setForeground(UITheme.TEXTDARKER);
		 finalDiffLabel.setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 14));

		 // Wir adden die beiden JLabel objekte in das JPanel finalResultHub
		 finalresultHub.add(finalPointsLabel);
		 finalresultHub.add(Box.createVerticalGlue());
		 finalresultHub.add(finalDiffLabel);
		 finalresultHub.add(Box.createVerticalGlue());

		 // wir ereugen ein neues Objekt vom Typ JButton und stylen es über methoode der UiTheme Klasse 
		 ranking2 = new JButton ("Ranking");
		 UITheme.styleButton(ranking2, true);
		 ranking2.addActionListener(e -> {	// ActionListener über Lambda ausdruck
			 System.out.println("Panel switch GameOverPanel -> RankingPanel"); 	
			 cardLayout.show(mainPanel, "ranking");		// Panel switch von GamOverPanel zu RankingPanel
			 
		 });
		 
		 
		// wir erzeugen JButton Objekt und stylen ihn über methode der UITheme Klasse  
		back3 = new JButton("Back");
		UITheme.styleButton(back3, false);
		back3.addActionListener(e -> {		// ActionListener über Lambda Ausdruck
			System.out.println("Zurück zum MenuPanel(GameOverPanel");
			cardLayout.show(mainPanel, "menu");		// panel switch von GameOverPanel zu MenuPanel

		});

	//wir adden Labels, Panels und Button in das Card JPanel
	card.add(gameOverLabel);
	card.add(Box.createVerticalStrut(20));
	card.add(finalresultHub);
	card.add(Box.createVerticalStrut(20));
	card.add(ranking2);
	card.add(Box.createVerticalStrut(20));
	card.add(back3);
	
	// wir adden Das JPanel card mit den GridBagConstraints 
	add(card, gbc);
	
	}

		// Methode die  hilft die finalen Punkte anzuzeigen 
		public void refresh (GameLogic gameLogic) {
			
			finalPointsLabel.setText("Points: "+ gameLogic.getPoints());		// wir greifen auf gameLogic zu mit ihrer Methode die punkte zu holen 
			finalDiffLabel.setText("Difficulty: "+ gameLogic.getDifficulty());	// wir greifen auf gameLogic zu um mit ihrer Methode die Schwierigkeit zu holen 

		
			
		}	

}
