import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.random;

public class Flapy_bird extends JPanel {
    int boardHeiht = 640;
    int boardWirth = 360;

    Flapy_bird(){
        setPreferredSize(new Dimension(boardWirth,boardHeiht));
        setBackground(Color.blue);
    }
}
