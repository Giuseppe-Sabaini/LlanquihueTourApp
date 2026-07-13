package ui;
/**
 * Ventana Principal de la interfaz grafica de usuario para la aplicacion Llanquihue Tour.
 * Hereda de JFrame y proporciona controles interactivos para visualizar el historial
 * de servicio turistico y registrar nuevas excursiones aplicando polimorfismo.
 *
 * @author Giuseppe Sabaini
 * @Version 1.0
 */

import data.GestorEntidades;
import model.*;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaPrincipal extends JFrame {

    private JButton btnRegistrar;
    private JButton btnHistorial;
    private JScrollPane scroll;
    private GestorEntidades gestor = new GestorEntidades();
    public VentanaPrincipal(){

        setTitle("Llanquihue Tour");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        btnHistorial = new JButton("Historial de Excursion");
        btnHistorial.setBounds(90, 30, 200, 40);

        btnRegistrar = new JButton("Registrar Excursion");
        btnRegistrar.setBounds(90, 80, 200, 40);

        add(btnHistorial);
        add(btnRegistrar);


        btnHistorial.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                //El String de aca Acumulara todo lo de Historial
                String historial = "";

                //Esto Recorre todo el ArrayList
                for (Registrable r : gestor.getResumen()) {

                    //Excursión Cultural
                    if (r instanceof ExcursionCultural) {
                        ExcursionCultural ex = (ExcursionCultural) r;
                        historial += "=== Excursión Cultural ===\n";
                        historial += "Nombre: " + ex.getNombre() + "\n";
                        historial += "Duración: " + ex.getDuracionHoras() + " horas\n";
                        historial += "Lugar Turístico: " + ex.getLugarTuristico() + "\n";
                        historial += "Lugar Histórico: " + ex.getLugarHistorico() + "\n";
                        historial += "Ciudad: " + ex.getCiudadActual() + "\n\n";

                        //Ruta Gastronómica
                    } else if (r instanceof RutaGastronomica) {
                        RutaGastronomica rg = (RutaGastronomica) r;
                        historial += "=== Ruta Gastronómica ===\n";
                        historial += "Nombre: " + rg.getNombre() + "\n";
                        historial += "Duración: " + rg.getDuracionHoras() + " horas\n";
                        historial += "Lugar Turístico: " + rg.getLugarTuristico() + "\n";
                        historial += "Número de paradas: " + rg.getNumeroDeParadas() + "\n";
                        historial += "Comida Consumida: " + rg.getComidaConsumida() + "\n\n";

                        //Paseo Lacustre
                    } else if (r instanceof PaseoLacustre) {
                        PaseoLacustre pl = (PaseoLacustre) r;
                        historial += "=== Paseo Lacustre ===\n";
                        historial += "Nombre: " + pl.getNombre() + "\n";
                        historial += "Duración: " + pl.getDuracionHoras() + " horas\n";
                        historial += "Lugar Turístico: " + pl.getLugarTuristico() + "\n";
                        historial += "Tipo de Embarcación: " + pl.getTipoEmbarcacion() + "\n";
                        historial += "Personas a bordo: " + pl.getPersonasAbordo() + "\n\n";
                    }
                }

                //Esto crea la interfaz para mostrar el texto
                JTextArea areaTexto = new JTextArea(historial);
                areaTexto.setEditable(false); //Esto evita que se pueda modificar el texto

                JScrollPane scroll = new JScrollPane(areaTexto);
                scroll.setPreferredSize(new java.awt.Dimension(350, 200));


                JOptionPane.showMessageDialog(null, scroll, "Historial de Servicios Turísticos", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        btnRegistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                //Esto Muestra las opciones disponibles de Tours
                String[] opciones = {"Excursión Cultural", "Ruta Gastronómica", "Paseo Lacustre"};

                // Mostrar un menú desplegable para que el usuario elija qué registrar
                String seleccion = (String) JOptionPane.showInputDialog(
                        null, //Esta parte es para centrar la ventana
                        "Seleccione el tipo de servicio turístico que desea registrar:",
                        "Registrar Nuevo Tour",
                        JOptionPane.QUESTION_MESSAGE,
                        null,
                        opciones, //Esto es lo que transforma la caja de texto en un menu desplegable
                        opciones[0]
                );

                try {
                    //Esto pedira los datos de Servicio turistico a cualquier Excursion elegida
                    String nombre = JOptionPane.showInputDialog("Ingrese el nombre del tour:");
                    if (nombre == null || nombre.trim().isEmpty()) return;

                    String duracionStr = JOptionPane.showInputDialog("Ingrese la duración (en Horas):");
                    if (duracionStr == null) return;
                    int duracionHoras = Integer.parseInt(duracionStr); // Convierte el texto a número entero

                    String lugarTuristico = JOptionPane.showInputDialog("Ingrese el lugar turístico principal:");
                    if (lugarTuristico == null || lugarTuristico.trim().isEmpty()) return;


                    //Aca se pide los datos específicos de la Excursion Seleccionada
                    if (seleccion.equals("Excursión Cultural")) {
                        String lugarHistorico = JOptionPane.showInputDialog("Ingrese el lugar histórico:");
                        if (lugarHistorico == null) return;

                        String ciudadActual = JOptionPane.showInputDialog("Ingrese la ciudad actual:");
                        if (ciudadActual == null) return;

                        //Aca se Crea el Objeto y se Guarda en el ArrayList
                        ExcursionCultural nuevaExcursion = new ExcursionCultural(nombre, duracionHoras, lugarTuristico, lugarHistorico, ciudadActual);
                        gestor.agregarServicio(nuevaExcursion);

                    } else if (seleccion.equals("Ruta Gastronómica")) {
                        String paradasStr = JOptionPane.showInputDialog("Ingrese el número de paradas del tour:");
                        if (paradasStr == null) return;
                        int numeroDeParadas = Integer.parseInt(paradasStr);

                        String comidaConsumida = JOptionPane.showInputDialog("Ingrese la comida que se consumirá:");
                        if (comidaConsumida == null) return;

                        //Aca se Crea el Objeto y se Guarda en el ArrayList
                        RutaGastronomica nuevaRuta = new RutaGastronomica(nombre, duracionHoras, lugarTuristico, numeroDeParadas, comidaConsumida);
                        gestor.agregarServicio(nuevaRuta);

                    } else if (seleccion.equals("Paseo Lacustre")) {
                        String tipoEmbarcacion = JOptionPane.showInputDialog("Ingrese el tipo de embarcación:");
                        if (tipoEmbarcacion == null) return;

                        String personasStr = JOptionPane.showInputDialog("Ingrese la cantidad de personas a bordo:");
                        if (personasStr == null) return;
                        int personasAbordo = Integer.parseInt(personasStr);

                        //Aca se Crea el Objeto y se Guarda en el ArrayList
                        PaseoLacustre nuevoPaseo = new PaseoLacustre(nombre, duracionHoras, lugarTuristico, tipoEmbarcacion, personasAbordo);
                        gestor.agregarServicio(nuevoPaseo);
                    }

                    //Confirma que se a Registrado con exito la informacion
                    JOptionPane.showMessageDialog(null, "El tour se ha registrado con éxito en el sistema!", "Registro Exitoso", JOptionPane.INFORMATION_MESSAGE);

                } catch (NumberFormatException ex) {
                    //Esto Captura un error si el usuario puso una letra donde no debia
                    JOptionPane.showMessageDialog(null, "Error: Por favor, ingrese un número válido para la duración o cantidades.", "Error de Datos", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }


}

