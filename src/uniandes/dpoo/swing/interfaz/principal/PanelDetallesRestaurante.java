package uniandes.dpoo.swing.interfaz.principal;

import java.awt.Color;
import java.awt.GridLayout;

import javax.swing.ImageIcon;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;

import uniandes.dpoo.swing.mundo.Restaurante;

@SuppressWarnings("serial")
public class PanelDetallesRestaurante extends JPanel
{

    private JLabel labNombre;

    private JLabel labCalificacion;

    private JCheckBox chkVisitado;

    public PanelDetallesRestaurante( )
    {
        // 1. Configuración del panel
        // Se usa GridLayout (3 filas x 1 columna) para apilar los detalles verticalmente.
        setBorder( new TitledBorder( new LineBorder( Color.GRAY ), "Detalles del Restaurante" ) );
        setLayout( new GridLayout( 3, 1 ) );

        // 2. Configura la etiqueta para el nombre
        labNombre = new JLabel( "Nombre:" );
        add( labNombre );

        // 3. Configura la etiqueta para la calificación
        labCalificacion = new JLabel( );
        labCalificacion.setIcon( buscarIconoCalificacion( 0 ) );
        add( labCalificacion );

        // 4. Configura el checkbox para indicar si ya se visitó o no el restaurante
        chkVisitado = new JCheckBox( "Visitado" );
        // Importante: Deshabilitar el checkbox para que solo muestre el estado, no permita la edición
        chkVisitado.setEnabled( false ); 
        add( chkVisitado );
        
        // Inicializa los detalles vacíos (o por defecto)
        actualizarRestaurante( null );
    }

    private void actualizarRestaurante( String nombre, int calificacion, boolean visitado )
    {
        labNombre.setText( "Nombre: " + nombre );
        labCalificacion.setIcon( buscarIconoCalificacion( calificacion ) );
        chkVisitado.setSelected( visitado );
    }

    public void actualizarRestaurante( Restaurante r )
    {
        if (r != null)
        {
            this.actualizarRestaurante( r.getNombre( ), r.getCalificacion( ), r.isVisitado( ) ); 
        }
        else
        {
            this.actualizarRestaurante( "(Ninguno)", 0, false );
        }
    }


    private ImageIcon buscarIconoCalificacion( int calificacion )
    {
        if (calificacion < 0 || calificacion > 5)
        {
            calificacion = 0;
        }
        String imagen = "./imagenes/stars" + calificacion + ".png";
        return new ImageIcon( imagen );
    }
}