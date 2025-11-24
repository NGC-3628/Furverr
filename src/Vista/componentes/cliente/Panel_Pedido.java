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
public class Panel_Pedido extends JFrame {

    public Panel_Pedido(Usuario user) {
        setTitle("Mis Pedidos - " + user.getNombreUsuario());
        setSize(800, 600); // Un tamaño razonable para una lista de pedidos
        setLocationRelativeTo(null); // Centrar en pantalla
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Solo cerrar esta ventana, no la app entera
        
        // Contenido de ejemplo
        JLabel lbl = new JLabel("Historial de Pedidos", SwingConstants.CENTER);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 18));
        add(lbl);
    }
}
