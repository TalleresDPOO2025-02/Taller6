package uniandes.dpoo.swing.interfaz.mapa;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;

import uniandes.dpoo.swing.mundo.Restaurante;

@SuppressWarnings("serial")
public class PanelMapaVisualizar extends JPanel
{

    private JLabel labMapa;

    private List<Restaurante> restaurantes;

    public PanelMapaVisualizar( )
    {
        setLayout(new BorderLayout()); 
        
        this.labMapa = new JLabel( new ImageIcon( "./imagenes/mapa.png" ) );
        labMapa.setBorder( new LineBorder( Color.DARK_GRAY ) );
        
        add( labMapa, BorderLayout.CENTER ); 
    }

    public void paint( Graphics g )
    {
        super.paint( g );
        Graphics2D g2d = ( Graphics2D )g;
        if (restaurantes != null)
        {
            for (Restaurante r : restaurantes)
            {
                int x = r.getX();
                int y = r.getY();
                
                // 1. Color y dibujo del círculo
                // Rojo si está visitado, Azul/Negro si no lo está.
                g2d.setColor(r.isVisitado() ? Color.RED : Color.BLUE);
                
                // Dibuja un punto más grande (círculo)
                g2d.fillOval(x - 4, y - 4, 8, 8); 
                
                // 2. Dibujo del nombre
                g2d.setColor(Color.BLACK);
                // Dibuja el nombre a la derecha del punto
                g2d.drawString(r.getNombre(), x + 5, y + 3); 
            }
        }
    }
    public void actualizarMapa( List<Restaurante> nuevosRestaurantes )
    {
        this.restaurantes = nuevosRestaurantes;
        repaint( );
    }
}