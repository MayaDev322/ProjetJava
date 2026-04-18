package ajout_table_GUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import ajout_table_DAO.OccupationDao;

public class ViewScheduleFrame extends JFrame {
    private JTable table;
    private DefaultTableModel model;
    private OccupationDao occupationDao = new OccupationDao();

    public ViewScheduleFrame() {
        setTitle("UNIV-SCHEDULER - Emploi du Temps Global"); 
        setSize(800, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Définition des colonnes
        
        String[] colonnes = {"Cours", "Salle", "Jour", "Heure", "Durée"};
        model = new DefaultTableModel(colonnes, 0);
        table = new JTable(model);
        
        // On rend le tableau joli et lisible
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));

        // Chargement des données depuis la BDD
        chargerDonnees();

        // Ajout au scroll (pour pouvoir défiler si la liste est longue)
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Bouton pour fermer
        JButton btnFermer = new JButton("Fermer");
        btnFermer.addActionListener(e -> dispose());
        add(btnFermer, BorderLayout.SOUTH);
    }

    private void chargerDonnees() {
        List<Object[]> donnees = occupationDao.recupererTout();
        System.out.println("Nombre de lignes recuperes:" +donnees.size());
        model.setRowCount(0);
        for (Object[] ligne : donnees) {
            model.addRow(ligne);
        }
    }
}
