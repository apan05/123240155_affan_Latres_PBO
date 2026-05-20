package view;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.MouseListener;


public class MovieView extends JFrame {

    //komponen tabel
    private JTable table;
    private DefaultTableModel tableModel;

    //komponen form
    private JTextField tfJudul;
    private JTextField tfAlur;
    private JTextField tfPenokohan;
    private JTextField tfAkting;

    //tombol
    private JButton btnTambah;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnClear;

    //state
    private int selectedId = -1;

    public MovieView() {
        initUI();
    }

    private void initUI() {
        setTitle("Manajemen Data Film");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(750, 420);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBorder(new EmptyBorder(12, 12, 12, 12));
        root.setBackground(new Color(245, 245, 245));
        setContentPane(root);

        root.add(buildTablePanel(), BorderLayout.CENTER);
        root.add(buildFormPanel(),  BorderLayout.EAST);
    }

    //panel tabel kiri
    private JScrollPane buildTablePanel() {
        String[] cols = {"Judul", "Alur", "Penokohan", "Akting", "Nilai"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowHeight(22);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        table.getColumnModel().getColumn(0).setPreferredWidth(160);
        for (int i = 1; i <= 4; i++) {
            table.getColumnModel().getColumn(i).setPreferredWidth(65);
        }

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180)));
        return scroll;
    }


    //panel form kanan
    private JPanel buildFormPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(245, 245, 245));
        panel.setPreferredSize(new Dimension(190, 0));

        tfJudul     = createField();
        tfAlur      = createField();
        tfPenokohan = createField();
        tfAkting    = createField();

        btnTambah = createButton("Tambah", new Color(70, 130, 180));
        btnUpdate = createButton("Update",  new Color(60, 160, 60));
        btnDelete = createButton("Delete",  new Color(200, 60, 60));
        btnClear  = createButton("Clear",   new Color(120, 120, 120));

        panel.add(label("Judul"));         panel.add(tfJudul);
        panel.add(Box.createVerticalStrut(8));
        panel.add(label("Alur"));          panel.add(tfAlur);
        panel.add(Box.createVerticalStrut(8));
        panel.add(label("Penokohan"));     panel.add(tfPenokohan);
        panel.add(Box.createVerticalStrut(8));
        panel.add(label("Akting"));        panel.add(tfAkting);
        panel.add(Box.createVerticalStrut(14));
        panel.add(btnTambah);
        panel.add(Box.createVerticalStrut(6));
        panel.add(btnUpdate);
        panel.add(Box.createVerticalStrut(6));
        panel.add(btnDelete);
        panel.add(Box.createVerticalStrut(6));
        panel.add(btnClear);
        panel.add(Box.createVerticalGlue());

        return panel;
    }

    private JLabel label(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        return lbl;
    }

    private JTextField createField() {
        JTextField tf = new JTextField();
        tf.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));
        tf.setAlignmentX(Component.LEFT_ALIGNMENT);
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        return tf;
    }

    private JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    //getter/setter untuk controller
    public String getJudul()     { return tfJudul.getText().trim(); }
    public String getAlur()      { return tfAlur.getText().trim(); }
    public String getPenokohan() { return tfPenokohan.getText().trim(); }
    public String getAkting()    { return tfAkting.getText().trim(); }
    public int    getSelectedId(){ return selectedId; }

    public void setJudul(String v)     { tfJudul.setText(v); }
    public void setAlur(String v)      { tfAlur.setText(v); }
    public void setPenokohan(String v) { tfPenokohan.setText(v); }
    public void setAkting(String v)    { tfAkting.setText(v); }
    public void setSelectedId(int id)  { this.selectedId = id; }

    public void clearForm() {
        tfJudul.setText("");
        tfAlur.setText("");
        tfPenokohan.setText("");
        tfAkting.setText("");
        selectedId = -1;
        table.clearSelection();
    }

    public JTable getTable() { return table; }

    public void populateTable(java.util.List<model.MovieModel> list) {
        tableModel.setRowCount(0);
        for (model.MovieModel m : list) {
            tableModel.addRow(new Object[]{
                m.getJudul(),
                m.getAlur(),
                m.getPenokohan(),
                m.getAkting(),
                String.format("%.5f", m.getNilai())
            });
        }
    }

    public void addTambahListener(ActionListener l) { btnTambah.addActionListener(l); }
    public void addUpdateListener(ActionListener l) { btnUpdate.addActionListener(l); }
    public void addDeleteListener(ActionListener l) { btnDelete.addActionListener(l); }
    public void addClearListener (ActionListener l) { btnClear.addActionListener(l); }
    public void addTableMouseListener(MouseListener l) { table.addMouseListener(l); }

    public void showMessage(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Message", JOptionPane.INFORMATION_MESSAGE);
    }

    public void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public int showConfirm(String msg) {
        return JOptionPane.showConfirmDialog(this, msg, "Konfirmasi", JOptionPane.YES_NO_OPTION);
    }
}