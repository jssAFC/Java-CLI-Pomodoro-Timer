import java.time.LocalDateTime;

public class PomodoroTimer implements Runnable {
    int timer;
    Pomodoro pomodoro;
    int tagId;

    PomodoroTimer(int timer,int tagId ,Pomodoro pomodoro) {
        this.timer = timer;
        this.tagId = tagId;
        this.pomodoro = pomodoro;
    }

    @Override
    public void run() {
        LocalDateTime start = LocalDateTime.now();
        int sessionTime = timer;
        while (sessionTime > 0) {
            System.out.println(sessionTime);
            try {
                Thread.sleep(1000);
                sessionTime--;
            } catch (Exception e) {
                System.out.println("Error Occured");
                return;
            }
        }

        if (sessionTime == 0) {
            LocalDateTime end = LocalDateTime.now();
            pomodoro.saveSession(tagId, timer, start, end);
        }

    }
}
