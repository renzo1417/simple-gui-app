package LogInForm;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginForm extends JFrame {
    private JTextField userNameTextField;
    private JTextField passwordTextField;
    private JButton LoginButton;
    private JLabel textLabel1;
    private JLabel textLabel2;

    public LoginForm(){
        userNameTextField.setName("userNameTextField");
        passwordTextField.setName("passwordTextField");
        LoginButton.setName("loginButton");

        LoginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleLogin();
            }
        });
    }

    public void handleLogin(){
        String userName = userNameTextField.getText();
        String password = passwordTextField.getText();

        JDialog statusDialog = new JDialog();
        statusDialog.setTitle("Status");
        statusDialog.setSize(200, 100);
        statusDialog.setLocationRelativeTo(null);
        statusDialog.setLayout(new java.awt.FlowLayout());
        statusDialog.setName("statusDialog");

        JLabel messageLabel = new JLabel();
        messageLabel.setName("messageLabel");

        if(userName.equals("admin") && password.equals("admin")){
            messageLabel.setText("Login Successful");
        }else{
            messageLabel.setText("Login Failed");
        }

        statusDialog.add(messageLabel);
        statusDialog.setVisible(true);
    }

    public static void main(String[] args){
        JFrame frame = new JFrame("Login Form");
        frame.setContentPane(new LoginForm().userNameTextField.getParent());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
