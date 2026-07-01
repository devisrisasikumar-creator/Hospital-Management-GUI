import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;

public class HospitalGUI extends JFrame implements ActionListener {

    private JTextField txtId, txtName, txtAge, txtGender, txtDisease;
    private JTextArea displayArea;

    private JButton btnAdd, btnView, btnSearch, btnDelete, btnClear, btnExit;

    private PatientManager manager;

    public HospitalGUI() {

        manager = new PatientManager();

        setTitle("Hospital Management System");
        setSize(750, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(15,15));
        mainPanel.setBorder(new EmptyBorder(15,15,15,15));

        JLabel title = new JLabel("HOSPITAL MANAGEMENT SYSTEM", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        mainPanel.add(title, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8,8,8,8);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtId = new JTextField(18);
        txtName = new JTextField(18);
        txtAge = new JTextField(18);
        txtGender = new JTextField(18);
        txtDisease = new JTextField(18);

        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Patient ID"), gbc);

        gbc.gridx = 1;
        formPanel.add(txtId, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Name"), gbc);

        gbc.gridx = 1;
        formPanel.add(txtName, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Age"), gbc);

        gbc.gridx = 1;
        formPanel.add(txtAge, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(new JLabel("Gender"), gbc);

        gbc.gridx = 1;
        formPanel.add(txtGender, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        formPanel.add(new JLabel("Disease"), gbc);

        gbc.gridx = 1;
        formPanel.add(txtDisease, gbc);

        JPanel buttonPanel = new JPanel(new GridLayout(2,3,10,10));

        btnAdd = new JButton("Add");
        btnView = new JButton("View");
        btnSearch = new JButton("Search");
        btnDelete = new JButton("Delete");
        btnClear = new JButton("Clear");
        btnExit = new JButton("Exit");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnView);
        buttonPanel.add(btnSearch);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);
        buttonPanel.add(btnExit);

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 14));

        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setPreferredSize(new Dimension(700,250));

        mainPanel.add(scrollPane, BorderLayout.SOUTH);

        add(mainPanel);

        btnAdd.addActionListener(this);
        btnView.addActionListener(this);
        btnSearch.addActionListener(this);
        btnDelete.addActionListener(this);
        btnClear.addActionListener(this);
        btnExit.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource()==btnAdd){

            if(txtId.getText().isEmpty() ||
               txtName.getText().isEmpty() ||
               txtAge.getText().isEmpty() ||
               txtGender.getText().isEmpty() ||
               txtDisease.getText().isEmpty()){

                JOptionPane.showMessageDialog(this,"Please fill all fields!");
                return;
            }

            Patient patient=new Patient(
                    txtId.getText(),
                    txtName.getText(),
                    Integer.parseInt(txtAge.getText()),
                    txtGender.getText(),
                    txtDisease.getText());

            manager.addPatient(patient);

            JOptionPane.showMessageDialog(this,"Patient Added Successfully!");

            txtId.setText("");
            txtName.setText("");
            txtAge.setText("");
            txtGender.setText("");
            txtDisease.setText("");

        }

        else if(e.getSource()==btnView){

            displayArea.setText("");

            if(manager.getAllPatients().isEmpty()){
                displayArea.setText("No Patient Records Found.");
            }else{
                for(Patient p:manager.getAllPatients()){
                    displayArea.append(p.toString());
                    displayArea.append("\n---------------------------------------------\n");
                }
            }

        }

        else if(e.getSource()==btnSearch){

            Patient p=manager.searchPatient(txtId.getText());

            if(p!=null){
                displayArea.setText(p.toString());
            }else{
                JOptionPane.showMessageDialog(this,"Patient Not Found!");
            }

        }

        else if(e.getSource()==btnDelete){

            if(manager.deletePatient(txtId.getText())){
                JOptionPane.showMessageDialog(this,"Patient Deleted Successfully!");
            }else{
                JOptionPane.showMessageDialog(this,"Patient Not Found!");
            }

        }

        else if(e.getSource()==btnClear){

            txtId.setText("");
            txtName.setText("");
            txtAge.setText("");
            txtGender.setText("");
            txtDisease.setText("");
            displayArea.setText("");

        }

        else if(e.getSource()==btnExit){

            System.exit(0);

        }
    }
}