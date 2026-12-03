import javax.swing.*;
import java.awt.*;
import java.io.File;

public class Main extends JFrame {

    // theme colours (green and white)
    private final Color GREEN = new Color(46, 125, 50);
    private final Color LIGHT_GREEN = new Color(232, 245, 233);

    private CardLayout cardLayout = new CardLayout();
    private JPanel mainPanel = new JPanel(cardLayout);

    private StudentProgress student;
    private JavaContent content = new JavaContent();
    private LearningModule learningModule = new LearningModule();

    // home screen stuff that changes
    private int tipIndex;
    private JLabel tipCountLabel;
    private JTextArea tipArea;

    // learn screen stuff that changes
    private int lessonIndex;
    private JLabel lessonCountLabel;
    private JLabel lessonTitleLabel;
    private JTextArea lessonBodyArea;
    private JTextArea lessonExampleArea;
    private JLabel lessonImageLabel;
    private JButton btnPrevLesson;
    private JButton btnNextLesson;

    public Main(String userName) {
        student = new StudentProgress(userName);

        setTitle("Java Language Learning app");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        // more screens (quiz) will be added here later
        mainPanel.add(createHomePanel(), "Home");
        mainPanel.add(createLearnPanel(), "Learn");
        add(mainPanel);

        // phone size for the content area, pack() so the title bar is not counted
        getContentPane().setPreferredSize(new Dimension(380, 680));
        pack();
        setLocationRelativeTo(null);

        cardLayout.show(mainPanel, "Home");
    }

