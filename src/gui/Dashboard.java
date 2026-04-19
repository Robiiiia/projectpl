package gui;

import util.ExportUtil;
import model.Employee;
import model.User;
import service.EmployeeService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Dashboard extends JFrame {

    private DefaultTableModel model;
    private EmployeeService service = new EmployeeService();

    public Dashboard(User user) {
        setTitle("Dashboard");
        setSize(600,400);
        setLayout(new BorderLayout());

        model = new DefaultTableModel(new String[]{"ID","Name","Email","Position","Salary","Score"},0);
        JTable table = new JTable(model);

        refresh();

        JButton add = new JButton("Add");
        JButton delete = new JButton("Delete");

        JPanel p = new JPanel();
        p.add(add);
        p.add(delete);

        JTextField search = new JTextField(10);
        p.add(search);
        search.addActionListener(e -> {
            String text = search.getText().toLowerCase();

            model.setRowCount(0);

            for (Employee emp : service.getAll()) {
                if (emp.getName().toLowerCase().contains(text)) {
                    model.addRow(new Object[]{
                            emp.getId(),
                            emp.getName(),
                            emp.getEmail(),
                            emp.getPosition(),
                            emp.getSalary(),
                            emp.getScore()
                    });
                }
            }
        });
        JButton exportCSV = new JButton("Export CSV");
        JButton exportJSON = new JButton("Export JSON");

        p.add(exportCSV);
        p.add(exportJSON);
        exportCSV.addActionListener(e -> {
            ExportUtil.exportToCSV(service.getAll());
            JOptionPane.showMessageDialog(this, "CSV saved!");
        });

        exportJSON.addActionListener(e -> {
            ExportUtil.exportToJSON(service.getAll());
            JOptionPane.showMessageDialog(this, "JSON saved!");
        });
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(p, BorderLayout.SOUTH);

        add.addActionListener(e -> {
                    new AddEmployeeDialog(this, service);
                    refresh();
                });
        delete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                service.delete((int) model.getValueAt(row,0));
                refresh();
            }
        });

        setVisible(true);
    }

    private void refresh() {
        model.setRowCount(0);
        for (Employee e : service.getAll()) {
            model.addRow(new Object[]{
                    e.getId(), e.getName(), e.getEmail(),
                    e.getPosition(), e.getSalary(), e.getScore()
            });
        }
    }
}
