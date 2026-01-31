package practical9;

import javax.swing.*;
import java.awt.*;

public class SummaryPanel extends JPanel {
    public SummaryPanel(SoftwareCheckOut sco) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        
        add(new JLabel("Name: " + sco.getName()));
        add(new JLabel("ID: " + sco.getId()));
        add(new JLabel("Programme: " + sco.getProgramme()));
        
        add(new JLabel("Software Selected:"));
        for (String sw : sco.getSoftwareList()) {
            add(new JLabel("- " + sw));
        }
    }
}
