import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics2D;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
public class UITheme {

	/*Zentrale Farben 
	 * -> andere Klassen im gleiche Projekt können drauf zugreifen (public)
	 * -> Sind Klassenvarbiablen, heisst es gibt sie nur einmal und allem Objekte müssens ie sich teilen (static)
	 * -> Die Variablen sind Konsatnt da sie eine finale Wertzuweisung bekommen haben (final)
	 */
	public static final Color MAINPANELS = new Color (0, 0, 0);	// ändert den Hintergund (schwarz) / static final Variablen vom Typen Color
	public static final Color CARDBACKGROUND = new Color (20, 20, 26);	
	public static final Color ACCENT = new Color (90, 60, 255);		// ändert Sekundärfarbe (viollet)
	public static final Color BUTTON = new Color (40, 40, 40);		// ändert Buttonfarbe 
	public static final Color TEXT = new Color (230, 230, 240);		// ändert Textfarbe (Weiss)
	public static final Color TEXTDARKER = new Color (230, 230, 240);		// ändert Textfarbe (Weiß-Grau)
	public static final Color TEXTBLACK = new Color (0, 0, 0);
	
	public static final Font TITLE  = new Font ("SansSerif", Font.BOLD, 34);	//Schrift für Überschriften 
	public static final Font BUTTONTEXT = new Font ("SansSerif", Font.BOLD,14);	//Schrift für Button 
	public static final Font LABEL  = new Font ("SansSerif", Font.PLAIN, 14);	//Schrift für standart Text


	
	//MenuPanel
	
	
	/* erstellt ein standadisiertes Panel 
	 * gibt ein gestyltes JPanel zurück
	 */
	public static JPanel createCard () {
		
		JPanel card = new JPanel();	//Objekt von JPanel erzeugen
		card.setBackground(CARDBACKGROUND);	// setzt die Hintergrund Farbe 
		card.setLayout(new BoxLayout (card, BoxLayout.Y_AXIS));	//Erzeugt ein BoxLayout -> erstellt einen Container bei dem entschieden wird in welche richtung Komponentnen gespeichert werden 
		card.setBorder(BorderFactory.createCompoundBorder(		
				 /*Erster Parameter ist der äußere Rahmen
		         * Zweiter Parameter ist der Innere rahem / unsichbarer Absatnd 
		         */
				BorderFactory.createLineBorder(ACCENT, 2, true),// Farbe, Pixel breite des Randes, aktiviert abgerundete Ecken
				new EmptyBorder(24,32, 24, 32)	//Erzeugt unsichtbaren Rahmen: oben, links, unten, rechts 
				));
		return card;		//gibt eine fertiges JPanel card zurück
	}
	
	/* erstellt ein standadisiertes Text Feld 
	 * gibt ein gestyltes JLabek zurück
	 */
	public static JLabel titleLabel () {
	
		JLabel l = new JLabel();								// Objekt von JLabel erzeugen 
		l.setForeground(Color.WHITE);							// Textfarbe weiß
		l.setFont(TITLE);										// Schriftart anpassen
		l.setAlignmentX(Component.CENTER_ALIGNMENT);			// für das BoxLayout -> Schrift zentrieren
		return l;												// Fertiges Text Label JLabel l zurückgeben
	}

