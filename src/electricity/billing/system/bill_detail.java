package electricity.billing.system;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class bill_detail extends JFrame {
    String meter;
    JTable table;
    DefaultTableModel model;

    bill_detail(String meter) {
        this.meter = meter;

        setSize(700, 650);
        setLocation(400, 150);
        setLayout(null);
        getContentPane().setBackground(Color.white);

        table = new JTable();
        model = new DefaultTableModel();
        model.addColumn("Meter No");
        model.addColumn("Month");
        model.addColumn("Unit");
        model.addColumn("Total bill");
        model.addColumn("Status");

        try {
            database c = new database();
            String query = "SELECT * FROM bill WHERE meter_no = '" + meter + "'"; // Fetch only specific meter data
            ResultSet resultSet = c.statement.executeQuery(query);

            while (resultSet.next()) {
                model.addRow(new Object[]{
                        resultSet.getString("meter_no"),
                        resultSet.getString("month"),
                        resultSet.getString("unit"),
                        resultSet.getString("total_bill"),
                        resultSet.getString("status"),
                });
            }
            table.setModel(model);
        } catch (Exception e) {
            e.printStackTrace();
        }

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(0, 100, 700, 500);
        add(scrollPane);

        setVisible(true);
    }

    public static void main(String[] args) {
        new bill_detail("");
    }
}
