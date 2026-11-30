import java.awt.CardLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.RenderingHints;

import javax.swing.*;


/*JPanel ist die Oberklasse (Parent Class)
 * LoginPpanel ist die Unterklasse (Child Class)
 * jetzt ist es möglich die methoden von  JComponent
 */
public class LoginPanel extends JPanel {

	/* Instanz Variablen  der Klasse loginPanel
	 * Sie gehören jedem Objekt der Klasse loginPanel
	 * Sie existieren solange das Objekt existtiert 
	 * Der Konstruktor Initialisiert die InstanzVariablen (Variablen müssen vor Konsttruktor stehen 
	 * private -> OOP Kapselung nur loginPanel sarf intern dami arbeiten
	 * ander Klassen manupilieren die GUI nicht direkt
	 */
	private JButton loginButton;
	private JTextField nameField;
	
	/* static -> gehört der Klasse nicht dem Objekt 
	 * final -> unveränderlich
	 */
	private static final String PLACEHOLDER = "Enter Your Name";
	
	public LoginPanel(CardLayout cardLayout, JPanel mainPanel, GameLogic gameLogic) {
//		    super();

		setBackground(UITheme.MAINPANELS);	//Setzen Background auf UITheme. Da statisch ist brauchen wir kein Objekt um auf die Konsatnte zugreifen zu können 
		setLayout(new GridBagLayout());		// 
		
		/* Es wird ein unsichtbares Raster (Grid) mit "Zellen erstellt erstellt
		 * Jede Zelle hat ihre position: Zeilen gridx | Spalten gridy
		 * GridBagLayout braucht GridBagConstraints um zu funktionieren
		 * Constarints = Skalierungsmaße 
		 * nach add(component, gbc) können neue gbc werte festgelegt werden 
		 */
		
		GridBagConstraints gbc = new GridBagConstraints();
			gbc.gridx = 0;	//Setze die nächsten Komponenten in Zeile 0
			gbc.gridy = 0;	//setze die nächste Komponente in Spalte 0
		
			// wir rufen statische Methode aus UITheme aus um vor Konfigurierrtes Oanel zu erstellen
			//Panel hat BoxLayout
		JPanel card = UITheme.createCard();
		
		// Objekt von JLabel erstellen, welches wir danach konfigurieren 
		JLabel titleLabel1 = new JLabel("CLICKQUEST");
			titleLabel1.setFont(UITheme.TITLE);
			titleLabel1.setForeground(UITheme.TEXT);
			titleLabel1.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		//Objekt von JLabel erstellen, welches danach konfiguriert wird 
		JLabel subTitle = new JLabel ("Die Ultimative Click Challenge");
			subTitle.setFont(UITheme.LABEL);
			subTitle.setForeground(UITheme.TEXTDARKER);
			subTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

			
		// Objekt von JTextField erzeugen und konfigurieren	
		nameField = new JTextField(PLACEHOLDER);
		nameField.setMaximumSize(new Dimension(320,40));
		nameField.setAlignmentX(Component.CENTER_ALIGNMENT);

//		Wir rufen statische Methode aus UITheme aus um vorgefertigtes TextField zu erzeugen
		UITheme.styleNameField(nameField);
	
		//erzeugen einen JButton und stylen ihn dann mit der statischen Methode aus UITheme q
		loginButton = new JButton("LOGIN");
		UITheme.styleButton(loginButton, false);
		loginButton.addActionListener(e -> {			//Lambda ausdruck implementiert automatisch das Interface ActionPerformed | e ist das ActionEvent
				String playerName = nameField.getText().trim();		// holt sich ein String aus dem nameField und entfern alle führenden & nachgestellten whitespaces
				if (!playerName.isEmpty() && playerName.matches("[\\w]+")) {	//[...] erlaubte zeichen, //w -> Buchstabe a-z Ziffern 0-9, Unterstrich und (+) mindestens ein zeichen
					gameLogic.setPlayerName(playerName); // Spielernamen setzen
					cardLayout.show(mainPanel, "menu"); // Panel wechseln
					System.out.println("login succesfull");
				} else {
					JOptionPane.showMessageDialog(this, "Bitte gültigen Namen eingeben!"); 	// Wenn if bedingung nicht gegeben ist erscheint JOptionPane (Pop Up fenster)
				}
			

		});

		// Sting mit Regeln, \n ist für zeilenumbruch
		String rulesText = "Rules: \n"
				+ "- Your score is saved in Rankings \n"
				+ "- Hit the Button before it dissappears \n"
				+ "- Missing the Button costs 1 life \n"
				+ "- You will begin with 3 Lives \n"
				+ "- 0 Lives equals Game Over ";
		
		
		/*Wir erzeugen ein JTextArea duech statische Methode aus UI Theme
		 * Mehrzeiliges Textfeld (JLabel zeilenumbruch nur mit html)
		 */
		JTextArea rules = UITheme.rulesArea(rulesText);		//rules wird mit rulesText gefüllt
		rules.setMaximumSize(new Dimension(340, 120));		// keine feste größe sonder obergrenze (340 pixel breite, 120 pixel höhe)
		nameField.setAlignmentX(Component.CENTER_ALIGNMENT);// soll mittig im BoxLayout liegen

		// alles ins card Panel adden
			card.add(titleLabel1);
	        card.add(Box.createVerticalStrut(8));	// unsichtbares Abstands Element, mit fester höhe ((8) pixel)
	        card.add(subTitle);
	        card.add(Box.createVerticalStrut(18));
	        card.add(nameField);
	        card.add(Box.createVerticalStrut(8));
//	        card.add(errorLabel);
//	        card.add(Box.createVerticalStrut(10));
	        card.add(loginButton);
	        card.add(Box.createVerticalStrut(18));
	        card.add(rules);

	        add(card, gbc);	//card wird dem loginPanel übergeben, GridBagLayout liest alle werte aus  gbc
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


//loginButton.addActionListener(new ActionListener() {
//	public void actionPerformed(ActionEvent e) {