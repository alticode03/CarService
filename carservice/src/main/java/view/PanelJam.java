package view;

import java.awt.Font;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class PanelJam extends JPanel {

    private final JLabel labelTanggal = new JLabel("", SwingConstants.RIGHT);
    private final JLabel labelJam = new JLabel("", SwingConstants.RIGHT);
    private final TimeNow timeNow = new TimeNow();

    public PanelJam() {
        setOpaque(false);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        Font font = new Font("Segoe UI", Font.PLAIN, 18);
        labelTanggal.setFont(font);
        labelJam.setFont(font);
        labelTanggal.setAlignmentX(RIGHT_ALIGNMENT);
        labelJam.setAlignmentX(RIGHT_ALIGNMENT);

        add(labelTanggal);
        add(labelJam);
    }

    @Override
    public void addNotify() {
        super.addNotify();
        timeNow.startClock(labelTanggal, labelJam);
    }

    @Override
    public void removeNotify() {
        timeNow.stopTime();
        super.removeNotify();
    }
}