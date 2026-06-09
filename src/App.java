import javax.swing.*;
public class App {
    public static void main(String[] args) throws Exception {
        int boardwidth = 800;
        int boardheight = 200;
        JFrame frame = new JFrame("DINO GAME");
        // frame.setVisible(true);  
        frame.setSize(boardwidth, boardheight);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);// place window at centre of computer
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // close operation end our programe
        
        //JPanel allows to use draw and rendor graphics
         Dinosaur Dino = new Dinosaur();
         frame.add(Dino);
         frame.pack();
         frame.setVisible(true);
         Dino.requestFocus();

    }
}
