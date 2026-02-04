import java.awt.*;
import java.util.Random;
import javax.swing.*;
import javax.sound.sampled.*;
import java.io.IOException;

public class WhacAMole {

    int boardWidth = 600;
    int boardHeight = 650;

    int score = 0;

    JFrame frame = new JFrame("Marion : Whac A Mole");
    JLabel textLabel = new JLabel();
    JPanel textPanel = new JPanel();
    JPanel boardPanel = new JPanel();

    JButton[] board = new JButton[9];
    ImageIcon moleIcon;
    ImageIcon plantIcon;

    JButton currentMoleButton = null;
    JButton currentPlantButton = null;

    Random random = new Random();
    Timer moleTimer;
    Timer plantTimer;

    Clip bgmClip; // Background music clip

    WhacAMole() {
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Score label
        textLabel.setFont(new Font("Arial", Font.PLAIN, 50));
        textLabel.setHorizontalAlignment(JLabel.CENTER);
        textLabel.setText("Score: 0");

        textPanel.setLayout(new BorderLayout());
        textPanel.add(textLabel);
        frame.add(textPanel, BorderLayout.NORTH);

        // Board
        boardPanel.setLayout(new GridLayout(3, 3));
        frame.add(boardPanel, BorderLayout.CENTER);

        // Load icons
        Image plantImg = new ImageIcon(getClass().getResource("/piranha.png"))
                .getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        plantIcon = new ImageIcon(plantImg);

        Image moleImg = new ImageIcon(getClass().getResource("/monty.png"))
                .getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        moleIcon = new ImageIcon(moleImg);

        // Buttons
        for (int i = 0; i < 9; i++) {
            JButton tile = new JButton();
            board[i] = tile;
            boardPanel.add(tile);

            tile.addActionListener(e -> {
                JButton clicked = (JButton) e.getSource();

                // Play mole sound on every click
                JumpSound jumpSound = new JumpSound();
                jumpSound.play();

                if (clicked == currentMoleButton) {
                    score += 10;
                    textLabel.setText("Score: " + score);
                    clicked.setIcon(null);
                    currentMoleButton = null;

                } else if (clicked == currentPlantButton) {
                    textLabel.setText("GAME OVER! Score: " + score);
                    moleTimer.stop();
                    plantTimer.stop();
                    if (bgmClip != null && bgmClip.isRunning()) bgmClip.stop(); // stop music
                    for (JButton b : board) {
                        b.setEnabled(false);
                    }

                    // Play game over sound
                    GameOverSound gameOverSound = new GameOverSound();
                    gameOverSound.play();
                }
            });
        }

        // Mole timer: appear every 1 second
        moleTimer = new Timer(900, e -> {
            if (currentMoleButton != null) {
                currentMoleButton.setIcon(null);
            }

            int num;
            do {
                num = random.nextInt(9);
            } while (board[num] == currentPlantButton);

            currentMoleButton = board[num];
            currentMoleButton.setIcon(moleIcon);
        });

        // Plant timer: appear every 1.5 seconds
        plantTimer = new Timer(1500, e -> {
            if (currentPlantButton != null) {
                currentPlantButton.setIcon(null);
            }

            int num;
            do {
                num = random.nextInt(9);
            } while (board[num] == currentMoleButton);

            currentPlantButton = board[num];
            currentPlantButton.setIcon(plantIcon);
        });

        moleTimer.start();
        plantTimer.start();

        // Play background music
        playBackgroundMusic();

        frame.setVisible(true);
    }

    // Fixed: Play looping background sound from resources
    void playBackgroundMusic() {
        try {
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(
                getClass().getResource("/bgmi.wav")
            );

            bgmClip = AudioSystem.getClip();
            bgmClip.open(audioStream);
            bgmClip.loop(Clip.LOOP_CONTINUOUSLY); // Loop forever
            bgmClip.start();
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
            System.out.println("Failed to play bgmi.wav. Check file path and format.");
        }
    }

    // GameOverSound inner class
    class GameOverSound {
        public void play() {
            try {
                AudioInputStream audioStream = AudioSystem.getAudioInputStream(
                        getClass().getResource("/brass.wav")
                );

                Clip clip = AudioSystem.getClip();
                clip.open(audioStream);
                clip.start();
            } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
                e.printStackTrace();
                System.out.println("Failed to play game-over.wav. Check file path and format.");
            }
        }
    }

    // JumpSound inner class
    class JumpSound {
        public void play() {
            try {
                AudioInputStream audioStream = AudioSystem.getAudioInputStream(
                        getClass().getResource("/jump.wav")
                );

                Clip clip = AudioSystem.getClip();
                clip.open(audioStream);
                clip.start();
            } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
                e.printStackTrace();
                System.out.println("Failed to play jump.wav. Check file path and format.");
            }
        }
    }

    public static void main(String[] args) {
        new WhacAMole();
    }
}

