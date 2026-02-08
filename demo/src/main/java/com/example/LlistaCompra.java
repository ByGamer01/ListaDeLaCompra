package com.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Exercici 6: Llista de la Compra
 * 
 * Objectiu: Crear una aplicació amb un JTextField i un JButton per afegir
 * elements a una JList. Cada vegada que es prem el botó (o Enter),
 * el text del camp s'afegeix a la llista visual.
 * 
 * Components clau: JList, DefaultListModel, JTextField, JButton
 * Listener: ActionListener (tant pel botó com pel camp de text)
 */
public class LlistaCompra extends JFrame implements ActionListener {

    // --- Atributs de classe (components que necessitem accedir des de actionPerformed) ---

    private JTextField campText;                    // Camp on l'usuari escriu l'element
    private JButton botoAfegir;                     // Botó per afegir a la llista
    private DefaultListModel<String> modelLlista;   // Model de dades que emmagatzema els elements
    private JList<String> llista;                    // Component visual que mostra els elements

    /**
     * Constructor: configura la finestra i tots els seus components.
     */
    public LlistaCompra() {

        // --- Configuració bàsica de la finestra ---
        this.setTitle("Llista de la Compra - David");
        this.setSize(400, 400);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);   // Tancar l'app en tancar la finestra
        this.setLocationRelativeTo(null);                       // Centrar la finestra a la pantalla

        // BorderLayout amb 10px d'espai horitzontal i vertical entre zones
        this.setLayout(new BorderLayout(10, 10));

        // ============================================================
        // ZONA NORD: Panel superior amb el camp de text i el botó
        // ============================================================

        // Creem un JPanel amb BorderLayout per organitzar el camp i el botó
        JPanel panelSuperior = new JPanel(new BorderLayout(5, 0));
        // Marge interior (dalt, esquerra, baix, dreta) per separar del borde de la finestra
        panelSuperior.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));

        // Camp de text on l'usuari escriu el nom del producte
        campText = new JTextField();
        campText.setFont(new Font("Arial", Font.PLAIN, 16));
        // Connectem ActionListener al camp: així l'usuari pot afegir amb la tecla Enter
        campText.addActionListener(this);

        // Botó "Afegir" per afegir l'element a la llista
        botoAfegir = new JButton("Afegir");
        botoAfegir.setFont(new Font("Arial", Font.BOLD, 14));
        // Connectem el mateix ActionListener al botó
        botoAfegir.addActionListener(this);

        // El camp de text ocupa tot l'espai central, el botó va a la dreta
        panelSuperior.add(campText, BorderLayout.CENTER);
        panelSuperior.add(botoAfegir, BorderLayout.EAST);

        // ============================================================
        // ZONA CENTRAL: La llista de la compra
        // ============================================================

        // DefaultListModel: és el "magatzem de dades" darrere del JList.
        // Funciona com un ArrayList visual: quan afegim elements aquí,
        // el JList es refresca automàticament.
        modelLlista = new DefaultListModel<>();

        // JList: component visual que mostra els elements del model
        llista = new JList<>(modelLlista);
        llista.setFont(new Font("Arial", Font.PLAIN, 16));

        // JScrollPane: envolta la llista perquè aparegui barra de desplaçament
        // si hi ha més elements dels que caben a la pantalla
        JScrollPane scrollPane = new JScrollPane(llista);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));

        // ============================================================
        // Afegir els panels al JFrame (BorderLayout)
        // ============================================================
        this.add(panelSuperior, BorderLayout.NORTH);    // Camp + botó a dalt
        this.add(scrollPane, BorderLayout.CENTER);       // Llista al centre

        // Fer visible la finestra (sempre al final, després d'afegir tot)
        this.setVisible(true);
    }

    /**
     * actionPerformed: es crida quan l'usuari prem el botó "Afegir"
     * o quan prem Enter dins del camp de text.
     * 
     * Funcionament:
     * 1. Llegeix el text del camp (amb trim() per eliminar espais sobrants)
     * 2. Si no està buit, l'afegeix al model (i automàticament apareix al JList)
     * 3. Neteja el camp i hi torna el focus per facilitar la següent entrada
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        // .trim() elimina espais al principi i al final del text
        String text = campText.getText().trim();

        // Només afegir si l'usuari ha escrit alguna cosa
        if (!text.isEmpty()) {
            modelLlista.addElement(text);   // Afegir al model → el JList s'actualitza sol
            campText.setText("");           // Neteja el camp de text
            campText.requestFocus();        // Torna el cursor al camp per seguir escrivint
        }
    }

    /**
     * Punt d'entrada de l'aplicació.
     */
    public static void main(String[] args) {
        new LlistaCompra();
    }
}