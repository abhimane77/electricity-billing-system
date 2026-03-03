package electricity.billing.system;

//import net.proteanit.sql.DbUtils;


import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class customer_details  extends JFrame implements ActionListener {
    Choice searchmeterCho,searchnameCho;
    JTable table;
    JButton search ,print,close;
    DefaultTableModel model;
    customer_details(){
        super("customer details");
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
            ResultSet resultSet = c.statement.executeQuery("select * from new_customer");
            while (resultSet.next()) {
                searchmeterCho.add(resultSet.getString("meter_no"));
            }

        }catch (Exception e){
            e.printStackTrace();
        }

        JLabel searchname =new JLabel("search by name");
        searchname.setBounds(400,20,100,20);
        add(searchname);

        searchnameCho =new Choice();
        searchnameCho.setBounds(520,20,100,20);
        add(searchnameCho);

        try{
            database c =new database();
            ResultSet resultSet = c.statement.executeQuery("select * from new_customer");
            while (resultSet.next()) {
                searchnameCho.add(resultSet.getString("name"));
            }

        }catch (Exception e){
            e.printStackTrace();
        }

        table =new JTable();
        try{
            database c =new database();
            ResultSet resultSet =c.statement.executeQuery("select * from new_customer");
             model = new DefaultTableModel();
            model.addColumn("Meter No");
            model.addColumn("Name");
            model.addColumn("Address");
            model.addColumn("City");
            model.addColumn("State");
            model.addColumn("Email");
            model.addColumn("Phone NO");

            while (resultSet.next()) {
                model.addRow(new Object[]{
                        resultSet.getString("name"),
                        resultSet.getString("meter_no"),
                        resultSet.getString("address") ,
                        resultSet.getString("city"),
                        resultSet.getString("state"),
                        resultSet.getString("email"),
                        resultSet.getString("phone_no")// Adjust columns as needed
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
            String query_search = "select * from new_customer where meter_no ='"+searchmeterCho.getSelectedItem()+"' and name ='"+searchnameCho.getSelectedItem()+"' ";
            try{
                database c = new database();
                ResultSet resultSet = c.statement.executeQuery(query_search);
                model.setRowCount(0); // Clear table before updating

                while (resultSet.next()) {
                    model.addRow(new Object[]{
                            resultSet.getString("meter_no"),
                            resultSet.getString("name"),
                            resultSet.getString("address"),
                            resultSet.getString("city"),
                            resultSet.getString("state"),
                            resultSet.getString("email"),
                            resultSet.getString("phone_no")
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
        new  customer_details();
    }
}
