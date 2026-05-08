package OOPsproject;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class FreelanceApp extends JFrame {
    ArrayList<User> users;
    ArrayList<Gig> gigs;
    User currentUser;

    public FreelanceApp() {
        // Load data
        users = (ArrayList<User>) Datamanager.load("users.dat");
        if (users == null) users = new ArrayList<>();

        gigs = (ArrayList<Gig>) Datamanager.load("gigs.dat");
        if (gigs == null) gigs = new ArrayList<>();

        setTitle("FreelanceConnect - Exam Project");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        showLogin();
    }

    void showLogin() {
        JPanel p = new JPanel(new GridLayout(5, 2, 10, 10));
        JTextField txtUser = new JTextField();
        JPasswordField txtPass = new JPasswordField();
        JComboBox<String> cbRole = new JComboBox<>(new String[]{"Customer", "Freelancer"});
        JButton btnLogin = new JButton("Login / Register");

        p.add(new JLabel("Username:")); p.add(txtUser);
        p.add(new JLabel("Password:")); p.add(txtPass);
        p.add(new JLabel("Role:"));     p.add(cbRole);
        p.add(new JLabel(""));          p.add(btnLogin);

        btnLogin.addActionListener(e -> {
            String n = txtUser.getText();
            String p_word = new String(txtPass.getPassword());
            String r = (String) cbRole.getSelectedItem();

            for (User u : users) {
                if (u.name.equals(n) && u.password.equals(p_word)) {
                    currentUser = u;
                    showDashboard();
                    return;
                }
            }

            currentUser = new User(n, p_word, r);
            users.add(currentUser);
            Datamanager.save("users.dat", users);
            showDashboard();
        });

        setContentPane(p);
        revalidate();
        setVisible(true);
    }

    void showDashboard() {
        getContentPane().removeAll();
        setLayout(new BorderLayout());

        String[] cols = {"Project", "Budget", "Status"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);

        for (Gig g : gigs) {
            model.addRow(new Object[]{g.title, g.budget, g.status});
        }

        JTable table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel ctrl = new JPanel();

        if (currentUser.role.equals("Customer")) {
            JButton btnPost = new JButton("Post Gig");
            btnPost.addActionListener(e -> {
                String t = JOptionPane.showInputDialog("Title:");
                String b = JOptionPane.showInputDialog("Budget:");
                if (t != null) {
                    gigs.add(new Gig(t, b));
                    Datamanager.save("gigs.dat", gigs);
                    showDashboard();
                }
            });
            ctrl.add(btnPost);
        } else {
            JButton btnAccept = new JButton("Accept Selected");
            btnAccept.addActionListener(e -> {
                int row = table.getSelectedRow();
                if (row != -1) {
                    gigs.get(row).updateStatus("Accepted by " + currentUser.name);
                    Datamanager.save("gigs.dat", gigs);
                    showDashboard();
                }
            });
            ctrl.add(btnAccept);
        }

        JButton btnOut = new JButton("Logout");
        btnOut.addActionListener(e -> showLogin());
        ctrl.add(btnOut);

        add(ctrl, BorderLayout.SOUTH);
        revalidate();
        repaint();
    }

    public static void main(String[] args) {
        new FreelanceApp();
    }
}