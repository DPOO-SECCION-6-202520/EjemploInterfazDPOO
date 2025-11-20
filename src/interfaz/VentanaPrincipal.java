package interfaz;

import java.awt.*;

import javax.swing.*;

public class VentanaPrincipal extends JFrame {

	private PanelHeader panelSuperior;
	
	private PanelLista panelListadoEventos;
	
	private PanelBotones panelBotones;
	
	public VentanaPrincipal () 
	{
		setSize( 1000, 680 );
        setResizable( true );
        setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );
        setLayout(new BorderLayout());
        
        panelBotones= new PanelBotones(this);
        
        add(panelBotones,BorderLayout.SOUTH);
        
        panelListadoEventos = new PanelLista();
        
        add(panelListadoEventos,BorderLayout.CENTER);
        
        
        panelSuperior= new PanelHeader();
        add(panelSuperior,BorderLayout.NORTH);
//        panelSuperior.setLayout();
        
		
	}
	
	public void cerrarVentanaAbrirOtra() 
	{
		setVisible(false);
		JFrame nuevaVentana= new JFrame();
		nuevaVentana.setSize( 1000, 680 );
		nuevaVentana.setResizable( true );
		nuevaVentana.setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );
		nuevaVentana.setLayout(new BorderLayout());
		nuevaVentana.setVisible(true);
	}
	
    public static void main( String[] args )
    {

        VentanaPrincipal interfaz = new VentanaPrincipal( );
        interfaz.setVisible(true) ;
       
    }
}
