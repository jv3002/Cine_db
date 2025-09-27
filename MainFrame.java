package cine.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class MainFrame extends JFrame {
    private JToolBar toolbar;
    private JPanel mainPanel;

    public MainFrame() {
        setTitle("Sistema Cartelera - Cine Magenta");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        toolbar = new JToolBar();
        JButton btnAgregar = new JButton("Agregar");
        JButton btnListado = new JButton("Listado");
        JButton btnSalir = new JButton("Salir");

        btnAgregar.addActionListener(this::showAdd);
        btnListado.addActionListener(this::showList);
        btnSalir.addActionListener(e -> System.exit(0));

        toolbar.add(btnAgregar);
        toolbar.add(btnListado);
        toolbar.addSeparator();
        toolbar.add(btnSalir);

        add(toolbar, BorderLayout.NORTH);

        mainPanel = new JPanel(new BorderLayout());
        add(mainPanel, BorderLayout.CENTER);

        // mostrar panel listado por defecto
        showList(null);
    }

    private void showAdd(ActionEvent e) {
        mainPanel.removeAll();
        mainPanel.add(new AddMoviePanel(), BorderLayout.CENTER);
        mainPanel.revalidate();
        mainPanel.repaint();
    }

    private void showList(ActionEvent e) {
        mainPanel.removeAll();
        mainPanel.add(new ListMoviePanel(), BorderLayout.CENTER);
        mainPanel.revalidate();
        mainPanel.repaint();
    }
}
