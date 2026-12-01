package view;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Objects;
import javax.swing.JLabel;
import javax.swing.Timer;

public class TimeNow {

    private static final Locale ID = Locale.forLanguageTag("id-ID");
    // Format baru untuk tampilan tanggal (atas) dan jam (bawah)
    private static final DateTimeFormatter TANGGAL_FORMAT =
            DateTimeFormatter.ofPattern("EEEE, dd-MM-yyyy", ID);
    private static final DateTimeFormatter JAM_FORMAT =
            DateTimeFormatter.ofPattern("HH:mm:ss", ID);

    private Timer timerJam;

    public String getTimeNow(String pattern) {
        return getTimeNow(pattern, Locale.getDefault());
    }

    public String getTimeNow(String pattern, Locale locale) {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern(pattern, locale));
    }


    public void startClock(JLabel tanggal, JLabel jam) {
        Objects.requireNonNull(tanggal, "tanggal label tidak boleh null");
        Objects.requireNonNull(jam, "jam label tidak boleh null");

        stopTime();

        timerJam = new Timer(1000, e -> {
            LocalDateTime now = LocalDateTime.now();
            tanggal.setText(now.format(TANGGAL_FORMAT));
            jam.setText(now.format(JAM_FORMAT));
        });
        timerJam.setInitialDelay(0);
        timerJam.start();
    }

    public void stopTime() {
        if (timerJam != null) {
            timerJam.stop();
            timerJam = null;
        }
    }
}
