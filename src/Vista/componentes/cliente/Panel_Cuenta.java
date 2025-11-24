/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Vista.componentes.cliente;

import modelos.Usuario;
import javax.swing.*;
import java.awt.*;

/**
 *
 * @author isaaciturralde
 */
public class Panel_Cuenta extends JPanel {

    public Panel_Cuenta(Usuario user, Runnable accionVolver) {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE); // O el color de fondo que prefieras

        // --- Encabezado con botón Volver ---
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setOpaque(false);
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JButton btnVolver = new JButton("← Volver al Feed");
        btnVolver.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnVolver.setFocusPainted(false);
        btnVolver.setBackground(Color.WHITE);
        btnVolver.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        btnVolver.setPreferredSize(new Dimension(120, 30));

        // Al hacer clic, ejecutamos la acción que nos pasa el padre (Panel_Cliente)
        btnVolver.addActionListener(e -> accionVolver.run());

        topPanel.add(btnVolver);
        add(topPanel, BorderLayout.NORTH);

        // --- Contenido ---
        JLabel lbl = new JLabel("Ajustes de Cuenta de " + user.getNombreUsuario(), SwingConstants.CENTER);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 20));
        add(lbl, BorderLayout.CENTER);
    }
}
