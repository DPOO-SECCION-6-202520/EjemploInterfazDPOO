package interfaz;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
import java.awt.event.*;

public class PanelLista extends JPanel {
	
	String[] datos = {"Concierto Shakira","Concierto Maluma","Concierto Soda Estereo"};
	
	private JList<String> lista;
	
	public PanelLista() {
		
		setLayout(new BorderLayout());
		
		lista = new JList<>(datos);
		
		lista.setAlignmentX(CENTER_ALIGNMENT);
		lista.setAlignmentY(CENTER_ALIGNMENT);
		
		// Agregar un listener para detectar el click
		lista.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
            	
                // Doble click (opcional)
            	
                if (e.getClickCount() == 1) { 
                    int index = lista.locationToIndex(e.getPoint());
                    if (index != -1) {
                        String seleccionado = lista.getModel().getElementAt(index);
                        JOptionPane.showMessageDialog(null,
                                "Seleccionaste: " + seleccionado,
                                "Información",
                                JOptionPane.INFORMATION_MESSAGE);
                    }
                }
            }
        });
            
		
		add(lista,BorderLayout.CENTER);
		
	}
	
	
	
	
	

}
