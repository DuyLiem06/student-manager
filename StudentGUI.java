import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Comparator;

public class StudentGUI extends JFrame {
    private JTextField txtId, txtName, txtMarks;
    private JTable table;
    private DefaultTableModel model;
    private ArrayList<Student> list = new ArrayList<>();

    public StudentGUI() {
        setTitle("Quan ly sinh vien");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);



        JPanel panel = new JPanel(new GridLayout(4, 2));
        panel.add(new JLabel("ID:"));
        txtId = new JTextField();
        panel.add(txtId);

        panel.add(new JLabel("Ten:"));
        txtName = new JTextField();
        panel.add(txtName);

        panel.add(new JLabel("Diem:"));
        txtMarks = new JTextField();
        panel.add(txtMarks);


        JButton btnAdd = new JButton("Add");
        JButton btnEdit = new JButton("Edit");
        JButton btnDelete = new JButton("Delete");
        JButton btnSearch = new JButton("Search");
        JButton btnSort = new JButton("Sort");

        JPanel btnPanel = new JPanel();
        btnPanel.add(btnAdd);
        btnPanel.add(btnEdit);
        btnPanel.add(btnDelete);
        btnPanel.add(btnSearch);
        btnPanel.add(btnSort);


        model = new DefaultTableModel(new String[]{"ID", "Ten", "Diem", "Xep loai"}, 0);
        table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);

        add(panel, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);


        btnAdd.addActionListener(e -> {
            String id = txtId.getText();
            String name = txtName.getText();
            double marks;


            if (id.isEmpty() || name.isEmpty() || txtMarks.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Khong duoc de trong!");
                return;
            }


            try {
                marks = Double.parseDouble(txtMarks.getText());

                if (marks < 0 || marks > 10) {
                    JOptionPane.showMessageDialog(this, "Diem phai tu 0 den 10!");
                    return;
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Diem phai la so!");
                return;
            }

            Student s = new Student(id, name, marks);
            list.add(s);
            loadTable();
        });


        btnDelete.addActionListener(e -> {
            int row = table.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Chon sinh vien de xoa!");
                return;
            }

            list.remove(row);
            loadTable();
        });

        btnEdit.addActionListener(e -> {
            int row = table.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Chon sinh vien truoc!");
                return;
            }

            String name = txtName.getText();
            double marks;


            if (name.isEmpty() || txtMarks.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Khong duoc de trong!");
                return;
            }


            try {
                marks = Double.parseDouble(txtMarks.getText());

                if (marks < 0 || marks > 10) {
                    JOptionPane.showMessageDialog(this, "Diem phai tu 0 den 10!");
                    return;
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Diem phai la so!");
                return;
            }

            list.get(row).setName(name);
            list.get(row).setMarks(marks);
            loadTable();
        });


        btnSearch.addActionListener(e -> {
            String id = txtId.getText();
            for (Student s : list) {
                if (s.getId().equals(id)) {
                    JOptionPane.showMessageDialog(this,
                            s.getName() + " - " + s.getMarks() + " - " + s.getRank());
                    return;
                }
            }
            JOptionPane.showMessageDialog(this, "Khong tim thay!");
        });


        btnSort.addActionListener(e -> {
            list.sort(Comparator.comparingDouble(Student::getMarks));
            loadTable();
        });


        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                txtId.setText(model.getValueAt(row, 0).toString());
                txtName.setText(model.getValueAt(row, 1).toString());
                txtMarks.setText(model.getValueAt(row, 2).toString());
            }
        });
    }


    private void loadTable() {
        model.setRowCount(0);
        for (Student s : list) {
            model.addRow(new Object[]{
                    s.getId(),
                    s.getName(),
                    s.getMarks(),
                    s.getRank()
            });
        }
    }

    public static void main(String[] args) {
        new StudentGUI().setVisible(true);
    }
}