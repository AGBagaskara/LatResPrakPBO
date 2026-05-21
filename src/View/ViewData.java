package View;

import Controller.ControllerRecruit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ViewData extends JFrame {

    // Baris yang dipilih di tabel
    Integer baris;

    // ID kandidat yang sedang diedit (null jika mode Add)
    Integer selectedId;

    ControllerRecruit controller;

    // GUI
    JTable table;
    DefaultTableModel tableModel;
    JScrollPane scrollPane;
    String namaKolom[] = {"ID", "Nama", "Path", "Writing", "Coding", "Interview", "Score", "Status"};
    JLabel labelNama      = new JLabel("Name");
    JLabel labelPath      = new JLabel("Path");
    JLabel labelWriting   = new JLabel("Writing");
    JLabel labelCoding    = new JLabel("Coding");
    JLabel labelInterview = new JLabel("Interview");
    JTextField inputNama      = new JTextField();
    JComboBox<String> inputPath = new JComboBox<>(new String[]{"Android Dev", "Web Dev"});
    JTextField inputWriting   = new JTextField();
    JTextField inputCoding    = new JTextField();
    JTextField inputInterview = new JTextField();
    JButton tombolAdd    = new JButton("Add");
    JButton tombolUpdate = new JButton("Update");
    JButton tombolDelete = new JButton("Delete");
    JButton tombolClear  = new JButton("Clear");
    private static final int FORM_X     = 660;
    private static final int FORM_W     = 220;
    private static final int INPUT_H    = 28;
    private static final int LABEL_H    = 20;
    private static final int BTN_W      = FORM_W;
    private static final int BTN_H      = 30;

    public ViewData() {
        tableModel = new DefaultTableModel(namaKolom, 0);
        table      = new JTable(tableModel);
        scrollPane = new JScrollPane(table);

        setTitle("Sistem Rekrutmen PT. OOP");
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        setSize(920, 520);

        // Tabel
        add(scrollPane);
        scrollPane.setBounds(10, 10, 630, 460);

        // Form
        int y = 10;

        add(labelNama);      labelNama.setBounds(FORM_X, y, FORM_W, LABEL_H);    y += LABEL_H;
        add(inputNama);      inputNama.setBounds(FORM_X, y, FORM_W, INPUT_H);    y += INPUT_H + 8;

        add(labelPath);      labelPath.setBounds(FORM_X, y, FORM_W, LABEL_H);    y += LABEL_H;
        add(inputPath);      inputPath.setBounds(FORM_X, y, FORM_W, INPUT_H);    y += INPUT_H + 8;

        add(labelWriting);   labelWriting.setBounds(FORM_X, y, FORM_W, LABEL_H); y += LABEL_H;
        add(inputWriting);   inputWriting.setBounds(FORM_X, y, FORM_W, INPUT_H); y += INPUT_H + 8;

        add(labelCoding);    labelCoding.setBounds(FORM_X, y, FORM_W, LABEL_H);  y += LABEL_H;
        add(inputCoding);    inputCoding.setBounds(FORM_X, y, FORM_W, INPUT_H);  y += INPUT_H + 8;

        add(labelInterview); labelInterview.setBounds(FORM_X, y, FORM_W, LABEL_H); y += LABEL_H;
        add(inputInterview); inputInterview.setBounds(FORM_X, y, FORM_W, INPUT_H); y += INPUT_H + 20;

        add(tombolAdd);    tombolAdd.setBounds(FORM_X, y, BTN_W, BTN_H);    y += BTN_H + 4;
        add(tombolUpdate); tombolUpdate.setBounds(FORM_X, y, BTN_W, BTN_H); y += BTN_H + 4;
        add(tombolDelete); tombolDelete.setBounds(FORM_X, y, BTN_W, BTN_H); y += BTN_H + 4;
        add(tombolClear);  tombolClear.setBounds(FORM_X, y, BTN_W, BTN_H);

        // Inisiasi
        controller = new ControllerRecruit(this);
        controller.showAllRecruit();


        // Update data form pas kandidat dipilih
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                baris = table.getSelectedRow();
                if (baris >= 0) {
                    selectedId = (int) table.getValueAt(baris, 0);
                    inputNama.setText(table.getValueAt(baris, 1).toString());
                    inputPath.setSelectedItem(table.getValueAt(baris, 2).toString());
                    inputWriting.setText(table.getValueAt(baris, 3).toString());
                    inputCoding.setText(table.getValueAt(baris, 4).toString());
                    inputInterview.setText(table.getValueAt(baris, 5).toString());
                }
            }
        });

        // Tombol Add
        tombolAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.insertRecruit();
            }
        });

        // Tombol Update
        tombolUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (selectedId != null) {
                    controller.updateRecruit(selectedId);
                } else {
                    JOptionPane.showMessageDialog(null, "Pilih data yang ingin diupdate terlebih dahulu.");
                }
            }
        });

        // Tombol Delete
        tombolDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (baris != null) {
                    controller.deleteRecruit(baris);
                    baris      = null;
                    selectedId = null;
                } else {
                    JOptionPane.showMessageDialog(null, "Pilih data yang ingin dihapus terlebih dahulu.");
                }
            }
        });

        // Tombol Clear
        tombolClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearForm();
            }
        });
    }

    // Input data

    public JTable getTableRecruit() {
        return table;
    }

    public String getInputNama() {
        return inputNama.getText().trim();
    }

    public String getInputPath() {
        return inputPath.getSelectedItem().toString();
    }

    public String getInputWriting() {
        return inputWriting.getText().trim();
    }

    public String getInputCoding() {
        return inputCoding.getText().trim();
    }

    public String getInputInterview() {
        return inputInterview.getText().trim();
    }

    //Mengosongkan semua isian form dan mereset state pilihan.
    public void clearForm() {
        inputNama.setText("");
        inputPath.setSelectedIndex(0);
        inputWriting.setText("");
        inputCoding.setText("");
        inputInterview.setText("");
        baris      = null;
        selectedId = null;
        table.clearSelection();
    }
}
