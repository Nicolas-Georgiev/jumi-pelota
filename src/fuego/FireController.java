package fuego;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FireController {
    private final FireModel model;
    private final FireView view;

    public FireController(FireModel model, FireView view) {
        this.model = model;
        this.view = view;

        Timer timer = new Timer(30, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                model.evolveTemperature();
                view.repaint();
            }
        });
        timer.start();
    }
}

