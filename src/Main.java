import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Addition App");

        frame.setSize(500, 500);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        //Label 1 Left
        JLabel l1 = new JLabel("Enter Number 1:");
        l1.setBounds(50,100,150,30);
        frame.add(l1);

        //text field 1(Right of a Label)
        JTextField t1 = new JTextField();
        t1.setBounds(200,100,100,30);
        frame.add(t1);

        //label 2 (left)
        JLabel l2 = new JLabel("Enter Number 2:");
        l2.setBounds(50,150,150,30);
        frame.add(l2);

        // text field 2 (right of Label 2)
        JTextField t2 = new JTextField();
        t2.setBounds(200,150,100,30);
        frame.add(t2);

        //button
        JButton btn = new JButton("Add");
        btn.setBounds(180,200,100,30);
        frame.add(btn);


        //result label
        JLabel result = new JLabel("Result:");
        result.setBounds(180,250,200,30);
        frame.add(result);

        frame.setVisible(true);

        //actual logic addition
        btn.addActionListener(e -> {
            try {

                int a = Integer.parseInt(t1.getText());
                int b = Integer.parseInt(t2.getText());

                int sum = a + b;
                result.setText("Result: " + sum);

            }
            catch (Exception ex) {
                result.setText("Please enter valid numbers!");
            }

        });


    }
}