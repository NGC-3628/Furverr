// Reemplaza tu archivo: Vista/TarjetaObra.java
package Vista;

import modelos.Ilustracion;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
// NO HAY CAMBIOS AQUÍ, SOLO ASEGÚRATE DE QUE Estilos.java ESTÉ EN EL MISMO PAQUETE

public class TarjetaObra extends JPanel {

    public TarjetaObra(Ilustracion ilustracion) {
        initComponent(ilustracion);
    }

    private void initComponent(Ilustracion ilustracion) {
        setLayout(new BorderLayout(5, 5));
        // ================== INICIO DEL CAMBIO ==================
        setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(Estilos.COLOR_BORDE, 1), // Borde de Estilos
                new EmptyBorder(8, 8, 8, 8)
        ));
        setBackground(Estilos.COLOR_FONDO_BLANCO); // Fondo de Estilos
        // =================== FIN DEL CAMBIO ====================
        setPreferredSize(new Dimension(240, 300));
        setMaximumSize(new Dimension(240, 300));

        // Imagen
        JLabel lblImagen = new JLabel();
        lblImagen.setHorizontalAlignment(SwingConstants.CENTER);
        lblImagen.setPreferredSize(new Dimension(220, 160));
        lblImagen.setOpaque(true);
        // ================== INICIO DEL CAMBIO ==================
        lblImagen.setBackground(Estilos.COLOR_FONDO_GRIS); // Estilo

        ImageIcon icon = ilustracion.getImageIcon();
        if (icon != null && icon.getImage() != null) {
            Image img = icon.getImage().getScaledInstance(220, 160, Image.SCALE_SMOOTH);
            lblImagen.setIcon(new ImageIcon(img));
        } else {
            lblImagen.setText("Imagen no disponible");
            lblImagen.setForeground(Estilos.COLOR_TEXTO_SECUNDARIO); // Estilo
        }
        add(lblImagen, BorderLayout.NORTH);

        // Información
        JPanel pInfo = new JPanel();
        pInfo.setLayout(new BoxLayout(pInfo, BoxLayout.Y_AXIS));
        pInfo.setBorder(new EmptyBorder(8, 5, 5, 5));
        pInfo.setBackground(Estilos.COLOR_FONDO_BLANCO); // Estilo

        JLabel lblTitulo = new JLabel(ilustracion.getTitulo());
        lblTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblTitulo.setFont(Estilos.FUENTE_TEXTO_BOLD); // Estilo
        lblTitulo.setForeground(Estilos.COLOR_TEXTO_PRINCIPAL); // Estilo
        pInfo.add(lblTitulo);

        String desc = ilustracion.getDescripcion();
        if (desc.length() > 70) {
            desc = desc.substring(0, 67) + "...";
        }
        JLabel lblDescripcion = new JLabel("<html><p style='width:190px;'>" + desc + "</p></html>");
        lblDescripcion.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblDescripcion.setFont(Estilos.FUENTE_TEXTO_SECUNDARIO); // Estilo
        lblDescripcion.setForeground(Estilos.COLOR_TEXTO_SECUNDARIO); // Estilo
        pInfo.add(lblDescripcion);

        pInfo.add(Box.createVerticalGlue()); // Empuja precio y botón hacia abajo

        JLabel lblPrecio = new JLabel(String.format("$%.2f", ilustracion.getPrecio()));
        lblPrecio.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblPrecio.setFont(Estilos.FUENTE_TEXTO_BOLD); // Estilo
        lblPrecio.setForeground(Estilos.COLOR_TEXTO_LINK); // Estilo
        pInfo.add(lblPrecio);
        pInfo.add(Box.createVerticalStrut(Estilos.ESPACIO_PEQUENO));

        JButton btnSolicitar = new JButton("Solicitar");
        Estilos.estilizarBotonPrimario(btnSolicitar); // Estilo
        btnSolicitar.setAlignmentX(Component.LEFT_ALIGNMENT);
        // =================== FIN DEL CAMBIO ====================
        pInfo.add(btnSolicitar);

        add(pInfo, BorderLayout.CENTER);
    }
}
