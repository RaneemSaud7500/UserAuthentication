/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ranee
 */
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;

public class RegisterFrame extends JFrame {
    private HashMap<String, String> users;

    public RegisterFrame(HashMap<String, String> users) {
        this.users = users;

        // إعدادات النافذة
        setTitle("Creat an account");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        // إضافة تسمية وحقول الإدخال
        JLabel usernameLabel = new JLabel("New Username:");
        usernameLabel.setBounds(20, 20, 100, 25);
        add(usernameLabel);

        JTextField usernameField = new JTextField();
        usernameField.setBounds(120, 20, 140, 25);
        add(usernameField);

        JLabel passwordLabel = new JLabel("New Password:");
        passwordLabel.setBounds(20, 50, 100, 25);
        add(passwordLabel);

        JPasswordField passwordField = new JPasswordField();
        passwordField.setBounds(120, 50, 140, 25);
        add(passwordField);

        // زر إنشاء الحساب
        JButton registerButton = new JButton("Create Account");
        registerButton.setBounds(90, 90, 140, 25);
        add(registerButton);

        // حدث إنشاء الحساب
        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String newUsername = usernameField.getText();
                String newPassword = new String(passwordField.getPassword());

                // تحقق من عدم وجود اسم المستخدم بالفعل
                if (users.containsKey(newUsername)) {
                    JOptionPane.showMessageDialog(null, "Username already exists", "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    users.put(newUsername, newPassword);
                    JOptionPane.showMessageDialog(null, "Account created successfully!");
                    dispose();
                    LoginFrame loginFrame = new LoginFrame(users); // تمرير نفس النسخة من HashMap
                    loginFrame.setVisible(true);
                }
            }
        });
    }
}