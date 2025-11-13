import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Kalkulator11 {
    private JFormattedTextField formattedTextField1;
    private JPanel panel1;

    private JButton a0Button;
    private JButton a1Button;
    private JButton a2Button;
    private JButton a3Button;
    private JButton a4Button;
    private JButton a5Button;
    private JButton a6Button;
    private JButton a7Button;
    private JButton a8Button;
    private JButton a9Button;

    private JButton decimalButton;
    private JButton button1;
    private JButton button2;
    private JButton button3;
    private JButton button4;
    private JButton modButton;
    private JButton button5;
    private JButton ACButton;
    private JButton plusMinusButton;
    private JButton a9Button2;

    private double broj1 = 0;
    private double broj2 = 0;
    private double rezultat = 0;
    private String operator = "";
    private boolean novaOperacija = true;

    private void obrisiSve() {
        broj1 = 0;
        broj2 = 0;
        rezultat = 0;
        operator = "";
        formattedTextField1.setText("");
        novaOperacija = true;
    }

    private void setOperator(String op){
        if(!operator.isEmpty() && !novaOperacija){
            izvrsiOperaciju();
        }
        broj1 = Double.parseDouble(formattedTextField1.getText());
        operator = op;
        novaOperacija = true;
    }

    private void dodajZarez() {
        String tekst = formattedTextField1.getText();
        if (!tekst.contains(".")) {
            formattedTextField1.setText(tekst + ".");
            novaOperacija = false;
        }
    }

    private void izvrsiOperaciju() {
        if (operator.isEmpty()) return;
        broj2 = Double.parseDouble(formattedTextField1.getText());
        switch (operator) {
            case "+": rezultat = broj1 + broj2; break;
            case "-": rezultat = broj1 - broj2; break;
            case "*": rezultat = broj1 * broj2; break;
            case "/":
                if (broj2 != 0) rezultat = broj1 / broj2;
                else {
                    formattedTextField1.setText("Greška");
                    operator = "";
                    return;
                }
                break;
            case "%": rezultat = broj1 % broj2; break;
        }
        formattedTextField1.setText(String.valueOf(rezultat));
        operator = "";
        novaOperacija = true;
    }

    private void promijeniZnak() {
        double vrijednost = Double.parseDouble(formattedTextField1.getText());
        vrijednost = -vrijednost;
        formattedTextField1.setText(String.valueOf(vrijednost));
    }

    public Kalkulator11() {
        ActionListener numberListener = new NumberListener();
        a0Button.addActionListener(numberListener);
        a1Button.addActionListener(numberListener);
        a2Button.addActionListener(numberListener);
        a3Button.addActionListener(numberListener);
        a4Button.addActionListener(numberListener);
        a5Button.addActionListener(numberListener);
        a6Button.addActionListener(numberListener);
        a7Button.addActionListener(numberListener);
        a8Button.addActionListener(numberListener);
        a9Button.addActionListener(numberListener);

        decimalButton.addActionListener(e -> dodajZarez());

        button1.addActionListener(e -> setOperator("+"));
        button2.addActionListener(e -> setOperator("-"));
        button3.addActionListener(e -> setOperator("*"));
        button4.addActionListener(e -> setOperator("/"));
        modButton.addActionListener(e -> setOperator("%"));

        button5.addActionListener(e -> izvrsiOperaciju());
        ACButton.addActionListener(e -> obrisiSve());
        if (plusMinusButton != null) {
            plusMinusButton.addActionListener(e -> promijeniZnak());
        }
    }

    private class NumberListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String value = ((JButton) e.getSource()).getText();
            if (novaOperacija) {
                formattedTextField1.setText(value);
                novaOperacija = false;
            } else {
                formattedTextField1.setText(formattedTextField1.getText() + value);
            }
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Kalkulator11");
        frame.setContentPane(new Kalkulator11().panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.pack();
        frame.setVisible(true);
    }
}
