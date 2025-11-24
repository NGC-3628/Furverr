package Vista.componentes.cliente;

import Vista.Estilos;
import Vista.componentes.PreviewGig;
import database.GestorDeDatos;
import modelos.Ilustracion;
import modelos.Ilustrador;
import modelos.Usuario;

import javax.swing.*;
import javax.swing.border.AbstractBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

public class PanelFeed extends JPanel {

    private JPanel feedContainer;
    private JPanel col1, col2, col3;
    private JButton btnOrderBy;
    
    // Lista en memoria para poder ordenar sin volver a consultar a la BD
    private List<Ilustracion> listaActualGigs;
    
    private Component parentContext;

    public PanelFeed() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        setBorder(null);

        this.listaActualGigs = new ArrayList<>();

        // 1. Barra Superior (Filtros)
        add(crearTopBar(), BorderLayout.NORTH);

        // 2. Área de Scroll
        JScrollPane scroll = crearAreaFeed();
        add(scroll, BorderLayout.CENTER);

        // 3. Carga Inicial
        cargarFeed(""); 
    }
    
    public void setParentContext(Component parent) {
        this.parentContext = parent;
    }

    private JPanel crearTopBar() {
        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        topBar.setBackground(Color.WHITE);
        topBar.setBorder(new EmptyBorder(10, 20, 0, 20));

        btnOrderBy = new JButton("Order by ▾");
        btnOrderBy.setFont(new Font("SansSerif", Font.PLAIN, 14));
        btnOrderBy.setBackground(Color.WHITE);
        btnOrderBy.setFocusPainted(false);
        btnOrderBy.setBorder(new LineBorder(Color.LIGHT_GRAY, 1, true));
        btnOrderBy.setPreferredSize(new Dimension(180, 35)); // Un poco más ancho
        btnOrderBy.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JPopupMenu menuOrden = new JPopupMenu();
        menuOrden.setBackground(Color.WHITE);
        menuOrden.setBorder(new LineBorder(Color.LIGHT_GRAY));
        
        String[] opciones = {"Relevancia", "Lo más nuevo", "Precio: Menor a Mayor", "Precio: Mayor a Menor"};
        
        for (String op : opciones) {
            JMenuItem item = new JMenuItem(op);
            item.setBackground(Color.WHITE);
            item.setFont(new Font("SansSerif", Font.PLAIN, 12));
            
            item.addActionListener(e -> {
                btnOrderBy.setText(op);
                // USAMOS LA NUEVA CLASE PARA ORDENAR
                OrderClientFeed.aplicarOrden(listaActualGigs, op);
                // VOLVEMOS A PINTAR LA LISTA YA ORDENADA
                renderizarGigs(); 
            });
            menuOrden.add(item);
        }

        btnOrderBy.addActionListener(e -> menuOrden.show(btnOrderBy, 0, btnOrderBy.getHeight()));
        topBar.add(btnOrderBy);
        return topBar;
    }

    private JScrollPane crearAreaFeed() {
        feedContainer = new JPanel(new GridLayout(1, 3, 20, 0)); 
        feedContainer.setBackground(Color.WHITE);
        feedContainer.setBorder(new EmptyBorder(20, 40, 20, 40)); 

        col1 = new JPanel(); col1.setLayout(new BoxLayout(col1, BoxLayout.Y_AXIS)); col1.setBackground(Color.WHITE);
        col2 = new JPanel(); col2.setLayout(new BoxLayout(col2, BoxLayout.Y_AXIS)); col2.setBackground(Color.WHITE);
        col3 = new JPanel(); col3.setLayout(new BoxLayout(col3, BoxLayout.Y_AXIS)); col3.setBackground(Color.WHITE);

        feedContainer.add(col1);
        feedContainer.add(col2);
        feedContainer.add(col3);

        JScrollPane scroll = new JScrollPane(feedContainer);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(20);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        
        return scroll;
    }

    /**
     * Método 1: Obtiene datos de la BD y luego renderiza.
     */
    public void cargarFeed(String busqueda) {
        // 1. Obtener datos frescos de la BD
        this.listaActualGigs = GestorDeDatos.buscarGigsActivos(busqueda);
        
        // 2. Resetear el botón de orden
        btnOrderBy.setText("Order by ▾");
        
        // 3. Renderizar
        renderizarGigs();
    }

    /**
     * Método 2: Pinta los Gigs que hay en memoria (listaActualGigs).
     * Se llama desde cargarFeed() o desde el botón de Ordenar.
     */
    private void renderizarGigs() {
        col1.removeAll();
        col2.removeAll();
        col3.removeAll();

        if (listaActualGigs.isEmpty()) {
            JLabel emptyLabel = new JLabel("No se encontraron resultados.");
            emptyLabel.setFont(Estilos.FUENTE_TITULO_H3);
            col2.add(emptyLabel); 
        } else {
            int contador = 0;
            for (Ilustracion gig : listaActualGigs) {
                JPanel card = crearTarjetaGig(gig);
                
                if (contador % 3 == 0) {
                    col1.add(card); col1.add(Box.createVerticalStrut(20));
                } else if (contador % 3 == 1) {
                    col2.add(card); col2.add(Box.createVerticalStrut(20));
                } else {
                    col3.add(card); col3.add(Box.createVerticalStrut(20));
                }
                contador++;
            }
        }

        feedContainer.revalidate();
        feedContainer.repaint();
    }

    private JPanel crearTarjetaGig(Ilustracion gig) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(new LineBorder(new Color(230,230,230), 1, true)); 
        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        
        card.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) { abrirPreview(gig); }
            public void mouseEntered(MouseEvent e) { card.setBorder(new LineBorder(Color.BLACK, 1, true)); }
            public void mouseExited(MouseEvent e) { card.setBorder(new LineBorder(new Color(230,230,230), 1, true)); }
        });

        // 1. Imagen
        JLabel lblImg = new JLabel();
        lblImg.setOpaque(true);
        lblImg.setBackground(new Color(245,245,245));
        lblImg.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        if (gig.getRutaImagen() != null) {
            try {
                ImageIcon icon = new ImageIcon(gig.getRutaImagen());
                Image img = icon.getImage();
                int w = 300; 
                int h = (int) (w * ((double) icon.getIconHeight() / icon.getIconWidth()));
                if(h > 400) h = 400; 
                
                img = img.getScaledInstance(w, h, Image.SCALE_SMOOTH);
                lblImg.setIcon(new ImageIcon(img));
            } catch(Exception e) { lblImg.setText("Err Img"); }
        } else {
            lblImg.setPreferredSize(new Dimension(300, 200));
            lblImg.setText("Sin imagen");
        }
        card.add(lblImg);

        // 2. Info del Autor
        JPanel pAutor = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        pAutor.setBackground(Color.WHITE);
        pAutor.setAlignmentX(Component.CENTER_ALIGNMENT);
        pAutor.setMaximumSize(new Dimension(300, 40)); 
        
        Usuario autor = GestorDeDatos.obtenerUsuario(gig.getNombreAutor());
        String nombreMostrar = gig.getNombreAutor();
        String rutaFoto = "";
        
        if (autor instanceof Ilustrador) {
            Ilustrador ilu = (Ilustrador) autor;
            if(ilu.getNombreMostrado() != null && !ilu.getNombreMostrado().isEmpty()) 
                nombreMostrar = ilu.getNombreMostrado();
            rutaFoto = ilu.getRutaFotoPerfil();
        }

        JLabel lblAvatar = new JLabel();
        lblAvatar.setPreferredSize(new Dimension(24, 24));
        if (rutaFoto != null && !rutaFoto.isEmpty()) {
            try {
                ImageIcon avaIcon = new ImageIcon(rutaFoto);
                Image avaImg = avaIcon.getImage().getScaledInstance(24, 24, Image.SCALE_SMOOTH);
                lblAvatar.setIcon(new ImageIcon(avaImg));
            } catch(Exception e){}
        }
        lblAvatar.setBorder(new LineBorder(Color.LIGHT_GRAY, 1, true));
        
        JLabel lblName = new JLabel(nombreMostrar);
        lblName.setFont(new Font("SansSerif", Font.BOLD, 12));
        JLabel lblLevel = new JLabel("Nivel Nuevo");
        lblLevel.setFont(new Font("SansSerif", Font.PLAIN, 10));
        lblLevel.setForeground(Color.GRAY);

        pAutor.add(lblAvatar);
        pAutor.add(lblName);
        pAutor.add(lblLevel);
        card.add(pAutor);

        // 3. Título
        JTextArea txtTitulo = new JTextArea(gig.getTitulo());
        txtTitulo.setFont(new Font("SansSerif", Font.PLAIN, 14));
        txtTitulo.setLineWrap(true);
        txtTitulo.setWrapStyleWord(true);
        txtTitulo.setEditable(false);
        txtTitulo.setFocusable(false);
        txtTitulo.setBackground(Color.WHITE);
        txtTitulo.setBorder(new EmptyBorder(0, 10, 5, 10));
        txtTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        txtTitulo.setMaximumSize(new Dimension(300, 50));
        
        txtTitulo.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) { abrirPreview(gig); }
            public void mouseEntered(MouseEvent e) { card.setBorder(new LineBorder(Color.BLACK, 1, true)); }
            public void mouseExited(MouseEvent e) { card.setBorder(new LineBorder(new Color(230,230,230), 1, true)); }
        });
        card.add(txtTitulo);

        // 4. Footer
        JPanel pFooter = new JPanel(new BorderLayout());
        pFooter.setBackground(Color.WHITE);
        pFooter.setBorder(new EmptyBorder(5, 10, 10, 10));
        pFooter.setMaximumSize(new Dimension(300, 30));
        pFooter.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblStar = new JLabel("★ 5.0 (1)"); 
        lblStar.setFont(new Font("SansSerif", Font.BOLD, 12));
        
        JLabel lblPrice = new JLabel("DESDE US$" + gig.getPrecio());
        lblPrice.setFont(new Font("SansSerif", Font.BOLD, 14));
        
        pFooter.add(lblStar, BorderLayout.WEST);
        pFooter.add(lblPrice, BorderLayout.EAST);
        card.add(pFooter);

        return card;
    }

    private void abrirPreview(Ilustracion gig) {
        Usuario u = GestorDeDatos.obtenerUsuario(gig.getNombreAutor());
        if (u instanceof Ilustrador) {
            PreviewGig preview = new PreviewGig(gig, (Ilustrador)u, null);
            preview.setVisible(true);
        }
    }
    
    // Clase interna para bordes redondeados (opcional, para la barra de búsqueda si la usas)
    private static class RoundedBorder extends AbstractBorder {
        private int radius;
        RoundedBorder(int radius) { this.radius = radius; }
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(Color.LIGHT_GRAY);
            g2.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
        }
        public Insets getBorderInsets(Component c) { return new Insets(radius/2, radius/2, radius/2, radius/2); }
        public Insets getBorderInsets(Component c, Insets insets) { return getBorderInsets(c); }
    }
}