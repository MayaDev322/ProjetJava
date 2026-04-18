package ajout_table_GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
// Import de ton DAO (vérifie bien le nom de ton package DAO ici)
import ajout_table_DAO.UtilisateurDao;

public class LoginFrame extends JFrame {
    private JTextField txtEmail = new JTextField(20);
    private JPasswordField txtMdp = new JPasswordField(20);
    private JButton btnLogin = new JButton("Se connecter");
    
    // On utilise ton DAO pour la vérification
    private UtilisateurDao userDao = new UtilisateurDao();

    public LoginFrame() {
        setTitle("UNIV-SCHEDULER - Connexion");
        setSize(400, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); 
        
        // Mise en page simple
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Email :"));
        panel.add(txtEmail);
        panel.add(new JLabel("Mot de passe :"));
        panel.add(txtMdp);
        panel.add(new JLabel("")); 
        panel.add(btnLogin);

        add(panel);

        // Action du bouton
        btnLogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String email = txtEmail.getText();
                String mdp = new String(txtMdp.getPassword());

                if (userDao.login(email, mdp)) { 
                    JOptionPane.showMessageDialog(null, "Bienvenue dans UNIV-SCHEDULER !");
                    // ÉTAPE SUIVANTE : Ouvrir le Dashboard
                    new DashboardFrame().setVisible(true);
                    dispose(); // Ferme la fenêtre de login
                } else {
                    JOptionPane.showMessageDialog(null, "Email ou mot de passe incorrect", "Erreur", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
}

