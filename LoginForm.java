import javax.swing.*;
import java.awt.event.*;

public class LoginForm implements ActionListener {

    JFrame frame = new JFrame();

    JLabel label1 = new JLabel("Username:");
    JLabel label2 = new JLabel("Password:");

    JTextField userField = new JTextField();
    JPasswordField passField = new JPasswordField();

    JButton btn = new JButton("Login");

    public void initializeGUI() {

        frame.setTitle("Login");
        frame.setSize(300, 200);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        label1.setBounds(20, 20, 80, 30);
        frame.add(label1);

        userField.setBounds(110, 20, 150, 30);
        frame.add(userField);

        label2.setBounds(20, 70, 80, 30);
        frame.add(label2);

        passField.setBounds(110, 70, 150, 30);
        frame.add(passField);

        btn.setBounds(90, 120, 100, 30);
        btn.addActionListener(this);
        frame.add(btn);

        frame.setVisible(true);
    }
    
   
    public void khaledKhttab() {
        JOptionPane.showMessageDialog(null, "Welcome Khaled Khttab!");
    }
    
    public void khaledMohamed() {
        JOptionPane.showMessageDialog(null, "Welcome Khaled Mohamed!");
    }
    
    public void kirollos() {
        JOptionPane.showMessageDialog(null, "Welcome Kirollos!");
    }

    public void shawkat() {
        JOptionPane.showMessageDialog(null, "Welcome Shawkat!");
    }
    
    
    public void ENGMagy() {
        JOptionPane.showMessageDialog(null, "Welcome ENG/Magy!");
    }
    

    @Override
    public void actionPerformed(ActionEvent e) {

        String user = userField.getText();
        String pass = new String(passField.getPassword());

        if (user.equals("ENG Magy") && pass.equals("6202"))
       	ENGMagy();
        
         if (user.equals("Khaled") && pass.equals("khaled khttab"))
           khaledKhttab();
            
            else if(user.equals("khaled") && pass.equals("khaled mohamed"))
            		khaledMohamed();

         else if (user.equals("Kirollos") && pass.equals("kirollos"))
              kirollos();

        else if (user.equals("Shawkat") && pass.equals("shawkat")) 
                 shawkat();

          else {

            JOptionPane.showMessageDialog(null,
                    "Wrong username or password!");
        }
    }

    public static void main(String[] args) {

        LoginForm obj = new LoginForm();
        obj.initializeGUI();
    }
}
