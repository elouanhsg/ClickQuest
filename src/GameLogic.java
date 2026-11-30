import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class GameLogic {

	// Instanzvariablen 
	private int lives;
	private int points;
	private boolean isPaused;
	private boolean isGameOver;
	private String playerName;
	private String difficulty = "Easy";

	// methode die den Spielernamen in der gamelogic setzt
	public void setPlayerName(String playerName) {
		this.playerName = playerName;
		System.out.println("Spielername wurde gesetzt");
	}

	public String getPlayerName() {
		System.out.println("spielername wird angezeigt");
		return playerName;
	}

	public GameLogic(String playerName) {

		this.playerName = playerName;

		resetGame();
	}

	public void startGame() {

		resetGame();
		
		isPaused = false;

	
		System.out.println("Spiel gestartet");
	}

	public void pauseGame() {

		if (!isGameOver && !isPaused) {

			isPaused = true;

			System.out.println("Game is paused");
		}
	}

	public void resumeGame() {

		if (!isGameOver && isPaused) {

			isPaused = false;



			System.out.println("game is going on");
		}
	}

	public void handleButtonClick() {


		if (isGameRunning()) {

			points++;
			
			System.out.println("Button erfolgreich geglickt");
		}
	}

	public void handleMissedClick() {

		if (!isPaused && !isGameOver && lives > 0) {
			lives--;
		}
		if (lives == 0) {
	        gameOver(); 
	   
		}
		System.out.println("Button nicht rechtzeitig geglickt");
	}

	public boolean isGameRunning() {
		System.out.println("Spiel läuft gerade");
		return (!isPaused && !isGameOver);

	}

	public boolean isGameOver() {
		System.out.println("isGameOver?" + isGameOver);
		return isGameOver;

	}

	public int getLives() {
		System.out.println("Leben wiedergegeben");
		return lives;

	}

	public int getPoints() {
		System.out.println("Punkte wiedergegeben");
		return points;
	}



	public void saveScore() {
	    // optional: leere Namen verhindern
	    if (playerName == null || playerName.isBlank()) return;

	    String sql = "INSERT INTO " + AppConfig2.TABLE_SCORES +
	            " (" + AppConfig2.COL_PLAYER + ", " + AppConfig2.COL_POINTS + ", " + AppConfig2.COL_DIFF + ") " +
	            "VALUES (?, ?, ?)";

	    try (Connection con = DBUtil2.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setString(1, playerName);
	        ps.setInt(2, points);
	        ps.setString(3, difficulty);
	        ps.executeUpdate();

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}


	   
	    
//	public void loadHighscore() { 		
//	}

	public void resetGame() {

		
		lives = 3;
		points = 0;
		isGameOver = false;
		isPaused = true;

		System.out.println("Game wurde resetted");
	}


	private void gameOver() {

		if (lives == 0) {
			saveScore();
			isGameOver = true;
			System.out.println("Spiel vorbei");
		}

	}

	public void setDifficulty(String difficulty) {		//Setter Mehode um Schwierigkeit zu setzen
		this.difficulty = difficulty;
		System.out.println("folgende Schwierigkeit ist gesetz" + difficulty);
	}

	public String getDifficulty() {			//getter Mehode für ausgewählte Schwierigkeit 
		System.out.println("folgende Schwierigkeit ist ausgewählt");
		return difficulty;
	}
	
	
	public int changeTimeToHitBtn() {		//Methode die die Dauer der Sichtbarkeit der Button wechselt 
		
		switch (difficulty) {
		 
			case "Hard" :
				System.out.println("Button Sichtbarkeit auf 700");
				return 700;
				
			case "Medium" :
				System.out.println("Button Sichtbarkeit auf 1000");
				return 1000;
				
			case "Easy" :
				default:
					System.out.println("Button Sichtbarkeit auf 1500");
					return 1500;
		}
	}
	
	
	public int changeSpawnDelayBtn() {		//Methode die Die Schenlligkeit des Buttons spaens verändert 
		
		switch (difficulty) {
		 
		case "Hard" :
			System.out.println("Button spawn auf 800");
			return 800;
			
		case "Medium" :
			System.out.println("Button spawn auf 800");

			return 1200;
			
		case "Easy" :
			default:
				System.out.println("Button spawn auf 800");
				return 1500;
	}
		
		
	}	
}
