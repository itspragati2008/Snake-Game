import javax.swing.*; import java.awt.*; import java.awt.event.*;
import java.awt.image.BufferedImage; import java.io.*;
import java.nio.file.*; import java.util.Random;
import javax.sound.sampled.*;
public class SnakeGame extends JFrame { private CardLayout cardLayout;
private JPanel mainPanel; private GamePanel gamePanel;
private static final String WELCOME = "WELCOME"; private static final String GAME = "GAME";
public SnakeGame() {
setTitle("Snake Game - Java Edition"); setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); setResizable(false);
cardLayout = new CardLayout(); mainPanel = new JPanel(cardLayout);
mainPanel.add(createWelcomeScreen(), WELCOME);
gamePanel = new GamePanel(); mainPanel.add(gamePanel, GAME);
add(mainPanel); pack();
setLocationRelativeTo(null); setVisible(true);
}
// WELCOME SCREEN
private JPanel createWelcomeScreen() {
JPanel panel = new JPanel(); panel.setPreferredSize(new Dimension(600, 600)); panel.setBackground(Color.BLACK);
panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
JLabel title = new JLabel("SNAKE GAME"); title.setFont(new Font("Arial", Font.BOLD, 48)); title.setForeground(Color.GREEN); title.setAlignmentX(Component.CENTER_ALIGNMENT);
JLabel subtitle = new JLabel("Welcome to the Snake Arcade!"); subtitle.setForeground(Color.WHITE);
subtitle.setFont(new Font("Arial", Font.PLAIN, 20)); subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
JLabel instructions = new JLabel( "<html><center>" +
"Use Arrow Keys to Move<br><br>" + "Eat apples to grow longer.<br>" +
"Avoid hitting the walls and yourself.<br>" + "Try to beat your highest score!" + "</center></html>"
);
instructions.setForeground(Color.WHITE); instructions.setFont(new Font("Arial", Font.PLAIN, 17));
// Centre the text horizontally instructions.setHorizontalAlignment(SwingConstants.CENTER);
// Give the label the full width of the window instructions.setPreferredSize(new Dimension(600, 130));
instructions.setMaximumSize(new Dimension(600, 130));
instructions.setMinimumSize(new Dimension(600, 130)); instructions.setAlignmentX(Component.CENTER_ALIGNMENT);
JButton startButton = new JButton("START GAME"); startButton.setFont(new Font("Arial", Font.BOLD, 22)); startButton.setForeground(Color.BLACK); startButton.setBackground(Color.GREEN); startButton.setFocusPainted(false); startButton.setAlignmentX(Component.CENTER_ALIGNMENT);
startButton.addActionListener(e -> { gamePanel.startGame(); cardLayout.show(mainPanel, GAME); gamePanel.requestFocusInWindow();
});
panel.add(Box.createVerticalGlue()); panel.add(title); panel.add(Box.createVerticalStrut(20)); panel.add(subtitle); panel.add(Box.createVerticalStrut(50)); panel.add(instructions); panel.add(Box.createVerticalStrut(50)); panel.add(startButton); panel.add(Box.createVerticalGlue());
return panel;
}
// GAME PANEL
class GamePanel extends JPanel implements ActionListener {
private final int WIDTH = 600; private final int HEIGHT = 550; private final int UNIT = 25;
private final int TOTAL = (WIDTH / UNIT) * (HEIGHT / UNIT);
private int[] x = new int[TOTAL]; private int[] y = new int[TOTAL];
private int bodyParts; private int applesEaten; private int totalApples; private int highScore;
private int appleX, appleY;
private char direction; private boolean running;
private Timer timer;
private Random random = new Random();
private JLabel scoreLabel; private JLabel highScoreLabel; private JLabel totalLabel; private JButton restartButton;
private final Path statsFile = Paths.get(System.getProperty("user.home"),
"snake_stats.txt"); GamePanel() {
setPreferredSize(new Dimension(WIDTH, HEIGHT + 65)); setBackground(Color.BLACK);
setLayout(new BorderLayout()); loadStats();
JPanel topPanel = new JPanel(); topPanel.setBackground(Color.DARK_GRAY);
scoreLabel = new JLabel("Score: 0"); highScoreLabel = new JLabel("Best: " + highScore);
totalLabel = new JLabel("Total Apples: " + totalApples);
JLabel[] labels = {
scoreLabel, highScoreLabel, totalLabel
};
for (JLabel label : labels) { label.setForeground(Color.WHITE); label.setFont(new Font("Arial", Font.BOLD, 15)); topPanel.add(label); topPanel.add(Box.createHorizontalStrut(20));
}
add(topPanel, BorderLayout.NORTH); restartButton = new JButton("RESTART GAME");
restartButton.setFont(new Font("Arial", Font.BOLD, 15));
restartButton.addActionListener(e -> startGame());
JPanel bottomPanel = new JPanel(); bottomPanel.setBackground(Color.DARK_GRAY); bottomPanel.add(restartButton);
add(bottomPanel, BorderLayout.SOUTH);
setFocusable(true); setupControls();
timer = new Timer(120, this);
}
// LOAD SAVED SCORES
private void loadStats() { try {
if (Files.exists(statsFile)) {
String[] data = Files.readString(statsFile).trim()
.split(",");
if (data.length == 2) {
highScore = Integer.parseInt(data[0]); totalApples = Integer.parseInt(data[1]);
}
}
} catch (Exception e) { highScore = 0;
totalApples = 0;
}
}
// SAVE SCORES
private void saveStats() { try {
Files.writeString(statsFile, highScore + "," + totalApples);
} catch (IOException e) { System.out.println("Unable to save scores.");
}
}
// KEYBOARD CONTROLS
private void setupControls() {
bindKey(KeyEvent.VK_UP, 'U'); bindKey(KeyEvent.VK_DOWN, 'D'); bindKey(KeyEvent.VK_LEFT, 'L'); bindKey(KeyEvent.VK_RIGHT, 'R');
}
private void bindKey(int key, char newDirection) { String name = "move_" + key;
getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
.put(KeyStroke.getKeyStroke(key, 0), name);
getActionMap().put(name, new AbstractAction() { public void actionPerformed(ActionEvent e) {
if (!running) return;
if (newDirection == 'U' && direction != 'D') direction = 'U';
if (newDirection == 'D' && direction != 'U') direction = 'D';
if (newDirection == 'L' && direction != 'R') direction = 'L';
if (newDirection == 'R' && direction != 'L') direction = 'R';
}
});
}
// START OR RESTART GAME
public void startGame() {
bodyParts = 6;
applesEaten = 0; direction = 'R'; running = true;
for (int i = 0; i < bodyParts; i++) { x[i] = 150 - i * UNIT;
y[i] = 150;
}
newApple(); scoreLabel.setText("Score: 0");
highScoreLabel.setText("Best: " + highScore); totalLabel.setText("Total Apples: " + totalApples);
timer.setDelay(120); timer.start();
playSound(600, 100); requestFocusInWindow(); repaint();
}
// FOOD GENERATION
private void newApple() { boolean occupied;
do {
occupied = false;
appleX = random.nextInt(WIDTH / UNIT) * UNIT; appleY = random.nextInt(HEIGHT / UNIT) * UNIT;
for (int i = 0; i < bodyParts; i++) {
if (appleX == x[i] && appleY == y[i]) { occupied = true;
break;
}
}
} while (occupied);
}
// MOVEMENT
private void move() {
for (int i = bodyParts; i > 0; i--) { x[i] = x[i - 1];
y[i] = y[i - 1];
}
switch (direction) {
case 'U': y[0] -= UNIT; break; case 'D': y[0] += UNIT; break; case 'L': x[0] -= UNIT; break; case 'R': x[0] += UNIT; break;
}
}
// CHECK FOOD
private void checkApple() {
if (x[0] == appleX && y[0] == appleY) { bodyParts++;
applesEaten++;
totalApples++; playSound(900, 100);
if (applesEaten > highScore) { highScore = applesEaten;
}
scoreLabel.setText("Score: " + applesEaten); highScoreLabel.setText("Best: " + highScore); totalLabel.setText("Total Apples: " + totalApples);
saveStats(); newApple();
// Increase speed every 5 apples
timer.setDelay(Math.max(45, 120 - (applesEaten / 5) * 10));
}
}
// COLLISION DETECTION
private void checkCollisions() {
for (int i = bodyParts - 1; i > 0; i--) {
if (x[0] == x[i] && y[0] == y[i]) { endGame();
return;
}
}
if (x[0] < 0 || x[0] >= WIDTH || y[0] < 0 || y[0] >= HEIGHT) {
endGame();
}
}
private void endGame() {
running = false; timer.stop();
saveStats(); playSound(200, 400);
repaint();
}
// SOUND EFFECTS
private void playSound(int frequency, int duration) { new Thread(() -> {
try {
float sampleRate = 44100; byte[] buffer = new byte[
(int)(sampleRate * duration / 1000)];
for (int i = 0; i < buffer.length; i++) {
double angle = 2.0 * Math.PI * frequency
* i / sampleRate;
buffer[i] = (byte)( Math.sin(angle) * 100);
}
AudioFormat format = new AudioFormat( sampleRate, 8, 1, true, false);
try (SourceDataLine line = AudioSystem.getSourceDataLine(format)) {
line.open(format); line.start();
line.write(buffer, 0, buffer.length); line.drain();
}
} catch (Exception e) { Toolkit.getDefaultToolkit().beep();
}
}).start();
}
// DRAW GAME
@Override
protected void paintComponent(Graphics g) { super.paintComponent(g);
// Draw grid
g.setColor(new Color(35, 35, 35));
for (int i = 0; i < WIDTH; i += UNIT) { g.drawLine(i, 0, i, HEIGHT);
}
for (int i = 0; i < HEIGHT; i += UNIT) { g.drawLine(0, i, WIDTH, i);
}
if (running) {
// Draw apple g.setColor(Color.RED);
g.fillOval(appleX, appleY, UNIT, UNIT);
// Draw snake
for (int i = 0; i < bodyParts; i++) {
g.setColor(i == 0 ?
Color.GREEN : new Color(40, 180, 0));
g.fillRoundRect(
x[i], y[i], UNIT, UNIT, 8, 8);
}
} else {
g.setColor(Color.RED);
g.setFont(new Font("Arial", Font.BOLD, 45)); String message = "GAME OVER"; FontMetrics metrics = g.getFontMetrics();
g.drawString(message,
(WIDTH - metrics.stringWidth(message)) / 2, HEIGHT / 2 - 20);
g.setColor(Color.WHITE);
g.setFont(new Font("Arial", Font.BOLD, 22));
String score = "Your Score: " + applesEaten; g.drawString(score,
(WIDTH - g.getFontMetrics()
.stringWidth(score)) / 2,
HEIGHT / 2 + 25);
g.setFont(new Font("Arial", Font.PLAIN, 17));
String message2 = "Press RESTART GAME to play again";
g.drawString(message2,
(WIDTH - g.getFontMetrics()
.stringWidth(message2)) / 2,
HEIGHT / 2 + 65);
}
}
// GAME LOOP
@Override
public void actionPerformed(ActionEvent e) {
if (running) { move(); checkApple(); checkCollisions();
}
repaint();
}
}
public static void main(String[] args) { SwingUtilities.invokeLater(() -> {
new SnakeGame();
});
}
}
