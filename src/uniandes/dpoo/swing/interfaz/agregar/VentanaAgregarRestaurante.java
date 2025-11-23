package uniandes.dpoo.swing.interfaz.agregar;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;

import uniandes.dpoo.swing.interfaz.principal.VentanaPrincipal;

@SuppressWarnings("serial")
public class VentanaAgregarRestaurante extends JFrame
{
    private PanelEditarRestaurante panelDetalles;

    private PanelBotonesAgregar panelBotones;

    private PanelMapaAgregar panelMapa;

    private VentanaPrincipal ventanaPrincipal;

    public VentanaAgregarRestaurante( VentanaPrincipal principal )
    {
        this.ventanaPrincipal = principal;
        setTitle( "Nuevo Restaurante" );
        setLayout( new BorderLayout( ) );

        panelMapa = new PanelMapaAgregar( );
        panelDetalles = new PanelEditarRestaurante( );
        panelBotones = new PanelBotonesAgregar( this );

        add( panelMapa, BorderLayout.CENTER );

        JPanel panelSur = new JPanel( );
        panelSur.setLayout( new GridLayout( 2, 1 ) ); 
        
        panelSur.add( panelDetalles ); 
        panelSur.add( panelBotones );
        
        add( panelSur, BorderLayout.SOUTH );
        pack( );
        setLocationRelativeTo( null );
        setDefaultCloseOperation( DISPOSE_ON_CLOSE );
        setResizable( false );
    }

    public void agregarRestaurante( )
    {
        String nombre = panelDetalles.getNombre( );
        int calificacion = panelDetalles.getCalificacion( );
        boolean visitado = panelDetalles.getVisitado( );
        int[] coords = panelMapa.getCoordenadas( );
        int x = coords[0];
        int y = coords[1];
        if (nombre.trim().isEmpty())
        {
            return; 
        }

        ventanaPrincipal.agregarRestaurante( nombre, calificacion, x, y, visitado );
        cerrarVentana( );
    }

    public void cerrarVentana( )
    {
        dispose( );
    }

}