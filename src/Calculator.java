import javax.swing.*;

public class Calculator extends JFrame {
    public Calculator() {
        setTitle("Calculator");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // center
        initUI();
        setVisible(true);
    }

    private void initUI() {
        JPanel panel;
        panel = new JPanel();
        panel.setLayout(null);
        add(panel);
        JLabel number1 = new JLabel("Number 1:");
        number1.setBounds(10,20,80,25);
        JLabel number2 = new JLabel("Number 2:");
        number2.setBounds(10,50,80,25);
        JTextField field1 = new JTextField(6);
        field1.setFont(field1.getFont().deriveFont(16f));
        field1.setHorizontalAlignment(JTextField.RIGHT);
        field1.setBounds(100,20,230,25);
        JTextField field2 = new JTextField(6);
        field2.setFont(field2.getFont().deriveFont(16f));
        field2.setHorizontalAlignment(JTextField.RIGHT);
        field2.setBounds(100,50,230,25);

        JLabel resultLabel = new JLabel("Result:");
        resultLabel.setBounds(10,80,80,25);
        panel.add(resultLabel);
        JTextField resultField = new JTextField(6);
        resultField.setFont(resultField.getFont().deriveFont(16f));
        resultField.setHorizontalAlignment(JTextField.RIGHT);
        resultField.setEditable(false);
        resultField.setBounds(100,80,230,25);
        panel.add(resultField);

        JButton addButton = new JButton("+");
        addButton.setBounds(10, 110, 50, 25);

        JButton subtractButton = new JButton("-");
        subtractButton.setBounds(100, 110, 50, 25);

        JButton multiplyButton= new JButton("*");
        multiplyButton.setBounds(190,110,50,25);

        JButton divideButton= new JButton("/");
        divideButton.setBounds(280,110,50,25);

        addButton.addActionListener(e -> {
            try{
            double num1 = Double.parseDouble(field1.getText());
            double num2 = Double.parseDouble(field2.getText());
            double result = num1 + num2;
            resultField.setText(String.valueOf(result));
            field1.setText(null);
            field2.setText(null);}
            catch ( NumberFormatException ex) {
                resultField.setText("Error: Invalid Input");
                field1.setText(null);
                field2.setText(null);
            }
        });

        subtractButton.addActionListener(e -> {
            try {

            double num1 = Double.parseDouble(field1.getText());
            double num2 = Double.parseDouble(field2.getText());
            double result = num1 - num2;
            resultField.setText(String.valueOf(result));
            field1.setText(null);
            field2.setText(null);}
            catch ( NumberFormatException ex) {

                resultField.setText("Error: Invalid Input");
                field1.setText(null);
                field2.setText(null);}
        });
        multiplyButton.addActionListener(e -> {
            try{
            double num1 = Double.parseDouble(field1.getText());
            double num2 = Double.parseDouble(field2.getText());
            double result = num1 * num2;
            resultField.setText(String.valueOf(result));
            field1.setText(null);
            field2.setText(null);}
            catch( NumberFormatException ex){
                resultField.setText("Error: Invalid Input");
                field1.setText(null);
                field2.setText(null);}

        });
        divideButton.addActionListener(e -> {
            try{
            double num1 = Double.parseDouble(field1.getText());
            double num2 = Double.parseDouble(field2.getText());
            if (num2 != 0) {
                double result = num1 / num2;
                resultField.setText(String.valueOf(result));
                field1.setText(null);
                field2.setText(null);
            } else {
                resultField.setText("Error: Div by 0");
                field1.setText(null);
                field2.setText(null);
            }}
            catch ( NumberFormatException ex){
                resultField.setText("Error: Invalid Input");
                field1.setText(null);
                field2.setText(null);}
        });


        panel.add(number1);
        panel.add(field1);
        panel.add(number2);
        panel.add(field2);
        panel.add(addButton);
        panel.add(subtractButton);
        panel.add(divideButton);
        panel.add(multiplyButton);


    }

}
