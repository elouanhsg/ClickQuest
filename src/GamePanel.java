import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.event.ActionEvent;
import java.util.Random;

import javax.swing.*;

public class GamePanel extends JPanel {

//	Instanz variablen der klasse GamePanel
	private JLabel pointsDisplay; // wird die Punkte anzeigen
	private JLabel livesDisplay; // wird die Leben anzeigen
	private JLabel difficultyDisplay; // wird die Schwierigkeit mit der gespeilt wird anzeigen 
	private JButton hitButton; // der Button der auftaucht und verschwindet
	private Timer spawnTimer; // Timer der den Button auftauchen lässt
	private Timer disappearTimer; // Timer der den Button verschwindet lässt
	private GameLogic gameLogic; // Game Logik
	private CardLayout cardLayout; // Damit wird zwischen den panels beibedarf switchen können 
	private JPanel mainPanel; //Panel Objekt in dem alle anderen Klassen Objkete gespeichert sind, bbrauchen wir um komform auf die anderen Panels über DardLayout zugreifen zu können 
	private JPanel centerPanel;		//als InstanzVariable  damit sie voon allen Methiden genutzt werden kann 
	private GameOverPanel gameOverPanel;	// Brauchen wir da wir eine Methode aus GamePanel benutzen 
	
	// Random wert aus  der Random Klasse (java util)
	private final Random random = new Random();

	public GamePanel(CardLayout cardLayout, GameLogic gameLogic, JPanel mainPanel, GameOverPanel gameOverPanel) {

		// Die übergeben Parameter der Klassen werden im GamePanel Objekt gespeichert 
		this.cardLayout = cardLayout;
		this.gameLogic = gameLogic; // übergebene Objekt aus dem Kunstruktor in der Klasse speichern
		this.mainPanel = mainPanel;
		this.gameOverPanel = gameOverPanel;

		setBackground(UITheme.MAINPANELS);
		setLayout(new BorderLayout()); // aufteilung des Container in 5 bereiche (Westen, Süden, Osten, Norden,
										// Zebtral)
		JPanel hud = UITheme.hudPanel();	//ertsellen neues Objekt und nutzen dafür methode aus UITheme
		
		// wir übergeben dem Label leben, punkte und schwierigkeit über die getter-Methoden der gameLogic
		livesDisplay = UITheme.hudLabel("LIVES: " + gameLogic.getLives());
		pointsDisplay = UITheme.hudLabel("POINTS: " + gameLogic.getPoints());
		difficultyDisplay = UITheme.hudLabel("Difficulty: " + gameLogic.getDifficulty());
		
		

		//Wir fügen die drei Label in ein Panel (hud) 
		hud.add(livesDisplay);
		hud.add(Box.createHorizontalGlue());
		hud.add(difficultyDisplay);
		hud.add(Box.createHorizontalGlue());
		hud.add(pointsDisplay);

		// wie übergeben das Panel hud dem GamePanel und setzen es in den "norden" (oben im Bildschirm) des BorderLayouts
		add(hud, BorderLayout.NORTH);
		
		
		/* wir entfernen Layout das default Layout (FlowLayout) = freie Positionierung und container wo wir
		 * Layout kümmert sich um ganrichts mehr 
		 * wir müssen positionierung übernehmen pixel genau über setBounds übernehemen
		 */
		centerPanel = new JPanel(null); 
		centerPanel.setOpaque(false);	// Komponente ist transparent
		add(centerPanel, BorderLayout.CENTER);	// wir fügen das centerPanel in unser GamePanel ein, im Center (Zentrum)

		
		// hitButton reinsetzen
		hitButton = new JButton("CLICK");	// wir erzeugen Objekt vom typ JButton
		UITheme.styleHitButton(hitButton);	// wir nutzen Methode aus UITheme Klasse um Button zu stylen 
		hitButton.setVisible(false); // Button ist erstmal unsichtbar
										// wenn timer startet setzen wir ihn auf Visible
		centerPanel.add(hitButton);		// wir fügen Button in panel


		hitButton.addActionListener(e -> {
			if (!hitButton.isVisible()) // gucken ob Button überhaupt sichtbar ist -> wenn nicht dann bricht methode (ActionListener ab 
				return;

			if (disappearTimer != null && disappearTimer.isRunning()) {
				disappearTimer.stop(); // falls der disappearTimer noch läuft dann stoppen
			}

			gameLogic.handleButtonClick();		// wir rufen Methode ahndleButtonClick aus gameLogic auf 
			updateDisplays();					// wir rufen privsate Hilfsmethode der Klasse GamePanel auf 

			if (gameLogic.isGameOver()) {		// Wenn in gameLogic GameOver boolean auf true ist, dann wird der Block ausgeführt, sonst wird er übersprungen 
				gameOverPanel.refresh(gameLogic);// wir übergeben  dem GameOverPanel aktuelle Daten etc aus  der gaemLogic 
				cardLayout.show(mainPanel, "gameOver");	// wir lassen uns über CardLaxout das GameOverPanel zeigen 
				return;	// wir beenden die aktuelle Methode und verhinden das der nächste Block ausgefürt wird 
			}

			hitButton.setVisible(false);		// Wir blenden den Buttton aus nach dem er geklickt wurde 

			if (gameLogic.isGameRunning()) {	// wir checken ob das Spiel überhaupt noch läuft 

				scheduleNextSpawn(centerPanel);	// wir rufen private Methode des GamePanels auf, welche die nächste Runnde vorbereitet 

			}
		});

		
		/* Wir erzeugen Objekt vom typ Timer
		 * der delay in Millisekunden ist erstmal auf 0 gesetz7 -> ändern wir später durch einen Platzhalter der durch difficulty und einer Random zahl zustande kommt 
		 * wir nutzen La,bda ActionListener der die private Methode showButtonWithTimeout() aufruft
		 */
		spawnTimer = new Timer(0, e -> showButtonWithTimeout(centerPanel)); // timer ruft methode auf

		spawnTimer.setRepeats(false); // timer darf nur einmal pro runde ablaufen

		
		setFocusable(true);		//JPanels sind nicht standartmäßig focusable -> wir erlauben dem GamePanel Fokus zu bekommen 
		setupSpaceKeyBinding();			//muss schon im Kunstruktor der Klasse aufgerufen werden damit auch drauf zugegriffen werden kann 
										// -> reagiere auf Space sobald eine Komponente in dem fenster Fokus hat
		requestFocusInWindow();			// Wir geben dem GamePanel Fokus 
										// funktioniert nur wenn Psnel sichtbar ist und Fenster Aktiv ist 
	}
	
