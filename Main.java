import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Vehicle Parking System");
        frame.setSize(400,300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JButton entryBtn = new JButton("Vehicle Entry");
        JButton exitBtn = new JButton("Vehicle Exit");

        entryBtn.setBounds(120,80,150,30);
        exitBtn.setBounds(120,140,150,30);

        frame.setLayout(null);
        frame.add(entryBtn);
        frame.add(exitBtn);

        entryBtn.addActionListener(e -> new VehicleEntry());
        exitBtn.addActionListener(e -> new VehicleExit());

        frame.setVisible(true);
    }
}
