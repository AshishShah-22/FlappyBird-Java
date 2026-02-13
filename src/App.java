import javax.swing.*;

public class App {
    public static void main(String[] args) throws Exception {
        int boardWirth = 360;
        int boardHeiht = 640;

        JFrame frame = new JFrame("Flappy Bird");
        frame.setSize(boardWirth, boardHeiht);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        // frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
 

        Flappybird flappybird = new Flappybird();
        frame.add(flappybird);
        frame.pack();
        flappybird.requestFocus();

        frame.setVisible(true);
        

    }
}
