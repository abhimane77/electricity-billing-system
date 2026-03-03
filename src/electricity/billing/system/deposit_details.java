package electricity.billing.system;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class deposit_details  extends JFrame implements ActionListener {
    Choice searchmeterCho, searchmonthCho;
    JTable table;
    JButton search ,print,close;
    DefaultTableModel model;
    deposit_details(){
        super("deposit details");
        getContentPane().setBackground(new Color(192,186,254));
        setSize(700,500);
        setLocation(400,200);
        setLayout(null);

        JLabel searchMeter =new JLabel("search by meter number");
        searchMeter.setBounds(20,20,150,20);
        add(searchMeter);

        searchmeterCho =new Choice();
        searchmeterCho.setBounds(180,20,150,20);
        add(searchmeterCho);

        try{
            database c =new database();
            ResultSet resultSet = c.statement.executeQuery("select * from bill");
            while (resultSet.next()) {
                searchmeterCho.add(resultSet.getString("meter_no"));
            }

        }catch (Exception e){
            e.printStackTrace();
        }

        JLabel searchmonth =new JLabel("search by Month");
        searchmonth.setBounds(400,20,100,20);
        add(searchmonth);

        searchmonthCho =new Choice();
        searchmonthCho.setBounds(520,20,100,20);
        add(searchmonthCho);



        searchmonthCho.add("Jan");
        searchmonthCho.add("Feb");
        searchmonthCho.add("Mar");
        searchmonthCho.add("Apr");
        searchmonthCho.add("May");
        searchmonthCho.add("June");
        searchmonthCho.add("Jully");
        searchmonthCho.add("Aug");
        searchmonthCho.add("Sep");
        searchmonthCho.add("Oct");
        searchmonthCho.add("Nov");
        searchmonthCho.add("Dec");



        table =new JTable();
        try{
            database c =new database();
            ResultSet resultSet =c.statement.executeQuery("select * from bill");
            model = new DefaultTableModel();
            model.addColumn("Meter No");
            model.addColumn("Month");
            model.addColumn("Unit");
            model.addColumn("Total bill");
            model.addColumn("Status");


            while (resultSet.next()) {
                model.addRow(new Object[]{
                        resultSet.getString("meter_no"),
                        resultSet.getString("month"),
                        resultSet.getString("unit") ,
                        resultSet.getString("total_bill"),
                        resultSet.getString("status"),
                       // Adjust columns as needed
                });
            }
            table.setModel(model);
        }catch (Exception e){
            e.printStackTrace();
        }

        JScrollPane scrollPane =new JScrollPane(table);
        scrollPane.setBounds(0,100,700,500);
        scrollPane.setBackground(Color.white);
        add(scrollPane);


        search =new JButton("Search");
        search.setBackground(Color.white);
        search.setBounds(20,70,80,20);
        search.addActionListener(this);
        add(search);

        print =new JButton("Print");
        print.setBackground(Color.white);
        print.setBounds(120,70,80,20);
        print.addActionListener(this);
        add(print);

        close =new JButton("Close");
        close.setBackground(Color.white);
        close.setBounds(600,70,80,20);
        close.addActionListener(this);
        add(close);


        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==search){
            String query_search = "select * from bill where meter_no ='"+searchmeterCho.getSelectedItem()+"' and month ='"+ searchmonthCho.getSelectedItem()+"' ";
            try{
                database c = new database();
                ResultSet resultSet = c.statement.executeQuery(query_search);
                model.setRowCount(0); // Clear table before updating

                while (resultSet.next()) {
                    model.addRow(new Object[]{
                            resultSet.getString("meter_no"),
                            resultSet.getString("month"),
                            resultSet.getString("unit"),
                            resultSet.getString("total_bill"),
                            resultSet.getString("status"),

                    });
                }
            }catch (Exception E){
                E.printStackTrace();
            }
        } else  if (e.getSource()==print){
            try{
                table.print();
            }catch (Exception E){
                E.printStackTrace();
            }
        }else  {
            setVisible(false);
        }

    }


    public static void main(String[] args) {
        new deposit_details();
    }
}
