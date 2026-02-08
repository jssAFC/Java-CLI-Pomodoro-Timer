import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\nAvailable Commands:");
        System.out.println("-> Type 'start' to begin the timer");
        System.out.println("-> Type 'create' to add a new tag");
        System.out.println("-> Type 'view' to see your tags");
        System.out.println("-> Type 'stats' to view your statistics");
        System.out.println("-> Type 'help' to see avaliable commandsstats");
        System.out.println("-> Type 'end' to exit");

//        DB Connection
        Connection conn = Database.connect();
        Tag tag = new Tag(conn);
        Pomodoro pomodoro = new Pomodoro(conn);

        while (true) {
            System.out.print("\nEnter command: ");
            String userChoice = sc.nextLine();
            switch (userChoice) {
                case "start":
                    String name = sc.nextLine();
                    String sql = "SELECT id FROM tags WHERE name = ?";
                    int tagId=1;
                    try {
                        PreparedStatement st = conn.prepareStatement(sql);
                        st.setString(1, name);
                        ResultSet rs = st.executeQuery();
                        rs.next();
                        tagId = rs.getInt("id");
                    } catch (SQLException e) {
                        System.out.println("Tag Not Found");
                    }
                    PomodoroTimer timer = new PomodoroTimer(25, tagId, pomodoro);
                    Thread  t = new Thread(timer);
                    t.start();
                    System.out.println("Timer Started");
                    break;
                case "create":
                    System.out.println("Enter Tag Name");
                    String tagName = sc.nextLine();
                    tag.createTag(tagName);
                    break;
                case "view":
                    tag.fetchTags();
                    break;
                case "stats":
                    System.out.println("View Statistics");
                    pomodoro.printSession();
                    break;
                case "help":
                    System.out.println("\nAvailable Commands:");
                    System.out.println("-> Type 'start' to begin the timer");
                    System.out.println("-> Type 'create' to add a new tag");
                    System.out.println("-> Type 'view' to see your tags");
                    System.out.println("-> Type 'stats' to view your statistics");
                    System.out.println("-> Type 'help' to see avaliable commands");
                    System.out.println("-> Type 'end' to exit");
                    break;
                case "end":
                    System.out.println("Timer Closed");
                    sc.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid Input");
                    break;
            }
        }
    }
}
