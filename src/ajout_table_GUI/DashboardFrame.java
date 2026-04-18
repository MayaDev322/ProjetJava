
package ajout_table_GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DashboardFrame extends JFrame {

    public DashboardFrame() {
        // --- 1. CONFIGURATION DE LA FENÊTRE ---
        setTitle("UNIV-SCHEDULER - Tableau de Bord");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // --- 2. ENTÊTE (TITRE) ---
        JLabel lblTitre = new JLabel("Gestion des Emplois du Temps", SwingConstants.CENTER);
        lblTitre.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitre.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(lblTitre, BorderLayout.NORTH);

        // --- 3. PANNEAU CENTRAL (BOUTONS) ---
        JPanel panelBoutons = new JPanel(new GridLayout(2, 2, 20, 20));
        panelBoutons.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        JButton btnAddCourse = new JButton("Planifier un Cours");
        JButton btnAddSalle = new JButton("Ajouter une Salle");
        JButton btnViewSchedule = new JButton("Voir Emploi du Temps");
        JButton btnQuitter = new JButton("Quitter");

        // Style des boutons
        btnAddCourse.setFocusPainted(false);
        btnAddSalle.setFocusPainted(false);
        btnViewSchedule.setFocusPainted(false);
        btnQuitter.setFocusPainted(false);

        panelBoutons.add(btnAddCourse);
        panelBoutons.add(btnAddSalle);
        panelBoutons.add(btnViewSchedule);
        panelBoutons.add(btnQuitter);

        add(panelBoutons, BorderLayout.CENTER);

        // --- 4. ACTIONS DES BOUTONS ---

        // Ouvrir le formulaire d'occupation (Cours)
        btnAddCourse.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new AddOccupationFrame().setVisible(true);
            }
        });

        // Ouvrir le formulaire d'ajout de Salle
        btnAddSalle.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new AddSalleFrame().setVisible(true);
            }
        });

        // Ouvrir le tableau de l'emploi du temps
        btnViewSchedule.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new ViewScheduleFrame().setVisible(true);
            }
        });

        // Quitter l'application
        btnQuitter.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
    }
}
