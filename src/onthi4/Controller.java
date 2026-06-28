/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package onthi4;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author admin
 */
public class Controller {

    private StudentManagement model;
    private View view;

    public Controller(StudentManagement model, View view) {
        this.model = model;
        this.view = view;
        loadData();
        view.getBtnAdd().addActionListener(e -> them());
        view.getBtnXoa().addActionListener(e -> xoa());
        view.getBtnSua().addActionListener(e -> sua());
        view.getTbListStudent().addMouseListener(onTableClick());
        view.getBtnSaveFile().addActionListener(e -> ghiFile());
        view.getBtnReadFile().addActionListener(e -> docFile());
        view.getBtnSort().addActionListener(e -> sapXep());
        view.getBtnReset().addActionListener(e -> reSet());
    }

    public void loadTabble(List<Student> list) {
        DefaultTableModel model = (DefaultTableModel) view.getTbListStudent().getModel();
        model.setRowCount(0);
        for (var i : list) {
            model.addRow(new Object[]{
                i.getId(),
                i.getName(),
                i.getNamSinh()
            });
        }
        DefaultTableCellRenderer right = new DefaultTableCellRenderer();
        right.setHorizontalAlignment(SwingConstants.RIGHT);
        view.getTbListStudent().getColumnModel().getColumn(2).setCellRenderer(right);
    }

    public void loadData() {
        loadTabble(model.getList());
    }

    public void showMessage(String text) {
        JOptionPane.showMessageDialog(view, text);
    }

    public void them() {
        String id = view.getTxtID().getText();
        String name = view.getTxtName().getText();
        int namsinh = Integer.parseInt(view.getTxtNamsinh().getText());
        model.addStudent(new Student(id, name, namsinh));
        showMessage("Thêm thành công");
        loadData();
    }

    public void xoa() {
        int item = view.getTbListStudent().getSelectedRow();
        if (item != -1) {
            var choose = JOptionPane.showConfirmDialog(view, "Bạn có chắc muốn xóa không?", "Xác nhận", JOptionPane.YES_NO_OPTION);
            if (choose == JOptionPane.YES_OPTION) {
                String id = view.getTbListStudent().getValueAt(item, 0).toString();
                String name = view.getTbListStudent().getValueAt(item, 1).toString();
                var result = model.deleteStudent(id);
                if (result) {
                    showMessage("Xóa thành công " + name);
                    loadData();
                } else {
                    showMessage("xóa thất bại");
                }
            }
        }
    }

    public void sua() {

        int item = view.getTbListStudent().getSelectedRow();
        if (item != -1) {
            String id = view.getTbListStudent().getValueAt(item, 0).toString();
            String name = view.getTxtName().getText();
            int namsinh = Integer.parseInt(view.getTxtNamsinh().getText());
            model.update(new Student(id, name, namsinh));
            showMessage("sửa thành công");
        }
    }

    public MouseAdapter onTableClick() {
        return new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int item = view.getTbListStudent().getSelectedRow();
                if (item != -1) {
                    view.getTxtID().setText(view.getTbListStudent().getValueAt(item, 0).toString());
                    view.getTxtName().setText(view.getTbListStudent().getValueAt(item, 1).toString());
                    view.getTxtNamsinh().setText(view.getTbListStudent().getValueAt(item, 2).toString());
                    view.getBtnAdd().setEnabled(false);
                }
            }
        };
    }

    public void ghiFile() {
        try {
            model.ghiFile("onthi4.txt");
            showMessage("ghi file thành công");
        } catch (RuntimeException ex) {
            showMessage(ex.getMessage());
        }
    }

    public void docFile() {
        try {
            var list = model.docFile("onthi4.txt");
            loadTabble(list);
            showMessage("đọc file thành công");
        } catch (RuntimeException ex) {
            showMessage(ex.getMessage());
        }
    }

    public void sapXep() {
        model.sapXeTheoTuoi();
        loadTabble(model.getList());
    }

    public void reSet() {
        loadData();
    }
}
