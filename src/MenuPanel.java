import java.awt.CardLayout;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.RenderingHints;
import javax.swing.*;


public class MenuPanel  extends JPanel {

//Instanz Variablen der Klasse menuPanel	
	private JButton playGame;
	private JButton ranking;
	private JButton back1;
	private GamePanel gamePanel;
	
	//Kunstroktor übergebn wir argumente die Klasse benötigt um zu funktionieren
	public MenuPanel(CardLayout cardLayout, GameLogic gameLogic, JPanel mainPanel, GamePanel gamePanel) {
		
		this.gamePanel = gamePanel;		//übergebene gamePanel Parameter werden im MenuPanel Objekt gespeichert
		
		setBackground(UITheme.MAINPANELS); 		//Hintergund auf schwarz
		
		setLayout(new GridBagLayout());	// Formatierung -> Container wird angewiesen GridBagLayout statt BorderLayout zu nutzen 
	    GridBagConstraints gbc = new GridBagConstraints();	// Wir erstellen ein Objekt gbc in dem die Regeln für das GridBagLayout gespeichert werden (Constarints Regeln) 
	  // Mit den koordianten definieren wir die Position innerhalb des Gotters von dem GridBagLayout 
	    gbc.gridx = 0;		// Die Komponennte soll in die erste Spalte (ganz links)
	    gbc.gridy = 0;		// Die Komponente soll in die erste Zeile (ganz oben)
		

	   JPanel card = UITheme.createCard();	//card aus UITheme  

	   		JLabel titlePanel = new JLabel("CLICKQUEST");  	//Objekt erstellen sonst kommt NullPointerExeption
	   		titlePanel.setAlignmentX(CENTER_ALIGNMENT);	//Richtet unseren text im Box>Layout in der Mitte aus (wird sonst automatisch links angeordnet)
	   		titlePanel.setForeground(UITheme.TEXT);	// Textfrabe aus UITheme
	   		titlePanel.setFont(UITheme.TITLE); // Schriftart aus UITheme
	
	   		
	   		//Eigenes Panel um diffLabel und dropDown nebeneinander anzuordnen 	   		 
	   		JPanel diffRow = new JPanel();
	   		diffRow.setOpaque(false);
	   		diffRow.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 0));	//Komponenten werden in Einfügreihenfolge eingeordnert (falls breite überschritte, dann neue zeile)
	   		
	   		
	   		//JLabel "Difficulty" dient nur dem design 
	   		JLabel diffLabel = new JLabel ("Difficulty: ");
	   		diffLabel.setForeground(UITheme.TEXTDARKER);
	   		diffLabel.setFont(UITheme.LABEL);
	   		
	   		
	   		String [] options ={"Easy", "Medium", "Hard"};
			JComboBox <String> dropDown = new JComboBox <>(options);	
			dropDown.setFocusable(false);	//Dadurch wird das KeyBinding auf Dropdown menu aufgehopen und linien um die einzelnen kästen verschwinden 			
			dropDown.addActionListener( e ->{
				System.out.println("ausgewählte Schwierigkeit: " + dropDown.getSelectedItem());
			});
	
			diffRow.add(diffLabel);		//JLabel wird links ins FlowLayout gepackt
			diffRow.add(dropDown);		//JComboBox wird rechts ins FlowLayout gepackt 
			
			
			//Objekte der Button ertsellen
	   		playGame = new JButton("PLAY");
	   		ranking = new JButton("RANKING");				//Objekt erstellen da sie erst nur instanz Variablen sind 
	   		back1 = new JButton("BACK TO LOGIN");
	   		
	   		// Sytsling der Button über UITheme
	   		UITheme.styleButton(playGame, true);
	   		UITheme.styleButton(ranking, false);
	   		UITheme.styleButton(back1, false);
			
			playGame.addActionListener(e -> {
				String selectedDifficulty = (String)dropDown.getSelectedItem();
				System.out.println("folgende Schwierigkeit wird an Gamepanel übergeben: " + dropDown.getSelectedItem());
				gameLogic.setDifficulty(selectedDifficulty);
				gameLogic.startGame();			//Logik und Panel neu initialisieren
				
				gamePanel.startGameExtern();	//Methoden aufruf aus dem gamePanel um das Spiel exten zu starten 
				
				cardLayout.show(mainPanel, "game");		//switch zu GamePanel
			});
			
			
			ranking.addActionListener( e -> {
				System.out.println("Panel swich MenuPanel -> RankingPanel");
				cardLayout.show(mainPanel, "ranking");	
			});

			back1.addActionListener(e -> {
				System.out.println("Panel swich MenuPanel -> LoginPanel");
				cardLayout.show(mainPanel, "login");
			});
			
			/*alle Komponenten in card Panel einfügen 
			 * Strut erzeugt ein unsichtbares Komponent mit einer höhe y und sorgt im Layout für einen konstanten Vertikalen Abstand 
			 */
			card.add(titlePanel);
			card.add(Box.createVerticalStrut(18));
			card.add(diffRow);
			card.add(Box.createVerticalStrut(18));
			card.add(playGame);
			card.add(Box.createVerticalStrut(18));
			card.add(ranking);
			card.add(Box.createVerticalStrut(18));
			card.add(back1);
			card.add(Box.createVerticalStrut(18));
			
			add(card, gbc);
	
	}
	
	@Override
	protected void paintComponent(Graphics g) {
	
			super.paintComponent(g);
		
			Graphics2D g2 = (Graphics2D) g;
		
			/*	glättet die Kanten des rahmens 
			 * 	Vllt rausnehemn wegen Konstruktor
			 */
			g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);	
	
			UITheme.drawAccentFrame(g2, getWidth(), getHeight());
	}	
}