    // ---------- Home screen ----------
    private JPanel createHomePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);

        // top part: app name + greeting
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setBackground(GREEN);
        header.setBorder(BorderFactory.createEmptyBorder(30, 20, 30, 20));

        JLabel title = new JLabel("Java Language Learning app");
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        title.setForeground(Color.WHITE);

        JLabel greeting = new JLabel("Hi, " + student.getName() + "! Let's learn some Java today.");
        greeting.setFont(new Font("SansSerif", Font.PLAIN, 13));
        greeting.setForeground(Color.WHITE);

        header.add(title);
        header.add(greeting);

        // middle part: tip of the day
        JPanel tipPanel = new JPanel(new BorderLayout(5, 10));
        tipPanel.setBackground(Color.WHITE);
        tipPanel.setBorder(BorderFactory.createEmptyBorder(25, 20, 10, 20));

        tipCountLabel = new JLabel();
        tipCountLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        tipCountLabel.setForeground(GREEN);

        tipArea = new JTextArea();
        tipArea.setEditable(false);
        tipArea.setLineWrap(true);
        tipArea.setWrapStyleWord(true);
        tipArea.setFont(new Font("SansSerif", Font.PLAIN, 16));
        tipArea.setBackground(LIGHT_GREEN);
        tipArea.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JButton btnNextTip = makeButton("Next tip");
        btnNextTip.addActionListener(e -> {
            tipIndex = (tipIndex + 1) % content.getTipCount();
            showTip();
        });

        tipPanel.add(tipCountLabel, BorderLayout.NORTH);
        tipPanel.add(tipArea, BorderLayout.CENTER);
        tipPanel.add(btnNextTip, BorderLayout.SOUTH);

        tipIndex = content.getTodayTipIndex();
        showTip();

        // bottom part: menu buttons
        JPanel menu = new JPanel(new GridLayout(3, 1, 0, 12));
        menu.setBackground(Color.WHITE);
        menu.setBorder(BorderFactory.createEmptyBorder(10, 20, 30, 20));

        JButton btnLearn = makeButton("Learn");
        JButton btnQuiz = makeButton("Take Quiz");
        JButton btnExit = makeButton("Exit");

        btnLearn.addActionListener(e -> cardLayout.show(mainPanel, "Learn"));
        btnQuiz.addActionListener(e -> comingSoon("Quiz"));
        btnExit.addActionListener(e -> System.exit(0));

        menu.add(btnLearn);
        menu.add(btnQuiz);
        menu.add(btnExit);

        panel.add(header, BorderLayout.NORTH);
        panel.add(tipPanel, BorderLayout.CENTER);
        panel.add(menu, BorderLayout.SOUTH);
        return panel;
    }

    // ---------- Learn screen ----------
    private JPanel createLearnPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);

        // top part: header + back to home
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(GREEN);
        header.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel learnTitle = new JLabel("Learn Java");
        learnTitle.setFont(new Font("SansSerif", Font.BOLD, 22));
        learnTitle.setForeground(Color.WHITE);

        JButton btnHome = new JButton("< Home");
        btnHome.setFocusPainted(false);
        btnHome.addActionListener(e -> cardLayout.show(mainPanel, "Home"));

        header.add(learnTitle, BorderLayout.WEST);
        header.add(btnHome, BorderLayout.EAST);

        // middle part: lesson content (scrollable, since some lessons have images)
        JPanel lessonPanel = new JPanel();
        lessonPanel.setLayout(new BoxLayout(lessonPanel, BoxLayout.Y_AXIS));
        lessonPanel.setBackground(Color.WHITE);
        lessonPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        lessonCountLabel = new JLabel();
        lessonCountLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        lessonCountLabel.setForeground(GREEN);
        lessonCountLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        lessonTitleLabel = new JLabel();
        lessonTitleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        lessonTitleLabel.setForeground(Color.BLACK);
        lessonTitleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        lessonTitleLabel.setBorder(BorderFactory.createEmptyBorder(4, 0, 10, 0));

        lessonBodyArea = makeReadOnlyTextArea();
        lessonImageLabel = new JLabel();
        lessonImageLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        lessonImageLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        lessonExampleArea = makeReadOnlyTextArea();
        lessonExampleArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        lessonExampleArea.setBackground(LIGHT_GREEN);
        lessonExampleArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        lessonPanel.add(lessonCountLabel);
        lessonPanel.add(lessonTitleLabel);
        lessonPanel.add(lessonBodyArea);
        lessonPanel.add(lessonImageLabel);
        lessonPanel.add(lessonExampleArea);

        JScrollPane scrollPane = new JScrollPane(lessonPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        // bottom part: prev / next navigation
        JPanel navPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        navPanel.setBackground(Color.WHITE);
        navPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        btnPrevLesson = makeButton("< Previous");
        btnNextLesson = makeButton("Next >");

        btnPrevLesson.addActionListener(e -> {
            if (lessonIndex > 0) {
                lessonIndex--;
                showLesson();
            }
        });
        btnNextLesson.addActionListener(e -> {
            if (lessonIndex < learningModule.getPageCount() - 1) {
                lessonIndex++;
                showLesson();
            }
        });

        navPanel.add(btnPrevLesson);
        navPanel.add(btnNextLesson);

        panel.add(header, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(navPanel, BorderLayout.SOUTH);

        lessonIndex = 0;
        showLesson();

        return panel;
    }

    private void showLesson() {
        int count = learningModule.getPageCount();
        lessonCountLabel.setText("Lesson " + (lessonIndex + 1) + " of " + count);
        lessonTitleLabel.setText(learningModule.getPageTitle(lessonIndex));
        lessonBodyArea.setText(learningModule.getPageContent(lessonIndex));

        String example = learningModule.getPageExample(lessonIndex);
        if (example == null || example.isEmpty()) {
            lessonExampleArea.setText("");
            lessonExampleArea.setVisible(false);
        } else {
            lessonExampleArea.setText(example);
            lessonExampleArea.setVisible(true);
        }

        if (learningModule.hasImage(lessonIndex)) {
            ImageIcon icon = loadLessonImage(learningModule.getImagePath(lessonIndex));
            lessonImageLabel.setIcon(icon);
            lessonImageLabel.setVisible(icon != null);
        } else {
            lessonImageLabel.setIcon(null);
            lessonImageLabel.setVisible(false);
        }

        btnPrevLesson.setEnabled(lessonIndex > 0);
        btnNextLesson.setEnabled(lessonIndex < count - 1);
    }

    // loads an image from disk and scales it to fit the 380px-wide screen
    private ImageIcon loadLessonImage(String path) {
        File file = new File(path);
        if (!file.exists()) return null;
        ImageIcon raw = new ImageIcon(path);
        int targetWidth = 320;
        int targetHeight = (int) ((double) raw.getIconHeight() / raw.getIconWidth() * targetWidth);
        Image scaled = raw.getImage().getScaledInstance(targetWidth, targetHeight, Image.SCALE_SMOOTH);
        return new ImageIcon(scaled);
    }

    private JTextArea makeReadOnlyTextArea() {
        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(new Font("SansSerif", Font.PLAIN, 14));
        area.setAlignmentX(Component.LEFT_ALIGNMENT);
        area.setMaximumSize(new Dimension(340, Integer.MAX_VALUE));
        return area;
    }

    // ---------- helpers ----------
    private void showTip() {
        tipCountLabel.setText("Tip " + (tipIndex + 1) + " of " + content.getTipCount());
        tipArea.setText(content.getTip(tipIndex));
    }

    // makes a green button with white text
    private JButton makeButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(GREEN);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 15));
        btn.setOpaque(true);            // needed on Mac so the colour shows
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        return btn;
    }

    private void comingSoon(String screenName) {
        JOptionPane.showMessageDialog(this, screenName + " screen is not ready yet.");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            String name = JOptionPane.showInputDialog(null, "What is your name?", "Welcome",
                    JOptionPane.QUESTION_MESSAGE);

            // if they cancel or leave it empty
            if (name == null || name.trim().isEmpty()) {
                name = "Guest";
            }
            new Main(name.trim()).setVisible(true);
        });
    }
}