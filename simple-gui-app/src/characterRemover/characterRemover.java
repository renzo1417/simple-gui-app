package characterRemover;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class characterRemover extends JFrame{
    private JPanel removePanel;
    private JCheckBox vowelsCheckBox;
    private JCheckBox consonantCheckBox;
    private JCheckBox numbersCheckBox;
    private JButton removeButton;
    private JButton restoreButton;
    private JLabel textLabel;

    private String originalText;
    public characterRemover(){
      textLabel.setText("ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789");
       originalText = textLabel.getText();

        removeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String text = textLabel.getText();

                if (!vowelsCheckBox.isSelected() && !consonantCheckBox.isSelected() && !numbersCheckBox.isSelected()) {
                    JOptionPane.showMessageDialog(null, "Please select at least one option to remove.");
                    return;
                }

                if (vowelsCheckBox.isSelected()) {
                    text = text.replaceAll("(?i)[aeiou]", ""); // removes vowels, case-insensitive
                }

                if (consonantCheckBox.isSelected()) {
                    text = text.replaceAll("(?i)[b-df-hj-np-tv-z]", ""); // removes consonants
                }

                if (numbersCheckBox.isSelected()) {
                    text = text.replaceAll("[0-9]", ""); // removes digits
                }

                textLabel.setText(text);
            }
        });

        restoreButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                textLabel.setText(originalText);
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Character Remover");
        frame.setContentPane(new characterRemover().removePanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
