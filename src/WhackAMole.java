import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.net.URL;
import java.util.Random;

public class WhackAMole {
    int boardWidth = 600, boardHeight = 650;

    JFrame frame = new JFrame("Mario: Whack A Mole");
    JLabel textLabel = new JLabel();
    JPanel textPanel = new JPanel();
    JPanel boardPanel = new JPanel();

    JButton [] board = new JButton[9];
    ImageIcon moleIcon, piranhaIcon;

    JButton currMoleTile, currPiranhaTile;

    Random random = new Random();
    Timer setMoleTimer, setPiranhaTimer;
    int score = 0;
    WhackAMole(){
//        frame.setVisible(true);
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        textLabel.setFont(new Font("Arial",Font.PLAIN, 50));
        textLabel.setHorizontalAlignment(JLabel.CENTER);
        textLabel.setText("Score: 0");
        textLabel.setOpaque(true);

        textPanel.setLayout(new BorderLayout());
        textPanel.add(textLabel);
        frame.add(textPanel, BorderLayout.NORTH);

        boardPanel.setLayout(new GridLayout(3,3));
        frame.add(boardPanel);

        piranhaIcon = loadScaledIcon("piranha.png");
        moleIcon = loadScaledIcon("monty.png");

        for (int i = 0; i < 9; i++){
            JButton tile = new JButton();
            board[i] = tile;
            boardPanel.add(tile);
            tile.setFocusable(false);
//            tile.setIcon(piranhaIcon);
            tile.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    JButton tile = (JButton) e.getSource();

                    if (tile == currMoleTile){
                        score += 10;
                        textLabel.setText("Score: " + Integer.toString(score));
                    }
                    else if (tile == currPiranhaTile){
                        textLabel.setText("Game Over! " + Integer.toString(score));
                        setMoleTimer.stop();
                        setPiranhaTimer.stop();
                        for (int i = 0; i < 9; i++){
                            board[i].setEnabled(false);
                        }
                    }
                }
            });
        }

        setMoleTimer = new Timer(1000, new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                if (currMoleTile != null){
                    currMoleTile.setIcon(null);
                    currMoleTile = null;
                }

                int num = random.nextInt(9);
                JButton tile = board[num];

                if (currPiranhaTile == tile) return;

                currMoleTile = tile;
                currMoleTile.setIcon(moleIcon);

            }
        });

        setPiranhaTimer = new Timer(1000, new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                if (currPiranhaTile != null){
                    currPiranhaTile.setIcon(null);
                    currPiranhaTile = null;
                }

                int num = random.nextInt(9);
                JButton tile = board[num];

                if (currMoleTile == tile) return;


                currPiranhaTile = tile;
                currPiranhaTile.setIcon(piranhaIcon);

            }
        });

        setMoleTimer.start();
        setPiranhaTimer.start();
        frame.setVisible(true);
    }

    private ImageIcon loadScaledIcon(String fileName) {
        URL resource = getClass().getResource("/" + fileName);
        Image image;

        if (resource != null) {
            image = new ImageIcon(resource).getImage();
        } else {
            File localFile = new File(fileName);
            if (!localFile.exists()) {
                throw new IllegalStateException("Missing image file: " + fileName);
            }
            image = new ImageIcon(localFile.getAbsolutePath()).getImage();
        }

        return new ImageIcon(image.getScaledInstance(150, 150, Image.SCALE_SMOOTH));
    }
}
