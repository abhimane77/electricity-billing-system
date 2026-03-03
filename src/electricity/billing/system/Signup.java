package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;

public class Signup extends JFrame implements ActionListener {
    Choice loginASCho;
    TextField meterText, EmployerText, userNameText, nameText, passwordText;
    JButton create, back;

    Signup() {
        super("Signup Page");
        setLayout(null);
        getContentPane().setBackground(new Color(168, 203, 255));

        JLabel createAs = new JLabel("Create Account As");
        createAs.setBounds(30, 50, 125, 20);
        add(createAs);

        loginASCho = new Choice();
        loginASCho.add("Admin");
        loginASCho.add("Customer");
        loginASCho.setBounds(170, 50, 120, 20);
        add(loginASCho);

        JLabel meterNo = new JLabel("Meter Number");
        meterNo.setBounds(30, 100, 125, 20);
        meterNo.setVisible(false);
        add(meterNo);

        meterText = new TextField();
        meterText.setBounds(170, 100, 125, 20);
        meterText.setVisible(false);
        add(meterText);

        JLabel Employer = new JLabel("Employer ID");
        Employer.setBounds(30, 100, 125, 20);
        add(Employer);

        EmployerText = new TextField();
        EmployerText.setBounds(170, 100, 125, 20);
        add(EmployerText);

        JLabel userName = new JLabel("UserName");
        userName.setBounds(30, 140, 125, 20);
        add(userName);

        userNameText = new TextField();
        userNameText.setBounds(170, 140, 125, 20);
        add(userNameText);

        JLabel name = new JLabel("Name");
        name.setBounds(30, 180, 125, 20);
        add(name);

        nameText = new TextField();
        nameText.setBounds(170, 180, 125, 20);
        add(nameText);

        meterText.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                if (!meterText.getText().trim().isEmpty()) {
                    try {
                        database c = new database();
                        ResultSet resultSet = c.statement.executeQuery(
                                "SELECT * FROM Signup WHERE meter_no = '" + meterText.getText() + "'");
                        if (resultSet.next()) {
                            nameText.setText(resultSet.getString("name"));
                        }
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }
            }
        });

        JLabel password = new JLabel("Password");
        password.setBounds(30, 220, 125, 20);
        add(password);

        passwordText = new TextField();
        passwordText.setBounds(170, 220, 125, 20);
        add(passwordText);

        loginASCho.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                String user = loginASCho.getSelectedItem();
                if (user.equals("Customer")) {
                    Employer.setVisible(false);
                    EmployerText.setVisible(false);
                    meterNo.setVisible(true);
                    meterText.setVisible(true);
                    nameText.setEditable(false);
                } else {
                    Employer.setVisible(true);
                    EmployerText.setVisible(true);
                    meterNo.setVisible(false);
                    meterText.setVisible(false);
                    nameText.setEditable(true);
                }
            }
        });

        create = new JButton("Create");
        create.setBackground(new Color(66, 127, 219));
        create.setForeground(Color.black);
        create.setBounds(50, 285, 100, 25);
        create.addActionListener(this);
        add(create);

        back = new JButton("Back");
        back.setBackground(new Color(66, 127, 219));
        back.setForeground(Color.black);
        back.setBounds(180, 285, 100, 25);
        back.addActionListener(this);
        add(back);

        ImageIcon boyIcon = new ImageIcon(ClassLoader.getSystemResource("icon/boy.png"));
        Image boyImg = boyIcon.getImage().getScaledInstance(250, 250, Image.SCALE_DEFAULT);
        ImageIcon boyIcon2 = new ImageIcon(boyImg);
        JLabel boyLabel = new JLabel(boyIcon2);
        boyLabel.setBounds(320, 30, 250, 250);
        add(boyLabel);

        setSize(600, 380);
        setLocation(500, 200);
        setVisible(true);
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Validation Error", JOptionPane.ERROR_MESSAGE);
    }

    private boolean containsLetter(String input) {
        return input.matches(".*[a-zA-Z].*");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == create) {
            String sloginAs = loginASCho.getSelectedItem();
            String susername = userNameText.getText().trim();
            String sname = nameText.getText().trim();
            String spassword = passwordText.getText().trim();
            String smeter = meterText.getText().trim();
            String semployer = EmployerText.getText().trim();

            // VALIDATION
            if (sloginAs.equals("Admin")) {
                if (semployer.isEmpty()) {
                    showError("Please enter Employer ID.");
                    return;
                }
                if (!semployer.matches("\\d+")) {
                    showError("Employer ID must be a numeric value.");
                    return;
                }
                int employerId = Integer.parseInt(semployer);
                if (semployer.length() < 4 || employerId < 1000) {
                    showError("Employer ID must be a 4-digit number starting from 1000.");
                    return;
                }
            } else {
                if (smeter.isEmpty()) {
                    showError("Please enter Meter Number.");
                    return;
                }
            }

            if (susername.isEmpty()) {
                showError("Please enter a Username.");
                return;
            }

            if (!containsLetter(susername)) {
                showError("Username must contain at least one letter.");
                return;
            }

            if (sname.isEmpty()) {
                showError("Please enter a Name.");
                return;
            }

            if (!containsLetter(sname)) {
                showError("Name must contain at least one letter.");
                return;
            }

            if (spassword.isEmpty()) {
                showError("Please enter a Password.");
                return;
            }

            // SQL Logic
            try {
                database c = new database();
                String query;

                if (sloginAs.equals("Admin")) {
                    query = "INSERT INTO Signup (meter_no, username, name, password, usertype) VALUES ('"
                            + semployer + "', '" + susername + "', '" + sname + "', '" + spassword + "', '" + sloginAs + "')";
                } else {
                    query = "UPDATE Signup SET username = '" + susername + "', password = '" + spassword +
                            "', usertype = '" + sloginAs + "' WHERE meter_no = '" + smeter + "'";
                }

                c.statement.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Account Created");

                setVisible(false);
                new Login();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        } else if (e.getSource() == back) {
            setVisible(false);
            new Login();
        }
    }

    public static void main(String[] args) {
        new Signup();
    }
}
