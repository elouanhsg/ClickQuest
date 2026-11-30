


public final class AppConfig2 {
    private AppConfig2() {}

    // DB-Datei im Projektverzeichnis (wird erstellt, wenn nicht vorhanden)
    public static final String DB_URL = "jdbc:sqlite:clickquest.db";

    // Tabellen/Spaltennamen (damit ihr keine Tippfehler habt)
    public static final String TABLE_SCORES = "scores";
    public static final String COL_PLAYER = "player_name";
    public static final String COL_POINTS = "points";
    public static final String COL_DIFF   = "difficulty";
    public static final String COL_CREATED = "created_at";
}