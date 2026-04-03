package employee.payroll.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Home extends JFrame implements ActionListener {

    Home() {
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/home.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1120, 630, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 1120, 630);
        add(image);

        JLabel heading = new JLabel("Employee Management System");
        heading.setBounds(620, 20, 400, 40);
        heading.setFont(new Font("TAHOMA", Font.BOLD, 25));
        image.add(heading);

        JMenuBar mb = new JMenuBar();

        // Employee Menu
        JMenu employee = new JMenu("Employee");
        employee.setForeground(Color.BLUE);

        JMenuItem addEmployee = new JMenuItem("Add Employee");
        addEmployee.setForeground(Color.BLUE);
        addEmployee.addActionListener(this);
        employee.add(addEmployee);

        JMenuItem viewEmployee = new JMenuItem("View Employee");
        viewEmployee.setForeground(Color.BLUE);
        viewEmployee.addActionListener(this);
        employee.add(viewEmployee);

        JMenuItem updateEmployee = new JMenuItem("Update Employee");
        updateEmployee.setForeground(Color.BLUE);
        updateEmployee.addActionListener(this);
        employee.add(updateEmployee);

        JMenuItem removeEmployee = new JMenuItem("Remove Employee");
        removeEmployee.setForeground(Color.BLUE);
        removeEmployee.addActionListener(this);
        employee.add(removeEmployee);

        mb.add(employee);

        setJMenuBar(mb);

        setSize(1120, 630);
        setLocation(250, 100);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        String msg = ae.getActionCommand();
        if (msg.equals("Add Employee")) {
            new AddEmployee();
        } else if (msg.equals("View Employee")) {
            new ViewEmployee();
        } else if (msg.equals("Update Employee")) {
            new UpdateEmployee("");
        } else if (msg.equals("Remove Employee")) {
            new RemoveEmployee();
        }
    }

    public static void main(String[] args) {
        new Home();
    }
}
