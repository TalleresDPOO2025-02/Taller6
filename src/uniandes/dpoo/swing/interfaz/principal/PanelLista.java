package uniandes.dpoo.swing.interfaz.principal;

import java.awt.BorderLayout;
import java.util.List;

import javax.swing.DefaultListModel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;
import javax.swing.border.TitledBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import uniandes.dpoo.swing.mundo.Restaurante;

@SuppressWarnings("serial")
public class PanelLista extends JPanel implements ListSelectionListener
{

    private JList<Restaurante> listaDeRestaurantes;

    private DefaultListModel<Restaurante> dataModel;

    private VentanaPrincipal ventanaPrincipal;

    public PanelLista( VentanaPrincipal ventanaPrincipal )
    {
        this.ventanaPrincipal = ventanaPrincipal;
        setBorder( new TitledBorder( "Restaurantes" ) );
        setLayout( new BorderLayout( ) );

        // Crea la lista con un modelo de datos en el que puede haber sólo restaurantes
        dataModel = new DefaultListModel<>( );
        listaDeRestaurantes = new JList<>( dataModel );
        listaDeRestaurantes.setSelectionMode( ListSelectionModel.SINGLE_SELECTION );
        
        // Asocia este panel como el escuchador de eventos de selección
        listaDeRestaurantes.addListSelectionListener( this );

        // Crear un panel con barras de desplazamiento para la lista
        JScrollPane scroll = new JScrollPane( listaDeRestaurantes );
        scroll.setHorizontalScrollBarPolicy( JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED );
        scroll.setVerticalScrollBarPolicy( JScrollPane.VERTICAL_SCROLLBAR_ALWAYS );

        add( scroll, BorderLayout.CENTER );
    }


    public void actualizarRestaurantes( List<Restaurante> restaurantes )
    {
        dataModel.clear();
        dataModel.addAll( restaurantes );
        if (dataModel.getSize() > 0)
        {
            listaDeRestaurantes.setSelectedIndex( 0 );
        }
    }

    public void valueChanged( ListSelectionEvent e )
    {
        if (e.getValueIsAdjusting())
        {
            return;
        }
        Restaurante seleccionado = listaDeRestaurantes.getSelectedValue( );

        this.ventanaPrincipal.cambiarRestauranteSeleccionado( seleccionado );
    }

    public void seleccionarRestaurante( Restaurante restaurante )
    {
        listaDeRestaurantes.setSelectedValue( restaurante, true );
    }

}