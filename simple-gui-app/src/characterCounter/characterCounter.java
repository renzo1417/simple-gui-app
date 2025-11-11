package characterCounter;

import javax.swing.*;

public class characterCounter {
    private JPanel mainPanel;
    private JTextArea messageTextArea;
    private JTextField characterTextField;
    private JScrollBar scrollBar;
    private JButton countButton;
    private JLabel countLabel;
    private  JLabel countNew;

        public characterCounter() {
            countButton.addActionListener(e -> {
                String text = messageTextArea.getText();
                String charInput = characterTextField.getText();

                if (charInput.length() != 1) {
                    JOptionPane.showMessageDialog(null, "Please enter exactly one character.");
                    return;
                }

                char target = Character.toLowerCase(charInput.charAt(0));
                long count = text.chars().map(Character::toLowerCase).filter(c -> c == target).count();

                countLabel.setText(String.valueOf(count));
            });
        }

        public static void main(String[] args) {
            JFrame frame = new JFrame("Character Counter");
            frame.setContentPane(new characterCounter().mainPanel);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.pack();
            frame.setVisible(true);
        }
}
