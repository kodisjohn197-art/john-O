import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RadioButtonDemo extends JFrame implements ActionListener {

    private JRadioButton birdButton, catButton, dogButton, rabbitButton, pigButton;
    private JLabel imageLabel;

    public RadioButtonDemo() {

        setTitle("Pet Selector");
        setSize(700, 500);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ========================
        // Radio Button Panel
        // ========================
        JPanel radioPanel = new JPanel();
        radioPanel.setLayout(new GridLayout(5, 1, 5, 5));

        birdButton = new JRadioButton("Bird");
        catButton = new JRadioButton("Cat");
        dogButton = new JRadioButton("Dog");
        rabbitButton = new JRadioButton("Rabbit");
        pigButton = new JRadioButton("Pig");

        ButtonGroup group = new ButtonGroup();
        group.add(birdButton);
        group.add(catButton);
        group.add(dogButton);
        group.add(rabbitButton);
        group.add(pigButton);

        radioPanel.add(birdButton);
        radioPanel.add(catButton);
        radioPanel.add(dogButton);
        radioPanel.add(rabbitButton);
        radioPanel.add(pigButton);

        add(radioPanel, BorderLayout.WEST);

        // ========================
        // Image Display Area
        // ========================
        imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(JLabel.CENTER);
        add(imageLabel, BorderLayout.CENTER);

        // Add Listeners
        birdButton.addActionListener(this);
        catButton.addActionListener(this);
        dogButton.addActionListener(this);
        rabbitButton.addActionListener(this);
        pigButton.addActionListener(this);

        setVisible(true);
    }

    // Method to load and scale image safely
    private void loadImage(String imageName) {

        try {
            ImageIcon icon = new ImageIcon(getClass().getResource("/images/" + imageName));

            // Scale image
            Image img = icon.getImage().getScaledInstance(350, 350, Image.SCALE_SMOOTH);
            imageLabel.setIcon(new ImageIcon(img));

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Image not found: " + imageName,
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String selectedPet = "";

        if (e.getSource() == birdButton) {
            selectedPet = "Bird";
            loadImage("bird.jpg");
        }
        else if (e.getSource() == catButton) {
            selectedPet = "Cat";
            loadImage("cat.jpg");
        }
        else if (e.getSource() == dogButton) {
            selectedPet = "Dog";
            loadImage("dog.jpg");
        }
        else if (e.getSource() == rabbitButton) {
            selectedPet = "Rabbit";
            loadImage("rabbit.jpg");
        }
        else if (e.getSource() == pigButton) {
            selectedPet = "Pig";
            loadImage("pig.png");
        }

        JOptionPane.showMessageDialog(this,
                "You selected: " + selectedPet,
                "Selection",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RadioButtonDemo());
    }
}