package cine.ui;

import cine.dao.MovieDAO;
import cine.model.Movie;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class ListMoviePanel extends JPanel {
    private MovieDAO dao;
    private JTable table;
    private DefaultTableModel model;
    private JTextField txtSearch;
    private JButton btnSearch, btnRefresh, btnDelete, btnEdit;

    public ListMoviePanel() {
        dao = new MovieDAO();
        initComponents();
        loadAll();
    }

    private void initComponents() {
        setLayout(new BorderLayout());
        model = new DefaultTableModel(new Object[]{"ID", "Título", "Director", "Año", "Duración", "Género"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // no editable desde tabla
            }
        };
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        txtSearch = new JTextField(20);
        btnSearch = new JButton("Buscar");
        btnRefresh = new JButton("Refrescar");
        btnEdit = new JButton("Editar seleccionado");
        btnDelete = new JButton("Eliminar seleccionado");

        btnSearch.addActionListener(e -> search());
        btnRefresh.addActionListener(e -> loadAll());
        btnDelete.addActionListener(e -> deleteSelected());
        btnEdit.addActionListener(e -> editSelected());

        top.add(new JLabel("Buscar (título/director):"));
        top.add(txtSearch);
        top.add(btnSearch);
        top.add(btnRefresh);
        top.add(btnEdit);
        top.add(btnDelete);

        add(top, BorderLayout.NORTH);
    }

    private void loadAll() {
        try {
            List<Movie> list = dao.findAll();
            refreshTable(list);
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error cargando datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void search() {
        try {
            String q = txtSearch.getText().trim();
            List<Movie> list = q.isEmpty() ? dao.findAll() : dao.search(q);
            refreshTable(list);
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error en búsqueda: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void refreshTable(List<Movie> list) {
        model.setRowCount(0);
        for (Movie m : list) {
            model.addRow(new Object[]{m.getId(), m.getTitulo(), m.getDirector(), m.getAnio(), m.getDuracionMin(), m.getGenero()});
        }
    }

    private void deleteSelected() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una fila para eliminar.", "Aviso", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        int id = (int) model.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar película con ID " + id + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                dao.delete(id);
                loadAll();
                JOptionPane.showMessageDialog(this, "Eliminado correctamente.");
            } catch (SQLException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error al eliminar: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void editSelected() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una fila para editar.", "Aviso", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        int id = (int) model.getValueAt(row, 0);
        try {
            Movie m = dao.findById(id);
            if (m != null) {
                // Abrir panel de edición en una ventana emergente o pasar al panel agregar configurado
                AddMoviePanel amp = new AddMoviePanel();
                amp.loadForEdit(m);
                int option = JOptionPane.showConfirmDialog(this, amp, "Editar película", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
                if (option == JOptionPane.OK_OPTION) {
                    // Guardado al presionar en panel (AddMoviePanel guarda por sí mismo)
                    // Luego refrescar
                    loadAll();
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al cargar película: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
