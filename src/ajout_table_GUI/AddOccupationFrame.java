package ajout_table_GUI;

import javax.swing.*;
import java.util.List;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Time;
import ajout_table_DAO.OccupationDao;

public class AddOccupationFrame extends JFrame {
    // Champs de saisie
    private JTextField txtIdCours = new JTextField(15);
    private JTextField txtIdSalle = new JTextField(15);
    private JComboBox<String> comboJour = new JComboBox<>(new String[]{"LUNDI", "MARDI", "MERCREDI", "JEUDI", "VENDREDI", "SAMEDI"});
    private JTextField txtHeure = new JTextField("08:00:00");
    private JTextField txtDuree = new JTextField("120");
    private JComboBox<String> comboType = new JComboBox<>(new String[]{"cours", "Reservation ponctuelle"});
    private JButton btnEnregistrer = new JButton("Vérifier et Enregistrer");

    private OccupationDao occupationDao = new OccupationDao();

    public AddOccupationFrame() {
        setTitle("UNIV-SCHEDULER - Planifier un cours");
        setSize(450, 400);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(7, 2, 10, 10));

        // Ajout des composants au formulaire
        add(new JLabel("  ID du Cours (ex: 1) :")); add(txtIdCours);
        add(new JLabel("  ID de la Salle (ex: 1) :")); add(txtIdSalle);
        add(new JLabel("  Jour de la semaine :")); add(comboJour);
        add(new JLabel("  Heure début (HH:MM:SS) :")); add(txtHeure);
        add(new JLabel("  Durée (en minutes) :")); add(txtDuree);
        add(new JLabel("  Type d'occupation :")); add(comboType);
        add(new JLabel("")); add(btnEnregistrer);

        // Action du bouton
        btnEnregistrer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                validerEtAjouter();
            }
        });
    }

    private void validerEtAjouter() {
        try {
            int idCours = Integer.parseInt(txtIdCours.getText());
            int idSalle = Integer.parseInt(txtIdSalle.getText());
            String jour = comboJour.getSelectedItem().toString();
            Time heure = Time.valueOf(txtHeure.getText());
            int duree = Integer.parseInt(txtDuree.getText());
            String type = comboType.getSelectedItem().toString();
            

            // --- APPEL DE TA LOGIQUE DE CONFLIT ---
            if (occupationDao.estLibre(idSalle, jour, heure, duree)) {  
                occupationDao.ajouter(idCours, idSalle, jour, heure, duree, type);
                JOptionPane.showMessageDialog(this, "Succès : Créneau réservé !");
                dispose(); // Fermer le formulaire après succès
            } else {
                // Le message d'alerte pour ton projet
                JOptionPane.showMessageDialog(this, "CONFLIT DÉTECTÉ : Cette salle est déjà occupée ou le créneau chevauche un autre cours.", "Erreur de planification", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erreur : Vérifiez le format de l'heure (HH:MM:SS) ou des IDs.");
        }
    }
}

