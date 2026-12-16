import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.util.HashSet;
import java.util.Set;

/**
 * This program displays a GUI game where users guess which Pokémon is shown.
 * This project was first created in 2022 with minimal knowledge of coding then worked
 * on again in 2024 once I got a better understanding of what I was making
 */

public class ISP {

    public static int page = 1; // page number (ten pages total)
    public static int points = 0; // correct guesses
    public static int points2 = 0; // total attempts
    public static int correctButton; // random index of correct button (0–3)

    public static String guess;
    public static String pokeName;
    public static int random = (int) (Math.random() * 11);

    public static void main(String[] args) {
        String names[] = {
            "res/onix.jpg", "res/ditto.png", "res/exeggutor.jpg", "res/greninja.jpg",
            "res/ninetails.png", "res/onix.jpg", "res/pikachu.jpg", "res/charmander.jpg",
            "res/sandile.png", "res/steelix.jpg", "res/umbreon.jpg"
        };

        Color lightP = new Color(216, 191, 216);
        Color lightB = new Color(173, 216, 230);
        Color darkB = new Color(10,52,99);
        Color darkP = new Color(152,144,132);

        JFrame frame = new JFrame("WHO'S THAT POKÉMON???");
        JPanel panel = new JPanel();
        JButton choice1 = new JButton("Pokemon name");
        JButton choice2 = new JButton("Pokemon name");
        JButton choice3 = new JButton("Pokemon name");
        JButton choice4 = new JButton("Pokemon name");
        JButton next = new JButton("NEXT");
        JLabel score = new JLabel();
        JLabel pageNum = new JLabel();
        JLabel holder = new JLabel();

        // setup layout
        panel.setLayout(null);
        panel.setBackground(darkP);

        JButton[] choices = {choice1, choice2, choice3, choice4};

        // set sizes
        choice1.setSize(300, 100);
        choice2.setSize(300, 100);
        choice3.setSize(300, 100);
        choice4.setSize(300, 100);
        next.setSize(200, 80);
        score.setSize(300, 300);
        pageNum.setSize(300, 300);
        holder.setSize(300, 300);

        // set locations
        choice1.setLocation(138, 550);
        choice2.setLocation(550, 550);
        choice3.setLocation(138, 420);
        choice4.setLocation(550, 420);
        next.setLocation(710, 150);
        score.setLocation(780, 100);
        pageNum.setLocation(100, 113);
        holder.setLocation(330, 100);

        // set colors
        for (JButton b : choices) b.setBackground(lightB);
        next.setBackground(lightB);

        next.setEnabled(false);

        frame.setSize(1000, 800);
        frame.setLocationRelativeTo(null);

        System.out.println("\t\t\t████ ███ █▄┼▄█ ███ ┼┼ ███ █┼█ █┼┼ ███ ███\r\n\t\t\t"
                + "█┼▄▄ █▄█ █┼█┼█ █▄┼ ┼┼ █▄┼ █┼█ █┼┼ █▄┼ █▄▄\r\n\t\t\t"
                + "█▄▄█ █┼█ █┼┼┼█ █▄▄ ┼┼ █┼█ ███ █▄█ █▄▄ ▄▄█");

        System.out.println("\nINSTRUCTIONS:");
        System.out.println("1. Click your answer among the 4 buttons.");
        System.out.println("2. Game shows whether you're right or wrong.");
        System.out.println("3. Then click NEXT for a new Pokémon.");
        System.out.println("4. Game ends after 5 Pokémon.");
        System.out.println("5. Correct answers increase your score.");

        score.setText("SCORE: " + points + "/5");

        // initial Pokémon
        pokeName = names[random];
        guess = pokeName.substring(4, pokeName.length() - 4);

        // display first image
        ImageIcon word = poke(pokeName);
        holder.setIcon(word);

        // function to randomize and set unique button texts
        ActionListener setButtons = new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                correctButton = (int) (Math.random() * 4);
                Set<String> usedNames = new HashSet<>();
                usedNames.add(guess); // ensure correct answer not reused

                for (int i = 0; i < 4; i++) {
                    if (i == correctButton) {
                        choices[i].setText(guess);
                    } else {
                        int wrongIndex;
                        String wrongName;
                        do {
                            wrongIndex = (int) (Math.random() * names.length);
                            wrongName = names[wrongIndex].substring(4, names[wrongIndex].length() - 4);
                        } while (usedNames.contains(wrongName));
                        usedNames.add(wrongName);
                        choices[i].setText(wrongName);
                    }
                    choices[i].setEnabled(true);
                }
            }
        };

        // initialize buttons for the first round
        setButtons.actionPerformed(null);

        // shared choice listener (merged with ANSWER functionality)
        for (int i = 0; i < 4; i++) {
            final int index = i;
            choices[i].addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    for (JButton b : choices) b.setEnabled(false);

                    // check correctness
                    if (index == correctButton) {
                        points++;
                        System.out.println("Correct!");
                    } else {
                        System.out.println("Wrong!");
                    }

                    points2++;
                    score.setText("SCORE: " + points + "/5");
                    choices[correctButton].setText(guess + " (CORRECT ANSWER)");

                    // show answer image
                    String answerPath = "res/" + guess + "Ans.png";
                    holder.setIcon(poke(answerPath));

                    // enable next
                    next.setEnabled(true);

                    if (points2 == 5) { // end of game
                        next.setEnabled(false);
                    }
                }
            });
        }

        // NEXT button
        next.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (points2 >= 5) return;

                random = (int) (Math.random() * names.length);
                pokeName = names[random];
                guess = pokeName.substring(4, pokeName.length() - 4);
                holder.setIcon(poke(pokeName));

                score.setText("SCORE: " + points + "/5");

                setButtons.actionPerformed(null);

                next.setEnabled(false);
            }
        });

        // add components
        panel.add(holder);
        panel.add(pageNum);
        panel.add(score);
        panel.add(next);
        for (JButton b : choices) panel.add(b);

        frame.add(panel);
        frame.setVisible(true);
    }

    // helper to load and resize image
    public static ImageIcon poke(String fileN) {
        ImageIcon ig = new ImageIcon(fileN);
        Image pic1 = ig.getImage();
        Image newim = pic1.getScaledInstance(300, 300, java.awt.Image.SCALE_SMOOTH);
        return new ImageIcon(newim);
    }
}
