import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FormularzWeryfikacji extends JFrame {

    public FormularzWeryfikacji() {
        super("Formularz Weryfikacji");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(350, 200);
        setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JLabel etykietaWiek = new JLabel("Podaj swój wiek:");
        JTextField poleWiek = new JTextField(10);
        JCheckBox checkboxRegulamin = new JCheckBox("Akceptuję regulamin");
        JButton przyciskZatwierdz = new JButton("Zatwierdź");

        add(etykietaWiek);
        add(poleWiek);
        add(checkboxRegulamin);
        add(przyciskZatwierdz);

        przyciskZatwierdz.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int wiek = Integer.parseInt(poleWiek.getText());
                    boolean zaakceptowano = checkboxRegulamin.isSelected();

                    if (wiek >= 18 && zaakceptowano) {
                        JOptionPane.showMessageDialog(
                                null,
                                "Rejestracja pomyślna!",
                                "Sukces",
                                JOptionPane.INFORMATION_MESSAGE
                        );
                    } else {
                        JOptionPane.showMessageDialog(
                                null,
                                "Wymagany wiek 18+ i akceptacja regulaminu!",
                                "Błąd",
                                JOptionPane.ERROR_MESSAGE
                        );
                    }

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(
                            null,
                            "Wprowadź poprawny wiek!",
                            "Błąd danych",
                            JOptionPane.WARNING_MESSAGE
                    );
                }
            }
        });
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(FormularzWeryfikacji::new);
    }
}
