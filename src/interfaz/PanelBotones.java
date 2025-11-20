package interfaz;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;


public class PanelBotones extends JPanel implements ActionListener {
	
	private JButton boton1;
	
	private JButton boton2;
	
	private JButton boton3;
	
	private JButton boton4;
	
	private JButton boton5;
	
	public final static String COMPRAR_TIQUETE = "Comprar tiquete";
	public final static String REVENDER_TIQUETE = "Revender tiquetes";
	
	public final static String NAVEGAR_VENTANA = "Navegar ventana";
	
	private VentanaPrincipal ventanaPrincipal;
	
	
	public PanelBotones(VentanaPrincipal pVentanaPrincipal) 
	{
			ventanaPrincipal= pVentanaPrincipal;
			
            setLayout(new GridLayout(1,5,20,20));
        
		 	boton1 = new JButton("Comprar Tiquete");
		 	boton1.setActionCommand(COMPRAR_TIQUETE);
		 	boton1.addActionListener(this);
		 	boton1.setSize(100, 50);
	        add(boton1);
	        boton2 = new JButton("Revender Tiquete");
	        add(boton2);
	        boton2.setActionCommand(REVENDER_TIQUETE);
	        boton2.addActionListener(this);
	        
	        boton3 = new JButton("Ver Lista de tiquetes");
	        add(boton3);
	        boton3.setActionCommand(NAVEGAR_VENTANA);
	        boton3.addActionListener(this);
	        
	        boton4 = new JButton("Ver Perfil");
	        add(boton4);
	        boton5 = new JButton("Cerrar Sesión/Salir");
	        add(boton5);
	        

		
	}

	@Override
	public void actionPerformed(ActionEvent pEvento) {
		// TODO Auto-generated method stub
		
		if( COMPRAR_TIQUETE.equals( pEvento.getActionCommand( ) ) )
        {
			 String numTiquetes= JOptionPane.showInputDialog("Ingresa cuantos tiquetes quieres comprar");
			 System.out.println(numTiquetes);
        }
		else if(REVENDER_TIQUETE.equals( pEvento.getActionCommand( ) )) 
		{
			 int valor= JOptionPane.showConfirmDialog(null, "¿Desea ocultar el último botón?");
			 
			 System.out.println(valor);
			 
			 if (valor == 0) 
			 {
				 boton5.setVisible(false);
			 }
			 else 
			 {
				 boton5.setVisible(true);
			 }
			 
			 
		}
		else if(NAVEGAR_VENTANA.equals(pEvento.getActionCommand())) 
		{
			ventanaPrincipal.cerrarVentanaAbrirOtra();
		}
		
	}

	
}
