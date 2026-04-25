import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
import java.time.*;

public class VehicleExit {
    public VehicleExit() {
        JFrame frame = new JFrame("Vehicle Exit");
        frame.setSize(400,300);
        frame.setLayout(null);

        JLabel numberLabel = new JLabel("Vehicle Number:");
        numberLabel.setBounds(30,50,120,25);
        JTextField numberField = new JTextField();
        numberField.setBounds(150,50,150,25);

        JButton calcBtn = new JButton("Calculate Fee");
        calcBtn.setBounds(120,120,150,30);

        frame.add(numberLabel);
        frame.add(numberField);
        frame.add(calcBtn);

        calcBtn.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                try{
                    Connection con = DatabaseConnection.getConnection();
                    PreparedStatement ps = con.prepareStatement(
                    "SELECT entry_time FROM vehicles WHERE vehicle_number=? ORDER BY id DESC LIMIT 1");
                    ps.setString(1, numberField.getText());
                    ResultSet rs = ps.executeQuery();

                    if(rs.next()){
                        LocalDateTime entry = LocalDateTime.parse(rs.getString("entry_time"));
                        LocalDateTime exit = LocalDateTime.now();
                        long hours = java.time.Duration.between(entry, exit).toHours();
                        if(hours==0) hours=1;
                        int fee = (int)hours * 20;

                        JOptionPane.showMessageDialog(frame,"Parking Fee: Rs."+fee);
                    }else{
                        JOptionPane.showMessageDialog(frame,"Vehicle not found");
                    }
                }catch(Exception ex){
                    ex.printStackTrace();
                }
            }
        });

        frame.setVisible(true);
    }
}
