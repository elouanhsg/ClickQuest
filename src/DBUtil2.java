	import java.sql.Connection;
	import java.sql.DriverManager;
	import java.sql.SQLException;
	import java.sql.Statement;


	public final class DBUtil2 {
	    private DBUtil2() {}

	    public static Connection getConnection() throws SQLException {
	        return DriverManager.getConnection(AppConfig2.DB_URL);
	    }

	    // Beim Programmstart einmal aufrufen
	    public static void initDatabase() {
	        String sql = "CREATE TABLE IF NOT EXISTS " + AppConfig2.TABLE_SCORES + " (" +
	                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
	                AppConfig2.COL_PLAYER + " TEXT NOT NULL," +
	                AppConfig2.COL_POINTS + " INTEGER NOT NULL," +
	                AppConfig2.COL_DIFF + " TEXT NOT NULL," +
	                AppConfig2.COL_CREATED + " TEXT NOT NULL DEFAULT (datetime('now'))" +
	                ");";

	        String idx = "CREATE INDEX IF NOT EXISTS idx_scores_diff_points " +
	                "ON " + AppConfig2.TABLE_SCORES + "(" + AppConfig2.COL_DIFF + ", " + AppConfig2.COL_POINTS + " DESC);";

	        try (Connection con = getConnection();
	             Statement st = con.createStatement()) {
	            st.execute(sql);
	            st.execute(idx);
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
	}
