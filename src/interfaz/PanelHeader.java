package interfaz;


import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;


public class PanelHeader extends JPanel {
	
private JLabel lblheader;
private JLabel lblicono;
private JLabel lblimgderecha;

public PanelHeader()
{
	setLayout(new FlowLayout(FlowLayout.LEFT));
	
	setOpaque(false); // Fondo transparente para que se vea blanco

	lblicono = new JLabel(new ImageIcon("img/images.jpg"));
	lblicono.setSize(50, 50);
    lblheader = new JLabel("Icono");
    lblheader.setFont(new Font("Arial", Font.BOLD, 20));

    add(lblicono);
    add(lblheader);
    
    lblimgderecha  = new JLabel(new ImageIcon("img/thumb.jpg"));

    lblimgderecha.setHorizontalAlignment(SwingConstants.RIGHT);
    lblimgderecha.setSize(60,60);
    add(lblimgderecha);
	
	
}	

}
