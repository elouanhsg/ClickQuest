import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RankingPanel extends JPanel {

    JButton backButton2;
    private CardLayout cardLayout;
    private JPanel mainPanel;

    private JTable table;
    private JComboBox<String> diffBox;
    private JButton refreshButton;

    public RankingPanel(CardLayout cardlayout, JPanel mainpanel, GameLogic gameLogic) {

        this.cardLayout = cardlayout;
        this.mainPanel  = mainpanel;

        setBackground(UITheme.MAINPANELS);
        setLayout(new BorderLayout());

        // --- TOP HUB ---
        JPanel rankingHub = new JPanel();
        rankingHub.setBackground(UITheme.ACCENT);

        diffBox = new JComboBox<>(new String[]{"Easy", "Medium", "Hard"});
        diffBox.setFont(UITheme.LABEL);

        refreshButton = new JButton("Refresh Rankings");
        UITheme.styleButton(refreshButton, false);

        rankingHub.add(diffBox);
        rankingHub.add(Box.createHorizontalStrut(10));
        rankingHub.add(refreshButton);

        add(rankingHub, BorderLayout.NORTH);

        // --- TABLE (CENTER) ---
        String[] columns = { "Name", "Points", "Difficulty" };
        Object[][] data = loadRankingData((String) diffBox.getSelectedItem());

        table = new JTable(data, columns);
        table.setAutoCreateRowSorter(true);

        add(new JScrollPane(table), BorderLayout.CENTER);

        // --- FOOTER ---
        JPanel rankingFooter = new JPanel();
        rankingFooter.setBackground(UITheme.ACCENT);

        backButton2 = new JButton("Back to Menu");
        UITheme.styleButton(backButton2, false);
        backButton2.addActionListener(e -> {
            System.out.println("zurück zum MenuPanel (RankingPanel)");
            cardLayout.show(mainPanel, "menu");
        });

        rankingFooter.add(backButton2);
        add(rankingFooter, BorderLayout.SOUTH);

        // --- ACTIONS ---
        refreshButton.addActionListener(e -> refreshTable());
        diffBox.addActionListener(e -> refreshTable());
    }

    // Daten aus der DB lesen
    private Object[][] loadRankingData(String difficultyFilter) {
        List<Object[]> rows = new ArrayList<>();

        String sql =
                "SELECT player_name, points, difficulty " +
                "FROM scores " +
                "WHERE difficulty = ? " +
                "ORDER BY points DESC " +
                "LIMIT 50";

        try (Connection con = DBUtil2.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, difficultyFilter);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    rows.add(new Object[]{
                            rs.getString("player_name"),
                            rs.getInt("points"),
                            rs.getString("difficulty")
                    });
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return rows.toArray(new Object[0][0]);
    }

    public void refreshTable() {
        String selected = (String) diffBox.getSelectedItem();
        String[] columns = { "Name", "Points", "Difficulty" };
        Object[][] data = loadRankingData(selected);

        table.setModel(new javax.swing.table.DefaultTableModel(data, columns));
        table.setAutoCreateRowSorter(true);
    }
}