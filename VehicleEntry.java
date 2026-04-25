import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
import java.time.LocalDateTime;

public class VehicleEntry {
    public VehicleEntry() {
        JFrame frame = new JFrame("Vehicle Entry");
        frame.setSize(400,300);
        frame.setLayout(null);

        JLabel numberLabel = new JLabel("Vehicle Number:");
        numberLabel.setBounds(30,50,120,25);
        JTextField numberField = new JTextField();
        numberField.setBounds(150,50,150,25);

        JButton saveBtn = new JButton("Save Entry");
        saveBtn.setBounds(120,120,150,30);

        frame.add(numberLabel);
        frame.add(numberField);
        frame.add(saveBtn);

        saveBtn.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                try{
                    Connection con = DatabaseConnection.getConnection();
                    PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO vehicles(vehicle_number,entry_time) VALUES(?,?)");
                    ps.setString(1, numberField.getText());
                    ps.setString(2, LocalDateTime.now().toString());
                    ps.executeUpdate();
                    JOptionPane.showMessageDialog(frame,"Vehicle Entry Saved");
                }catch(Exception ex){
                    ex.printStackTrace();
                }
            }
        });

        frame.setVisible(true);
    }
}
