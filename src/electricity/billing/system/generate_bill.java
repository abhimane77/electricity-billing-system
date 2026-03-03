package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class generate_bill extends JFrame implements ActionListener {
    String meter;
    Choice searchmonthCho;
    JButton bill;
    JTextArea area;
    generate_bill(String meter){
       this.meter=meter;
       setSize(500,700);
       setLocation(500,30);
       setLayout(new BorderLayout());
       JPanel panel= new JPanel();
       JLabel heading =new JLabel("Generate Bill");
       JLabel meter_no =new JLabel(meter);

        searchmonthCho = new Choice();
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

        area=new JTextArea(50,15);
        area.setText("\n \t --------------------Click On the\n \t --------------------Generate Bill ");
        area.setFont(new Font("SansSerif",Font.ITALIC,15));
        JScrollPane pane = new JScrollPane(area);
        bill =new JButton("Generate Bill");
        bill.addActionListener(this);

        add(pane);
        panel.add(heading);
        panel.add(new JLabel()); // Empty label for alignment
        panel.add(meter_no);
        panel.add(searchmonthCho);
        add(panel,"North");
        add(bill,"South");

        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
       try{
           database c=new database();
           String smonth =searchmonthCho.getSelectedItem();
           area.setText("\n Power limited \n Electricity Bill for month of "+smonth+",2025\n\n\n");
           ResultSet resultSet =c.statement.executeQuery("select * from new_customer where meter_no='"+meter+"'");
           if (resultSet.next()){
               area.append("\n    Customer Name        : "+resultSet.getString("name"));
               area.append("\n    Customer Meter Number: "+resultSet.getString("meter_no"));
               area.append("\n    Customer Address     : "+resultSet.getString("address"));
               area.append("\n    Customer City        : "+resultSet.getString("city"));
               area.append("\n    Customer State       : "+resultSet.getString("state"));
               area.append("\n    Customer Email       : "+resultSet.getString("email"));
               area.append("\n    Customer Phone Number       : "+resultSet.getString("phone_no"));

           }

           resultSet = c.statement.executeQuery("select * from meter_info where meter_number ='"+meter+"'");
           if (resultSet.next()){
               area.append("\n    Customer Meter Location        : "+resultSet.getString("meter_location"));
               area.append("\n    Customer Meter Type: "+resultSet.getString("meter_type"));
               area.append("\n    Customer Phase Code   : "+resultSet.getString("phase_code"));
               area.append("\n    Customer Bill Type        : "+resultSet.getString("bill_type"));
               area.append("\n    Customer Days      : "+resultSet.getString("Days"));


           }
           resultSet = c.statement.executeQuery("select * from tax");
           if (resultSet.next()){
               area.append("\n    Cost Per Unit        : "+resultSet.getString("cost_per_unit"));
               area.append("\n   Meter Rent: "+resultSet.getString("meter_rent"));
               area.append("\n   Service Charge   : "+resultSet.getString("service_charge"));
               area.append("\n   Service Tax        : "+resultSet.getString("service_tax"));
               area.append("\n   Swacch Bharat      : "+resultSet.getString("swacch_bharat"));
               area.append("\n   Fixed Tax     : "+resultSet.getString("fixed_tax"));

           }
           resultSet = c.statement.executeQuery("select * from bill where meter_no = '"+meter+"' and month = '"+searchmonthCho.getSelectedItem()+"'");
           if (resultSet.next()) {
               area.append("\n    Current Month       : " + resultSet.getString("month"));
               area.append("\n   Units Consumed: " + resultSet.getString("unit"));
               area.append("\n   Total Charges   : " + resultSet.getString("total_bill"));
               area.append("\n Total Payable: "+resultSet.getString("total_bill"));
           }
       }catch (Exception E){
           E.printStackTrace();
       }

    }


    public static void main(String[] args) {
        new generate_bill("");
    }
}
