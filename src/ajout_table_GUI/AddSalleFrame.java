package ajout_table_GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import ajout_table_DAO.SalleDao;

public class AddSalleFrame extends JFrame {
    private JTextField txtNumero = new JTextField(15);
    private JTextField txtCapacite = new JTextField(15);
    private JComboBox<String> comboType = new JComboBox<>(new String[]{"Amphi", "TD", "TP"});
    private JTextField txtIdBatiment = new JTextField(15);
    private JButton btnAjouter = new JButton("Enregistrer la Salle");

    // On utilise ton SalleDao (assure-toi d'y avoir ajouté une méthode ajouter)
    private SalleDao salleDao = new SalleDao();

    public AddSalleFrame() {
        setTitle("UNIV-SCHEDULER - Ajouter une Salle");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 2, 10, 10));

        add(new JLabel("  Numéro de salle :")); add(txtNumero);
        add(new JLabel("  Capacité :")); add(txtCapacite);
        add(new JLabel("  Type de salle :")); add(comboType);
        add(new JLabel("  ID Bâtiment (ex: 1) :")); add(txtIdBatiment);
        add(new JLabel("")); add(btnAjouter);

        btnAjouter.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                enregistrerSalle();
            }
        });
    }

    private void enregistrerSalle() {
        try {
            String numero = txtNumero.getText();
            int capacite = Integer.parseInt(txtCapacite.getText());
            String type = comboType.getSelectedItem().toString();
            int idBat = Integer.parseInt(txtIdBatiment.getText());

            // On appelle la méthode ajouter du DAO
            salleDao.ajouter(numero, capacite, type , idBat);
            
            
            JOptionPane.showMessageDialog(this, "La salle " + numero + " a été ajoutée !");
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erreur : Vérifiez les données saisies.", "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
}