	/* stylt einen Button
	 * Da der Button mit <Logik umgehen muss wird er nicht in der Methode selber erzeugt. sondern die methode wird für einen bereits bestehenden Button angewendet
	 * Wir übergeben im Konstruktor: JButton btn (Platzhalter) und boolean primary um später zu gücken ob es ein Hauptbutton oder ein nicht so wichitger Button ist (unterschiedliche Farben)
	 */
	public static void styleButton(JButton btn, boolean primary) {
		
		
		Dimension size = new Dimension (260, 44);	// jeder Button kriegt Folgende Masse 	
		btn.setMaximumSize(size);	// damit der Button nicht zu groß wird
		btn.setPreferredSize(size);	// damit der Button nicht hzu klein wird 
		btn.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btn.setFont(BUTTONTEXT);

		// if Abfrage -> so können wir zwei buttons in einer Methode Speicher -> durch das ändern des booleans im Konstruktor wechseln wir später zwischen den zwei designs 
		if(primary) {
			btn.setBackground(ACCENT);
			btn.setForeground(Color.WHITE);
	
		}else {
			btn.setBackground(BUTTON);
			btn.setForeground(TEXTDARKER);
		}	
		
		btn.setOpaque(true);				// Dieser Button hat einen egenen Hintergund 
		btn.setFocusPainted(false);			// Deaktivierrt Rahmen der um die schrifft bei button klickt erzeugt wird 
		btn.setContentAreaFilled(true);		// Button soll mit Hintergundsfarbe gefüllt werden
		 		
		btn.setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 14));		//unsichtbarer Rahmen um den Button: oben, links, unten, rechts	
	}
	
	
	//GamePanel
		
	/*erstellt ein  JLabel 
	 * Hier kommen später noch drei weitere smallHudLabels rein
	 * Parameter im Konstruktor als Platzhalter 
	 */
	public static JLabel hudLabel(String text) {
		
		JLabel l = new JLabel (text);
		l.setForeground(TEXT);
		l.setFont(new Font ("SansSerif", Font.BOLD,16));
	return l;
	}
	
	public static JLabel smallHudLabel(String text) {
		
		JLabel l = new JLabel ();
		l.setForeground(TEXTDARKER);
		l.setFont(LABEL);
		return l;
	}
	
	public static JPanel hudPanel() {
		
		JPanel p = new JPanel();
		
		p.setOpaque(true);
		p.setBackground(new Color(114,15,20));
		p.setBorder(BorderFactory.createEmptyBorder(10,14,10,14));
		p.setLayout(new BoxLayout (p, BoxLayout.X_AXIS));
		return p;			
	}
	
	
	public static void styleHitButton(JButton btn) {
		
		btn.setSize(110,55);
		btn.setFont(new Font("SansSerif",Font.BOLD, 16));
		btn.setOpaque(true);
		btn.setContentAreaFilled(true);
		btn.setFocusPainted(false);
		btn.setBorder(BorderFactory.createLineBorder(ACCENT, 2, true));
		btn.setBackground(new Color(200, 60, 60));
		btn.setForeground(Color.WHITE);
		btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));	
		
	}	
	
	
	// LoginPanel 
	
	public static void styleNameField (JTextField t) {
		
		t.setFont(LABEL);
		t.setForeground(TEXTBLACK);			//Schriftfarbe
		t.setCaretColor(TEXT);			//ändert Farbe von weissem blinkenden strich der kommtt wenn man etwas eingeben will 		
		t.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createLineBorder(ACCENT, 1, true),
				BorderFactory.createEmptyBorder(10, 12, 10, 12)
				));
		
	}
	
	
	public static JTextArea rulesArea (String text) {
		
		/*Textfeld welches mehrzeilig und bearbeitbar ist
		 * warum? -> Mehrzeilig, text kann copy pastet werden, 
		 * JLabel -> Zeilenumbruch nur mit html tricks möglich 
		 */
		JTextArea jt = new JTextArea(text);
		jt.setEditable(false);
		jt.setFocusable(false);
		jt.setOpaque(false);
		jt.setLineWrap(true);
		jt.setWrapStyleWord(true);
		jt.setFont(LABEL);
		jt.setForeground(TEXTDARKER);

		return jt;	
	}

// GameOver
	
	
	//Panel in welches die Ergebnisse (Lives, Points, Difficulty)
	public static JPanel resultHub() {
			
		JPanel p = new JPanel();
		p.setOpaque(true);
		p.setBackground(UITheme.ACCENT);
		p.setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 14));
		p.setLayout(new BoxLayout (p, BoxLayout.X_AXIS));
		
		return p;
		
		}
	
	
	/*	METHODE  die farbige Striche im Hintergund ersceinen lässtq
	 * 	Graphics2D ist ein "Pinsel".
	 * Kommt aus der Swing Komponente die die panitComponent-Methode bereitstellt
	 * w und h stehen für widht (breite) und height (höhe)
	 */
	public static void drawAccentFrame (Graphics2D g2, int w, int h) {
			
		g2.setColor(ACCENT);				//Frabe des Pinsels
		g2.setStroke(new BasicStroke(2f));	//breite des striches / 2 Pixel (f = float)
		g2.drawRoundRect(20, 20, w - 40, h - 40, 20, 20);
		/*Methode die Rechteck mit abgerundeten ecken malt
		 * (20, 20, ...) -> wir starten (x,y) pixel vom oberen rand entfernt 
		 * (...,w-40,...) -> breite des Rahmens wenn links 20 dann auch rechts zwanzig 20+20=40
		 * (...,h-40,...) -> höhe das gleiche prinzip wenn oben 20 dann unten 20, 20+20=40
		 * (...,...,...,20,20) -> stärke der abrundung. Umso höher die Zahl, desto abgerundeter
		 */
	}}
	
	
	 