	//Jetzt kommen die privaten Methiden des GamePanels 
	
	
	/* Methode um das Spiel von außen zu starten / nue zu starten
	 * sie wird im Mneuoanel genutzt (durch public können andere Kalssen auf die Mehtode zugreifen und sie benutzen)
	 * 
	 */
	public void startGameExtern() {
		hitButton.setVisible(false);	//Falls noch ein Button aus  vorherieger Runde sichtbar ist verscwinden lassen (Sicerheitsmaßnahmen
		updateDisplays();				// wir rufen private Methode des GamPanels auf -> HUd  wird auf den neuen Stand gebracht (Leben, schwierigkeit , Punkte 
		
			//alte timer stoppen falls sie nioch laufen (sons Würde alter und neuer Timer asynchroon Laufen und Button spawnen lassen)
		 if (spawnTimer.isRunning()) spawnTimer.stop();			
	        if (disappearTimer != null && disappearTimer.isRunning()) disappearTimer.stop(); // null= diese variable zeigt auf kein Objekt 
	        																				// ohne null würde es zu einer nullPointerException kommen 
	        																				// sagt uns falls es den Timer überhaubt gibt und falls er läuft stoppe ihn
	      
	        /* ab hier startet das S    piel wirklich
	         * berechnet zufällige Wartezeit
	         * setzt den SpawnTimer
	         * startet runde
	         */
	        scheduleNextSpawn(centerPanel);	
	
	        //Wir holen uns KeyBinding Fokus zurück falls dieser verloren gegangen ist
	        this.requestFocusInWindow();
	}
	
