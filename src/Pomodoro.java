import java.sql.*;
import java.time.LocalDateTime;

public class Pomodoro {
    Connection conn;

    Pomodoro(Connection conn) {
        this.conn = conn;
    }

    public void saveSession(int tagId, int duration, LocalDateTime startTime, LocalDateTime endTime) {
        String sql = "INSERT INTO pomodoro_session (tag_id,duration,start_time,end_time) VALUES (?,?,?,?)";
        try {
            PreparedStatement st = conn.prepareStatement(sql);

            st.setInt(1, tagId);
            st.setInt(2, duration);
            st.setTimestamp(3, Timestamp.valueOf(startTime));
            st.setTimestamp(4, Timestamp.valueOf(endTime));

            st.executeUpdate();
            System.out.println("Session Ended");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void printSession(){
        String sql =
                "SELECT ps.id, t.name, ps.duration, ps.start_time, ps.end_time " +
                        "FROM pomodoro_session ps " +
                        "JOIN tags t ON ps.tag_id = t.id";

        try {
            PreparedStatement st = conn.prepareStatement(sql);
            ResultSet rs = st.executeQuery();

            // Header
            System.out.println("+----+------------+----------+-----------------------+-----------------------+");
            System.out.println("| ID | Tag        | Duration | Start Time            | End Time              |");
            System.out.println("+----+------------+----------+-----------------------+-----------------------+");

            while (rs.next()) {
                System.out.printf(
                        "| %-2d | %-10s | %-8d | %-19s | %-19s |%n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("duration"),
                        rs.getTimestamp("start_time"),
                        rs.getTimestamp("end_time")
                );
            }

            // Footer
            System.out.println("+----+------------+----------+---------------------+-------------------------+");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
