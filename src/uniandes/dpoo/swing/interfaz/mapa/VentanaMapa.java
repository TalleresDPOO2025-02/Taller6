package uniandes.dpoo.swing.interfaz.mapa;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.ButtonGroup;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

import uniandes.dpoo.swing.interfaz.principal.VentanaPrincipal;
import uniandes.dpoo.swing.mundo.Restaurante;

@SuppressWarnings("serial")
public class VentanaMapa extends JFrame implements ActionListener
{

    private static final String VISITADOS = "VISITADOS";

    private static final String TODOS = "TODOS";

    private PanelMapaVisualizar panelMapa;

    private JRadioButton radioTodos;

    private JRadioButton radioVisitados;

    private VentanaPrincipal ventanaPrincipal;

    public VentanaMapa( VentanaPrincipal ventanaPrincipal )
    {
        this.ventanaPrincipal = ventanaPrincipal;
        setTitle("Mapa de Restaurantes");
        setLayout( new BorderLayout( ) );

        // 1. Agrega el panel donde se muestra el mapa (CENTER)
        panelMapa = new PanelMapaVisualizar( );
        add( panelMapa, BorderLayout.CENTER );

        // 2. Agrega el panel con los RadioButtons y los configura (SOUTH)
        JPanel panelRadios = new JPanel();
        
        radioTodos = new JRadioButton("Todos");
        radioTodos.setActionCommand(TODOS);
        radioTodos.addActionListener(this);
        radioTodos.setSelected(true); 

        radioVisitados = new JRadioButton("Visitados");
        radioVisitados.setActionCommand(VISITADOS);
        radioVisitados.addActionListener(this);

        ButtonGroup grupo = new ButtonGroup();
        grupo.add(radioTodos);
        grupo.add(radioVisitados);

        panelRadios.add(radioTodos);
        panelRadios.add(radioVisitados);
        add( panelRadios, BorderLayout.SOUTH );
        
        // 3. Carga los datos iniciales (Todos los restaurantes)
        panelMapa.actualizarMapa( ventanaPrincipal.getRestaurantes( true ) );

        // 4. Termina de configurar la ventana y la muestra
        pack( );
        setResizable( false );
        setDefaultCloseOperation( DISPOSE_ON_CLOSE );
        setLocationRelativeTo( null );
    }

    public void actionPerformed( ActionEvent e )
    {
        String comando = e.getActionCommand( );
        if( TODOS.equals( comando ) )
        {
            panelMapa.actualizarMapa( ventanaPrincipal.getRestaurantes( true ) );
        }
        else if( VISITADOS.equals( comando ) )
        {
            panelMapa.actualizarMapa( ventanaPrincipal.getRestaurantes( false ) );
        }
    }
}