	/*Methode sorgt dafür das Spiel durch drücken der Space Taste pasuiert und fortgesetzt werden 
	 * 
	 */
	private void setupSpaceKeyBinding() {

		InputMap im = getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);	// InputMap sagt welche Taste welche Aktion auslöst
																		//(...) Die taste funktioniert soabld irgendeine Komponente Fokus hat
		ActionMap am = getActionMap();	// ActionMap sagt was passiert wenn eine Aktion ausgelöst wird  

		/* Taste mit Akttion verknüpfen  
		 * (KeyStroke.getKeyStroke("SPACE"), "togglePause") -> erzeugt ein KeyStroke Objekt 
		 * es representiert genaue 2Space" diese Taste 
		 * "togglePause" ist nur ein name (kann beliebig geädert werden) mit dem dann eine Aktion verknüpft wird 
		 */
		im.put(KeyStroke.getKeyStroke("SPACE"), "togglePause");

							// anonyme innere klasse 
		am.put("togglePause", new AbstractAction() {	// Wir weisen "togglePause einer Aktion zu -> new AbstctAction() -> enthält den Code der ausgeführt wird 

			// wir nutzten innere anonyme Klasse da Code zu lange für Lanbda ausdruck ist 
			@Override
			public void actionPerformed(ActionEvent e) {

				// Fall 1 spiel läuft -> pausieren 
				if (gameLogic.isGameRunning()) {
					gameLogic.pauseGame();
					spawnTimer.stop();
					if (disappearTimer != null) {	// Wenn er überhaupt exestiert (timer existiert eventuell noch garnicht  
						disappearTimer.stop(); // laufenden Button-Timeout stoppen
					}

					hitButton.setVisible(false);	// Button unsichtbar machen  da wir pausiert haben 

				// Fall 2 spiel ist pausiert ->  Spiel fortsetzen
				} else if (!gameLogic.isGameOver()) {	//Space darf kein neues Spiel starten -> wenn gameOver ist bleibt gameOver
					gameLogic.resumeGame();				// Methoden aufruf aus gameLogic -> Gamestate wechselt auf isRunning

					// neue Runde Starten / spiel Fortsetzen 
					if (gameLogic.isGameRunning()) {
						scheduleNextSpawn(centerPanel);
					}
				}
			}
		});
	}

	/* Methode bereitet nächsten Button spawn vo
	 * bekommt CenterPanel übergeben da dort der Button erscheint 
	 * Kümmert sich auschliesslich um Timing  
	 */
	private void scheduleNextSpawn(JPanel centerPanel) {

		/* falls spiel ncht läuft auch keine neue Runde
		 * Sonst neue Runde auch während Pause oder GameOver 
		 */
		if (!gameLogic.isGameRunning())
			return; 

		// GamePanel fragt gameLogic nach dem Delay in verbindung mit der ausgewählten schwierigkeit 
		int changingdelay = gameLogic.changeSpawnDelayBtn();
		
		// Über radnom addieren wir nooch eine zufällige Wartezeit berechnet
		int delay = 150 + random.nextInt(changingdelay); // Wartezeit einbauen um es spannender zu machen

		/* wir übergeben dem spawnTimer die Wartezeit 
		 * bei zuvor festgelegter Wartezeit müsste wir um Wartezeit nach jeder runde zu änder neuen Timer erstellen 
		 */
		spawnTimer.setInitialDelay(delay); 

		spawnTimer.restart(); // falls Timer läuft stppen | Delay neu setzen | Timer von vorne starten

	}

	
	/* wichtigste Methode 
	 * platziert Button zufällig und macht ihn sichtbar
	 * startet Timer und bei Miss lebensabzug 
	 */
	private void showButtonWithTimeout(JPanel centerPanel) {

		if (!gameLogic.isGameRunning())
			return; // Abbruch wenn das Spiel nicht läuft ( Methode wird von spawnTimmer aufgerufen -> verrhindert das bei Pause oder GameOver Button erscheint)

		// wir hole uns die Panel größe, nur so können wir den Buttoon zufällig im sichtbaren bereich platzieren
		int panelWidth = centerPanel.getWidth(); 
		int panelHeight = centerPanel.getHeight(); 

		// wir holen uns die Button größe -> So können wir bestimmen das der Button am ende nicht aus dem Panel ragt 
		int buttonWidth = hitButton.getWidth();
		int buttonHeight = hitButton.getHeight();

		// Falls Werte kleiner gleich null sind dann wurde Panel anch switch nooch nicht gerendert 
		if (panelWidth <= 0 || panelHeight <= 0) { 

			scheduleNextSpawn(centerPanel); // falls das Panel noch nicht gerendert ist dann nochmal versuchen
			return;

		}
		// Buttonn soll nicht am Rand Klebben | Button soll nicht halb abgeschnitten sein 
		int paddingX = 25;		// Horizontaler Sichherehitsabstand voon 25 Pixeln zum linken und rechten Rand 
		int paddingY = 25;		// Vertikaler Sichherheitsabsatnd von 25 Pixeln zum oberen und unteren Rand 
		
		
		/* Zufällige Position des Buttons berechnen 
		 * paddingX/Y + (...) -> Falls Random 0 liefert startet der button nicht am rand sondern 25 Pixel davon entfernt
		 * MaxX = PanelWidth - ButtonWidth - PaddingX
		 * MinX = Paddingx
		 * Breite des Zufallbereiches = MaxX -minX
		 *  -> PanelWidht - buttonWidht - 2 * PaddinngX
		 *  Next Int gibt wert 1, 2, 3, 4,..., 1-n (wert darf nicht negativ sein (illegalArgumetnException))
		 *  wir definieren zwei Werte für math max(1,..., 2 ...)
		 *  -> Falls wert negativ ist weill Button zu groß und Panel zu klein dann gibt Math max n=1
		 */
		int x = paddingX + random.nextInt(Math.max(1, panelWidth - buttonWidth - 2 * paddingX));
		int y = paddingY + random.nextInt(Math.max(1, panelHeight - buttonHeight - 2 * paddingY));

		hitButton.setLocation(x, y); // Positiotn festlegen mit den zuvor zufällig genereirten Werten

		hitButton.setVisible(true); // hitButton ist Visible und kann geklickt werden

		// Holen aus der GameLogic sie erlaubte zeit (abhängig von schwierigkeit) den Button zu klicken bevor er verschwindet 
		int timeToClick = gameLogic.changeTimeToHitBtn();
		
		/* Wir erstellen den disappearTimer (Swing Timer)
		 * Sein InitialDelay ist timeToClick. Danach wird Lambda ausgeführt
		 */
		disappearTimer = new Timer(timeToClick, e -> {

			if (hitButton.isVisible()) { // Falls user es nicht geschafft hat hitButoone zu klicken
				hitButton.setVisible(false); // Button ausblenden
				gameLogic.handleMissedClick(); // Auf methode der Spiellogik zugreifen (Leben verändern)
				updateDisplays(); // Anzeigen aktualisieren

				// Überprüfen ob es zu einem gameOver gekommen ist
				if (gameLogic.isGameOver()) {
					gameOverPanel.refresh(gameLogic);	// Wir füllen gamOverpanel mit Endwerten
					cardLayout.show(mainPanel, "gameOver");
					return; // Methode abbrechen
				}

				if (gameLogic.isGameRunning()) { // wenn spiel trotz miss nocch läuft also nicht GameOver

					scheduleNextSpawn(centerPanel); // neune Button spawn initialisieren 
				}
			}

		});

		disappearTimer.setRepeats(false); // timer nur einmal ausführen
		disappearTimer.start(); // disappearTimer starten
	}

	// Methode um die Punkte | schwierigkeits | Leben anzeige zu updaten 
	private void updateDisplays() {

		pointsDisplay.setText(String.valueOf(gameLogic.getPoints())); // Points aus gameLogic holen

		livesDisplay.setText(String.valueOf(gameLogic.getLives())); // Lives aus gameLogic holen

		difficultyDisplay.setText("Difficulty: " + gameLogic.getDifficulty()); // schwierigkeit  aus gameLogic 
	}

}

