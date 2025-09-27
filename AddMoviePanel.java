package cine.ui;

import cine.dao.MovieDAO;
import cine.model.Movie;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.SQLException;

public class AddMoviePanel extends JPanel {
    private JTextField txtId, txtTitulo, txtDirector, txtAnio, txtDuracion;
    private JComboBox<String> cbGenero;
    private JButton btnSave, btnClear;
    private MovieDAO dao;
    private boolean isEdit = false; // si true, actualiza en lugar de insertar

    private static final String[] GENEROS = {
            "Comedia", "Drama", "Acción", "Terror", "Romance", "Ciencia ficción", "Suspenso"
    };

    public AddMoviePanel() {
        dao = new MovieDAO();
        initComponents();
    }

    private void initComponents() {
        setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblId = new JLabel("ID (autogenerado):");
        txtId = new JTextField(10);
        txtId.setEnabled(false); // no permitir editar id
        JLabel lblTitulo = new JLabel("Título:");
        txtTitulo = new JTextField(25);
        JLabel lblDirector = new JLabel("Director:");
        txtDirector = new JTextField(20);
        JLabel lblAnio = new JLabel("Año:");
        txtAnio = new JTextField(6);
        JLabel lblDur = new JLabel("Duración (min):");
        txtDuracion = new JTextField(6);
        JLabel lblGenero = new JLabel("Género:");
        cbGenero = new JComboBox<>(GENEROS);

        btnSave = new JButton("Guardar");
        btnClear = new JButton("Limpiar");

        btnSave.addActionListener(this::onSave);
        btnClear.addActionListener(e -> clearFields());

        int y = 0;
        c.gridx = 0; c.gridy = y; add(lblId, c);
        c.gridx = 1; add(txtId, c); y++;
        c.gridx = 0; c.gridy = y; add(lblTitulo, c);
        c.gridx = 1; add(txtTitulo, c); y++;
        c.gridx = 0; c.gridy = y; add(lblDirector, c);
        c.gridx = 1; add(txtDirector, c); y++;
        c.gridx = 0; c.gridy = y; add(lblAnio, c);
        c.gridx = 1; add(txtAnio, c); y++;
        c.gridx = 0; c.gridy = y; add(lblDur, c);
        c.gridx = 1; add(txtDuracion, c); y++;
        c.gridx = 0; c.gridy = y; add(lblGenero, c);
        c.gridx = 1; add(cbGenero, c); y++;
        c.gridx = 0; c.gridy = y; add(btnSave, c);
        c.gridx = 1; add(btnClear, c);
    }

    private void onSave(ActionEvent e) {
        try {
            // Validaciones: campos obligatorios
            if (txtTitulo.getText().trim().isEmpty() ||
                    txtAnio.getText().trim().isEmpty() ||
                    cbGenero.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this, "Completa todos los campos obligatorios (Título, Año, Género).", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int anio;
            int dur;
            try {
                anio = Integer.parseInt(txtAnio.getText().trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Año debe ser un número válido.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                dur = txtDuracion.getText().trim().isEmpty() ? 0 : Integer.parseInt(txtDuracion.getText().trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Duración debe ser un número válido.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // rango razonable para año (ejemplo)
            if (anio < 1888 || anio > 2100) {
                JOptionPane.showMessageDialog(this, "Introduce un año válido (1888 - 2100).", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Movie m = new Movie();
            if (isEdit && !txtId.getText().trim().isEmpty()) {
                m.setId(Integer.parseInt(txtId.getText().trim()));
            }
            m.setTitulo(txtTitulo.getText().trim());
            m.setDirector(txtDirector.getText().trim());
            m.setAnio(anio);
            m.setDuracionMin(dur);
            m.setGenero((String) cbGenero.getSelectedItem());

            if (isEdit && m.getId() != null) {
                dao.update(m);
                JOptionPane.showMessageDialog(this, "Película actualizada correctamente.");
            } else {
                dao.add(m);
                JOptionPane.showMessageDialog(this, "Película agregada correctamente. ID: " + m.getId());
            }
            clearFields();
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error de base de datos: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void loadForEdit(Movie m) {
        if (m == null) return;
        isEdit = true;
        txtId.setText(String.valueOf(m.getId()));
        txtTitulo.setText(m.getTitulo());
        txtDirector.setText(m.getDirector());
        txtAnio.setText(String.valueOf(m.getAnio()));
        txtDuracion.setText(String.valueOf(m.getDuracionMin()));
        cbGenero.setSelectedItem(m.getGenero());
    }

    public void clearFields() {
        isEdit = false;
        txtId.setText("");
        txtTitulo.setText("");
        txtDirector.setText("");
        txtAnio.setText("");
        txtDuracion.setText("");
        cbGenero.setSelectedIndex(0);
    }
}
