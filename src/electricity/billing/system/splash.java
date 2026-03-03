package electricity.billing.system;

import javax.swing.*;
import java.awt.*;

public class splash extends JFrame {
    splash(){
        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/splash/Splash.jpg"));
        Image imageOne = imageIcon.getImage().getScaledInstance(600, 400, Image.SCALE_DEFAULT);
        ImageIcon imageIcon2 = new ImageIcon(imageOne);

        // Create label and add image
        JLabel imageLabel = new JLabel(imageIcon2);

        add(imageLabel);
        setSize(400,400); //frame size
        setLocation(300,100);  //set location of frame
        setVisible(true);           // to visible
        try{
            Thread.sleep(3000); //frame will close after 3 sec
            setVisible(false);
            new Login();

        }catch (Exception e ){
            e.printStackTrace();
           // system.out.println(e);  type sout for shortcut
        }
    }

    public static void main(String[] args) {
        new splash();
    }
}
