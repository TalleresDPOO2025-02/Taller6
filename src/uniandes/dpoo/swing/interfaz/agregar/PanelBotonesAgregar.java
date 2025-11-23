package uniandes.dpoo.swing.interfaz.agregar;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JPanel;

@SuppressWarnings("serial")
public class PanelBotonesAgregar extends JPanel implements ActionListener
{
    /**
     * El comando utilizado para el botón que sirve para crear un nuevo restaurante
     */
    private static final String CREAR = "nuevo";

    /**
     * El comando utilizado para el botón que sirve para cerrar la ventana sin crear un restaurante
     */
    private static final String CERRAR = "cerrar"; 

    private JButton butCrear;
    private JButton butCerrar;

    /**
     * La ventana principal de la aplicación
     */
    private VentanaAgregarRestaurante ventanaPrincipal;

    public PanelBotonesAgregar( VentanaAgregarRestaurante ventanaPrincipal )
    {
        this.ventanaPrincipal = ventanaPrincipal;

        setLayout( new FlowLayout( ) );

        // 1. Agrega el botón para crear el restaurante
        butCrear = new JButton( "Crear restaurante" );
        butCrear.setActionCommand( CREAR );
        butCrear.addActionListener( this );
        add( butCrear );

        // 2. Agrega el boton para cerrar la ventana
        butCerrar = new JButton( "Cerrar" );
        butCerrar.setActionCommand( CERRAR );
        butCerrar.addActionListener( this );
        add( butCerrar );
    }

    public void actionPerformed( ActionEvent e )
    {
        String comando = e.getActionCommand( );
        if( comando.equals( CREAR ) )
        {
            // Llama a la lógica de la ventana para agregar el restaurante
            ventanaPrincipal.agregarRestaurante( );
        }
        else if( comando.equals( CERRAR ) )
        {
            // Llama a la lógica de la ventana para cerrarla
            ventanaPrincipal.cerrarVentana( );
        }
    }
}