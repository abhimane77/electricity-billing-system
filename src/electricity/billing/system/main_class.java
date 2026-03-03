package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class main_class  extends JFrame implements ActionListener {
    String acctype,meter_pass;
    main_class(String acctype,String meter_pass){
        this.meter_pass=meter_pass;
        this.acctype=acctype;
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        ImageIcon imageIcon =new ImageIcon(ClassLoader.getSystemResource("icon/ebs.png"));
        Image image = imageIcon.getImage().getScaledInstance(1530,830,Image.SCALE_DEFAULT);
        ImageIcon imageIcon2 =new ImageIcon(image);
        JLabel imageLable =new JLabel(imageIcon2);
        add(imageLable);

        JMenuBar menuBar =new JMenuBar();
        setJMenuBar(menuBar);

        JMenu menu=new JMenu("Menu");
        menu.setFont(new Font("serif",Font.PLAIN,15));


        JMenuItem newcustomer =new JMenuItem("New Customer");
        newcustomer.setFont(new Font("monospaced",Font.PLAIN,14));

        ImageIcon customerimg =new ImageIcon(ClassLoader.getSystemResource("icon/newcustomer.png"));
        Image customerImage =customerimg.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        newcustomer.setIcon(new ImageIcon(customerImage));
        newcustomer.addActionListener(this);
        menu.add(newcustomer);


        JMenuItem customerdetails =new JMenuItem(" Customer Details");
        customerdetails.setFont(new Font("monospaced",Font.PLAIN,14));

        ImageIcon customerdetailimg =new ImageIcon(ClassLoader.getSystemResource("icon/CustomerDetails.png"));
        Image customerdetailImage =customerdetailimg.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        customerdetails.setIcon(new ImageIcon(customerdetailImage));
        customerdetails.addActionListener(this);
        menu.add(customerdetails);


        JMenuItem depositdetails =new JMenuItem(" Deposit Details");
        depositdetails.setFont(new Font("monospaced",Font.PLAIN,14));

        ImageIcon depositDetailimg =new ImageIcon(ClassLoader.getSystemResource("icon/depositdetails.png"));
        Image depositeDetailImage =depositDetailimg.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        depositdetails.setIcon(new ImageIcon(depositeDetailImage));
        depositdetails.addActionListener(this);
        menu.add(depositdetails);


        JMenuItem calculatebill =new JMenuItem(" Calculate Bill");
        calculatebill.setFont(new Font("monospaced",Font.PLAIN,14));

        ImageIcon calculatebillimg =new ImageIcon(ClassLoader.getSystemResource("icon/calculatorbills.png"));
        Image calculateImage = calculatebillimg.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        calculatebill.setIcon(new ImageIcon(calculateImage));
        calculatebill.addActionListener(this);
        menu.add(calculatebill);


        JMenu info=new JMenu("Information");
        info.setFont(new Font("serif",Font.PLAIN,15));


        JMenuItem upinfo = new JMenuItem("update Information");
        upinfo.setFont(new Font("monospaced",Font.PLAIN,14));

        ImageIcon upinfoimg =new ImageIcon(ClassLoader.getSystemResource("icon/refresh.png"));
        Image upinfoImage = upinfoimg.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        upinfo.setIcon(new ImageIcon(upinfoImage));
        upinfo.addActionListener(this);
        info.add(upinfo);

        JMenuItem viewinfo = new JMenuItem("View Information");
        viewinfo.setFont(new Font("monospaced",Font.PLAIN,14));

        ImageIcon viewinfoimg =new ImageIcon(ClassLoader.getSystemResource("icon/information.png"));
        Image viewinfoImage = viewinfoimg.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        viewinfo.setIcon(new ImageIcon(viewinfoImage));
        viewinfo.addActionListener(this);
        info.add(viewinfo);


        JMenu user=new JMenu("User");
        user.setFont(new Font("serif",Font.PLAIN,15));


        JMenuItem paybill = new JMenuItem("Pay Bill");
        paybill.setFont(new Font("monospaced",Font.PLAIN,14));

        ImageIcon paybillimg =new ImageIcon(ClassLoader.getSystemResource("icon/pay.png"));
        Image paybillImage = paybillimg.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        paybill.setIcon(new ImageIcon(paybillImage));
        paybill.addActionListener(this);
        user.add(paybill);

        JMenuItem billdetails = new JMenuItem(" Bill Details");
        billdetails.setFont(new Font("monospaced",Font.PLAIN,14));

        ImageIcon billdetailsimg =new ImageIcon(ClassLoader.getSystemResource("icon/detail.png"));
        Image billdetailsImage = billdetailsimg.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        billdetails.setIcon(new ImageIcon(billdetailsImage));
        billdetails.addActionListener(this);
        user.add(billdetails);


        JMenu bill =new JMenu("Bill");
        bill.setFont(new Font("serif",Font.PLAIN,15));


        JMenuItem genbill = new JMenuItem(" Generate Bill");
        genbill.setFont(new Font("monospaced",Font.PLAIN,14));

        ImageIcon genbillimg =new ImageIcon(ClassLoader.getSystemResource("icon/bill.png"));
        Image genbillImage = genbillimg.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        genbill.setIcon(new ImageIcon(genbillImage));
        genbill.addActionListener(this);
        bill.add(genbill);

        JMenu utility =new JMenu("Utility");
        utility.setFont(new Font("serif",Font.PLAIN,15));


        JMenuItem notepad = new JMenuItem("Notepad");
        notepad.setFont(new Font("monospaced",Font.PLAIN,14));

        ImageIcon notepadimg =new ImageIcon(ClassLoader.getSystemResource("icon/notepad.png"));
        Image notepadImage = notepadimg.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        notepad.setIcon(new ImageIcon(notepadImage));
        notepad.addActionListener(this);
        utility.add(notepad);

        JMenuItem calculator = new JMenuItem("Calculator");
        calculator.setFont(new Font("monospaced",Font.PLAIN,14));

        ImageIcon calculatorimg =new ImageIcon(ClassLoader.getSystemResource("icon/calculator.png"));
        Image calculatorImage = calculatorimg.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        calculator.setIcon(new ImageIcon(calculatorImage));
        calculator.addActionListener(this);
        utility.add(calculator);

        JMenu exit =new JMenu("Exit");
        exit.setFont(new Font("serif",Font.PLAIN,15));


        JMenuItem eexit = new JMenuItem("Exit");
        eexit.setFont(new Font("monospaced",Font.PLAIN,14));

        ImageIcon eexitimg =new ImageIcon(ClassLoader.getSystemResource("icon/exit.png"));
        Image eexitImage = eexitimg.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        eexit.setIcon(new ImageIcon(eexitImage));
        eexit.addActionListener(this);
        exit.add(eexit);

        if(acctype.equals("Admin")){
            menuBar.add(menu);
        }else {

            menuBar.add(bill);
            menuBar.add(user);
            menuBar.add(info);

        }
        menuBar.add(utility);
        menuBar.add(exit);





        setLayout(new FlowLayout());
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String msg = e.getActionCommand();
        if (msg.equals("New Customer")){
            new newCustomer();
        }else if (msg.equals(" Customer Details")){
            new customer_details();
        }else if (msg.equals(" Deposit Details")){
            new deposit_details();
        }else if (msg.equals(" Calculate Bill")){
            new calculate_bill();
        }else if (msg.equals("View Information")){
            new view_information(meter_pass);
        }else if (msg.equals(" Bill Details")){
            new bill_detail(meter_pass);
        }else if (msg.equals("Calculator")){
            try{
               Runtime.getRuntime().exec("calc.exe");

            }catch (Exception E){
                E.printStackTrace();
            }
        }else if (msg.equals("Notepad")){
            try{
                Runtime.getRuntime().exec("notepad.exe");

            }catch (Exception E){
                E.printStackTrace();
            }
        }else if (msg.equals("Exit")){
            setVisible(false);
            new Login();
        }else if (msg.equals("Pay Bill")){
            new pay_bill(meter_pass);
        }else if (msg.equals(" Generate Bill")){
            new generate_bill(meter_pass);
        }else if (msg.equals("update Information")){
            new update_information(meter_pass);
        }
    }

    public static void main(String[] args) {
        new main_class("","");
    }
}
