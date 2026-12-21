import javax.swing.*;
import java.awt.*;
import java.awt.geom.Path2D;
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

    // quiz screen stuff that changes
    private QuizModule quiz = new QuizModule();
    private JLabel quizCountLabel;
    private JLabel quizTypeLabel;
    private JTextArea quizQuestionArea;
    private JPanel quizAnswerPanel;
    private JRadioButton[] optionButtons;   // used for multiple choice and true/false
    private JTextField blankField;          // used for fill in the blank
    private JLabel quizFeedbackLabel;
    private JButton btnQuizAction;
    private boolean answerChecked;

    // result screen stuff that changes
    private JLabel resultPercentLabel;
    private JLabel resultMessageLabel;
    private JLabel resultCorrectLabel;
    private JLabel resultPointsLabel;
    private JLabel resultTotalLabel;
    private JLabel resultBadgeLabel;
    private JLabel resultRankLabel;

    // leaderboard screen stuff that changes
    private JLabel lbRankLabel;
    private JLabel lbPointsLabel;
    private JTextArea lbScoresArea;

    public Main(String userName) {
        student = new StudentProgress(userName);

        setTitle("Java Language Learning app");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        mainPanel.add(createHomePanel(), "Home");
        mainPanel.add(createLearnPanel(), "Learn");
        mainPanel.add(createQuizPanel(), "Quiz");
        mainPanel.add(createResultPanel(), "Result");
        mainPanel.add(createLeaderboardPanel(), "Leaderboard");
        add(mainPanel);

        // phone size for the content area, pack() so the title bar is not counted
        getContentPane().setPreferredSize(new Dimension(380, 640));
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
        header.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Java Language Learning app");
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        title.setForeground(Color.WHITE);

        JLabel greeting = new JLabel("Hi, " + student.getName() + "! Let's learn some Java today.");
        greeting.setFont(new Font("SansSerif", Font.PLAIN, 13));
        greeting.setForeground(Color.WHITE);

        header.add(title);
        header.add(greeting);

        // middle part: tip of the day
        JPanel tipPanel = new JPanel(new BorderLayout(5, 8));
        tipPanel.setBackground(Color.WHITE);
        tipPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 8, 20));

        tipCountLabel = new JLabel();
        tipCountLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        tipCountLabel.setForeground(GREEN);

        tipArea = new JTextArea();
        tipArea.setEditable(false);
        tipArea.setLineWrap(true);
        tipArea.setWrapStyleWord(true);
        tipArea.setFont(new Font("SansSerif", Font.PLAIN, 15));
        tipArea.setBackground(LIGHT_GREEN);
        tipArea.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));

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
        JPanel menu = new JPanel(new GridLayout(4, 1, 0, 10));
        menu.setBackground(Color.WHITE);
        menu.setBorder(BorderFactory.createEmptyBorder(8, 20, 20, 20));

        JButton btnLearn = makeButton("Learn");
        JButton btnQuiz = makeButton("Take Quiz");
        JButton btnLeaderboard = makeButton("Badges & Leaderboard");
        JButton btnExit = makeButton("Exit");

        btnLearn.addActionListener(e -> cardLayout.show(mainPanel, "Learn"));
        btnQuiz.addActionListener(e -> startQuiz());
        btnLeaderboard.addActionListener(e -> showLeaderboard());
        btnExit.addActionListener(e -> System.exit(0));

        menu.add(btnLearn);
        menu.add(btnQuiz);
        menu.add(btnLeaderboard);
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

    // ---------- Quiz screen ----------
    private JPanel createQuizPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);

        // top part: header + back to home
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(GREEN);
        header.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel quizTitle = new JLabel("Java Quiz");
        quizTitle.setFont(new Font("SansSerif", Font.BOLD, 22));
        quizTitle.setForeground(Color.WHITE);

        JButton btnHome = new JButton("< Home");
        btnHome.setFocusPainted(false);
        btnHome.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(this,
                    "Leave the quiz? Your answers so far will not be saved.",
                    "Leave quiz", JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.YES_OPTION) {
                cardLayout.show(mainPanel, "Home");
            }
        });

        header.add(quizTitle, BorderLayout.WEST);
        header.add(btnHome, BorderLayout.EAST);

        // middle part: question + answer choices
        JPanel questionPanel = new JPanel();
        questionPanel.setLayout(new BoxLayout(questionPanel, BoxLayout.Y_AXIS));
        questionPanel.setBackground(Color.WHITE);
        questionPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        quizCountLabel = new JLabel();
        quizCountLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        quizCountLabel.setForeground(GREEN);
        quizCountLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        quizTypeLabel = new JLabel();
        quizTypeLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        quizTypeLabel.setForeground(Color.GRAY);
        quizTypeLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        quizTypeLabel.setBorder(BorderFactory.createEmptyBorder(2, 0, 10, 0));

        quizQuestionArea = makeReadOnlyTextArea();
        quizQuestionArea.setFont(new Font("SansSerif", Font.BOLD, 16));
        quizQuestionArea.setBackground(LIGHT_GREEN);
        quizQuestionArea.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // filled in by showQuestion(), since each question type needs different inputs
        quizAnswerPanel = new JPanel();
        quizAnswerPanel.setLayout(new BoxLayout(quizAnswerPanel, BoxLayout.Y_AXIS));
        quizAnswerPanel.setBackground(Color.WHITE);
        quizAnswerPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        quizAnswerPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));

        quizFeedbackLabel = new JLabel(" ");
        quizFeedbackLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        quizFeedbackLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        questionPanel.add(quizCountLabel);
        questionPanel.add(quizTypeLabel);
        questionPanel.add(quizQuestionArea);
        questionPanel.add(quizAnswerPanel);
        questionPanel.add(quizFeedbackLabel);

        // keep the question at the top instead of stretching it to fill the screen
        JPanel questionHolder = new JPanel(new BorderLayout());
        questionHolder.setBackground(Color.WHITE);
        questionHolder.add(questionPanel, BorderLayout.NORTH);

        JScrollPane scrollPane = new JScrollPane(questionHolder);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        // bottom part: one button that changes between Submit / Next / See result
        JPanel navPanel = new JPanel(new GridLayout(1, 1));
        navPanel.setBackground(Color.WHITE);
        navPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        btnQuizAction = makeButton("Submit");
        btnQuizAction.addActionListener(e -> {
            if (!answerChecked) {
                checkCurrentAnswer();
            } else if (quiz.hasNextQuestion()) {
                quiz.nextQuestion();
                showQuestion();
            } else {
                finishQuiz();
            }
        });
        navPanel.add(btnQuizAction);

        panel.add(header, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(navPanel, BorderLayout.SOUTH);
        return panel;
    }

    private void startQuiz() {
        quiz.restart();
        showQuestion();
        cardLayout.show(mainPanel, "Quiz");
    }

    private void showQuestion() {
        Question q = quiz.getCurrentQuestion();
        quizCountLabel.setText("Question " + (quiz.getCurrentIndex() + 1) + " of " + quiz.getQuestionCount());
        quizTypeLabel.setText(q.getTypeLabel() + "  |  " + q.getPoints() + " points");
        quizQuestionArea.setText(q.getText());

        // rebuild the answer inputs for this question
        quizAnswerPanel.removeAll();
        optionButtons = null;
        blankField = null;

        if (q instanceof MultipleChoiceQuestion) {
            String[] options = ((MultipleChoiceQuestion) q).getOptions();
            ButtonGroup group = new ButtonGroup();
            optionButtons = new JRadioButton[options.length];
            for (int i = 0; i < options.length; i++) {
                JRadioButton rb = new JRadioButton(options[i]);
                rb.setFont(new Font("SansSerif", Font.PLAIN, 15));
                rb.setBackground(Color.WHITE);
                rb.setFocusPainted(false);
                rb.setAlignmentX(Component.LEFT_ALIGNMENT);
                group.add(rb);
                optionButtons[i] = rb;
                quizAnswerPanel.add(rb);
                quizAnswerPanel.add(Box.createVerticalStrut(6));
            }
        } else {
            JLabel hint = new JLabel("Type your answer:");
            hint.setFont(new Font("SansSerif", Font.PLAIN, 13));
            hint.setAlignmentX(Component.LEFT_ALIGNMENT);

            blankField = new JTextField();
            blankField.setFont(new Font("SansSerif", Font.PLAIN, 15));
            blankField.setMaximumSize(new Dimension(340, 34));
            blankField.setAlignmentX(Component.LEFT_ALIGNMENT);
            // pressing Enter works the same as clicking the button
            blankField.addActionListener(e -> btnQuizAction.doClick());

            quizAnswerPanel.add(hint);
            quizAnswerPanel.add(Box.createVerticalStrut(6));
            quizAnswerPanel.add(blankField);
        }

        quizFeedbackLabel.setText(" ");
        btnQuizAction.setText("Submit");
        answerChecked = false;

        quizAnswerPanel.revalidate();
        quizAnswerPanel.repaint();
        if (blankField != null) blankField.requestFocusInWindow();
    }

    private void checkCurrentAnswer() {
        Question q = quiz.getCurrentQuestion();
        boolean correct;

        if (optionButtons != null) {
            int picked = -1;
            for (int i = 0; i < optionButtons.length; i++) {
                if (optionButtons[i].isSelected()) picked = i;
            }
            if (picked == -1) {
                JOptionPane.showMessageDialog(this, "Please pick an answer first.");
                return;
            }
            correct = quiz.submitAnswer(picked);
            for (JRadioButton rb : optionButtons) rb.setEnabled(false);
        } else {
            String typed = blankField.getText().trim();
            if (typed.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please type an answer first.");
                return;
            }
            correct = quiz.submitAnswer(typed);
            blankField.setEditable(false);
        }

        if (correct) {
            quizFeedbackLabel.setForeground(GREEN);
            quizFeedbackLabel.setText("Correct! +" + q.getPoints() + " points");
        } else {
            quizFeedbackLabel.setForeground(new Color(198, 40, 40));
            quizFeedbackLabel.setText("Not quite. Answer: " + q.getCorrectAnswer());
        }

        answerChecked = true;
        btnQuizAction.setText(quiz.hasNextQuestion() ? "Next >" : "See result");
    }

    private void finishQuiz() {
        int percent = quiz.getScorePercent();

        // log attempt to scores.txt first so average score & rank include this attempt
        student.addPoints(quiz.getPointsEarned());
        student.saveScoreToFile(percent);

        resultPercentLabel.setText(percent + "%");
        resultMessageLabel.setText(quiz.getResultMessage());
        resultCorrectLabel.setText(quiz.getCorrectCount() + " out of " + quiz.getQuestionCount() + " correct");
        resultPointsLabel.setText("Points this quiz: " + quiz.getPointsEarned());
        resultTotalLabel.setText("Best quiz points: " + student.getTotalPoints());
        resultBadgeLabel.setText("Badge: " + student.getBadge(percent));
        String currentRank = student.getRank();
        resultRankLabel.setText(String.format("Overall Rank: %s (Avg: %.1f%%)",
                currentRank, student.getAverageScore()));
        resultRankLabel.setIcon(RankBadgeIcon.forRank(currentRank, 34));

        cardLayout.show(mainPanel, "Result");
    }

    // ---------- Result screen ----------
    private JPanel createResultPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(GREEN);
        header.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel resultTitle = new JLabel("Quiz Result");
        resultTitle.setFont(new Font("SansSerif", Font.BOLD, 22));
        resultTitle.setForeground(Color.WHITE);
        header.add(resultTitle, BorderLayout.WEST);

        // middle part: score, message, badge and overall rank, all centred
        JPanel scorePanel = new JPanel();
        scorePanel.setLayout(new BoxLayout(scorePanel, BoxLayout.Y_AXIS));
        scorePanel.setBackground(Color.WHITE);
        scorePanel.setBorder(BorderFactory.createEmptyBorder(25, 20, 15, 20));

        resultPercentLabel = makeCentredLabel(54, Font.BOLD, GREEN);
        resultMessageLabel = makeCentredLabel(21, Font.BOLD, Color.BLACK);
        resultCorrectLabel = makeCentredLabel(14, Font.PLAIN, Color.DARK_GRAY);
        resultPointsLabel = makeCentredLabel(14, Font.PLAIN, Color.DARK_GRAY);
        resultTotalLabel = makeCentredLabel(14, Font.PLAIN, Color.DARK_GRAY);
        resultBadgeLabel = makeCentredLabel(16, Font.BOLD, GREEN);
        resultRankLabel = makeCentredLabel(14, Font.BOLD, Color.DARK_GRAY);
        resultRankLabel.setIconTextGap(8);

        scorePanel.add(resultPercentLabel);
        scorePanel.add(Box.createVerticalStrut(4));
        scorePanel.add(resultMessageLabel);
        scorePanel.add(Box.createVerticalStrut(16));
        scorePanel.add(resultCorrectLabel);
        scorePanel.add(Box.createVerticalStrut(6));
        scorePanel.add(resultPointsLabel);
        scorePanel.add(Box.createVerticalStrut(6));
        scorePanel.add(resultTotalLabel);
        scorePanel.add(Box.createVerticalStrut(14));
        scorePanel.add(resultBadgeLabel);
        scorePanel.add(Box.createVerticalStrut(6));
        scorePanel.add(resultRankLabel);

        // bottom part: try again / home
        JPanel menu = new JPanel(new GridLayout(2, 1, 0, 12));
        menu.setBackground(Color.WHITE);
        menu.setBorder(BorderFactory.createEmptyBorder(10, 20, 25, 20));

        JButton btnRetry = makeButton("Try again");
        JButton btnHome = makeButton("Home");
        btnRetry.addActionListener(e -> startQuiz());
        btnHome.addActionListener(e -> cardLayout.show(mainPanel, "Home"));

        menu.add(btnRetry);
        menu.add(btnHome);

        panel.add(header, BorderLayout.NORTH);
        panel.add(scorePanel, BorderLayout.CENTER);
        panel.add(menu, BorderLayout.SOUTH);
        return panel;
    }

    // ---------- Leaderboard & Gamification screen ----------
    private JPanel createLeaderboardPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);

        // top part: header + back to home
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(GREEN);
        header.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel lbTitle = new JLabel("Leaderboard");
        lbTitle.setFont(new Font("SansSerif", Font.BOLD, 22));
        lbTitle.setForeground(Color.WHITE);

        JButton btnHome = new JButton("< Home");
        btnHome.setFocusPainted(false);
        btnHome.addActionListener(e -> cardLayout.show(mainPanel, "Home"));

        header.add(lbTitle, BorderLayout.WEST);
        header.add(btnHome, BorderLayout.EAST);

        // middle part: player rank card + top scores list
        JPanel contentPanel = new JPanel(new BorderLayout(0, 12));
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JPanel statsCard = new JPanel();
        statsCard.setLayout(new BoxLayout(statsCard, BoxLayout.Y_AXIS));
        statsCard.setBackground(LIGHT_GREEN);
        statsCard.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));

        lbRankLabel = new JLabel();
        lbRankLabel.setFont(new Font("SansSerif", Font.BOLD, 15));
        lbRankLabel.setForeground(GREEN);
        lbRankLabel.setIconTextGap(8);
        lbRankLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        lbPointsLabel = new JLabel();
        lbPointsLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lbPointsLabel.setForeground(Color.DARK_GRAY);
        lbPointsLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        statsCard.add(lbRankLabel);
        statsCard.add(Box.createVerticalStrut(6));
        statsCard.add(lbPointsLabel);

        lbScoresArea = new JTextArea();
        lbScoresArea.setEditable(false);
        lbScoresArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        lbScoresArea.setBackground(Color.WHITE);
        lbScoresArea.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        JScrollPane scrollPane = new JScrollPane(lbScoresArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Top Scores (Saved in scores.txt)"));

        contentPanel.add(statsCard, BorderLayout.NORTH);
        contentPanel.add(scrollPane, BorderLayout.CENTER);

        panel.add(header, BorderLayout.NORTH);
        panel.add(contentPanel, BorderLayout.CENTER);
        return panel;
    }

    private void showLeaderboard() {
        int attempts = student.getAttemptsCount();
        String quizWord = (attempts == 1) ? "quiz" : "quizzes";

        String currentRank = student.getRank();
        lbRankLabel.setText(student.getName() + "  |  Rank: " + currentRank);
        lbRankLabel.setIcon(RankBadgeIcon.forRank(currentRank, 32));
        lbPointsLabel.setText(String.format("Avg: %.1f%% (%d %s)  |  Best: %d pts",
                student.getAverageScore(), attempts, quizWord, student.getTotalPoints()));

        java.util.List<ScoreRecord> records = student.loadLeaderboard();
        StringBuilder sb = new StringBuilder();
        if (records.isEmpty()) {
            sb.append("No scores saved yet.\nComplete a quiz to appear here!");
        } else {
            int rank = 1;
            for (ScoreRecord r : records) {
                sb.append(String.format("#%-2d %s%n", rank++, r.toString()));
                if (rank > 15) break; // show top 15
            }
        }
        lbScoresArea.setText(sb.toString());
        lbScoresArea.setCaretPosition(0);
        cardLayout.show(mainPanel, "Leaderboard");
    }

    private JLabel makeCentredLabel(int size, int style, Color colour) {
        JLabel label = new JLabel(" ");
        label.setFont(new Font("SansSerif", style, size));
        label.setForeground(colour);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        return label;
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

    // ---------- Custom Graphics2D shield badge icon for ranks ----------
    static class RankBadgeIcon implements Icon {
        private final int width;
        private final int height;
        private final int stars;
        private final Color topColor;
        private final Color bottomColor;
        private final Color borderColor;
        private final Color starColor;

        private RankBadgeIcon(int size, int stars, Color topColor, Color bottomColor,
                              Color borderColor, Color starColor) {
            this.width = (int) Math.round(size * 0.90);
            this.height = size;
            this.stars = stars;
            this.topColor = topColor;
            this.bottomColor = bottomColor;
            this.borderColor = borderColor;
            this.starColor = starColor;
        }

        static RankBadgeIcon forRank(String rank, int size) {
            if ("Java Master".equals(rank)) {
                return new RankBadgeIcon(size, 7,
                        new Color(255, 193, 7), new Color(212, 123, 0),
                        new Color(127, 72, 0), Color.WHITE);
            }
            if ("Java Expert".equals(rank)) {
                return new RankBadgeIcon(size, 5,
                        new Color(30, 136, 229), new Color(21, 101, 192),
                        new Color(13, 71, 161), new Color(255, 224, 130));
            }
            if ("Java Coder".equals(rank)) {
                return new RankBadgeIcon(size, 3,
                        new Color(67, 160, 71), new Color(46, 125, 50),
                        new Color(27, 94, 32), new Color(255, 224, 130));
            }
            if ("Java Apprentice".equals(rank)) {
                return new RankBadgeIcon(size, 2,
                        new Color(205, 127, 50), new Color(156, 86, 24),
                        new Color(109, 59, 14), new Color(255, 248, 225));
            }
            // Novice (default)
            return new RankBadgeIcon(size, 1,
                    new Color(120, 144, 156), new Color(84, 110, 122),
                    new Color(55, 71, 79), Color.WHITE);
        }

        @Override
        public int getIconWidth() {
            return width;
        }

        @Override
        public int getIconHeight() {
            return height;
        }

        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
            g2.translate(x, y);

            // outer shield shape
            Path2D.Double shield = createShield(width, height, 1.2);
            g2.setPaint(new GradientPaint(0, 0, topColor, 0, height, bottomColor));
            g2.fill(shield);

            // subtle inner highlight bevel
            Path2D.Double innerBevel = createShield(width, height, 2.8);
            g2.setColor(new Color(255, 255, 255, 70));
            g2.setStroke(new BasicStroke(1.0f));
            g2.draw(innerBevel);

            // crisp shield outline
            g2.setColor(borderColor);
            g2.setStroke(new BasicStroke(1.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.draw(shield);

            // draw stars arranged to fit the tapering shield silhouette
            drawStars(g2);
            g2.dispose();
        }

        private Path2D.Double createShield(double w, double h, double inset) {
            double left = inset;
            double right = w - inset;
            double top = inset + h * 0.08;
            double crestY = inset;
            double midY = h * 0.50;
            double bottom = h - inset;
            double cx = w / 2.0;

            Path2D.Double p = new Path2D.Double();
            p.moveTo(left, top);
            p.quadTo(cx, crestY, right, top);
            p.lineTo(right - (w * 0.03), midY);
            p.quadTo(right - (w * 0.08), h * 0.78, cx, bottom);
            p.quadTo(left + (w * 0.08), h * 0.78, left + (w * 0.03), midY);
            p.closePath();
            return p;
        }

        private void drawStars(Graphics2D g2) {
            double cx = width / 2.0;
            double[][] coords;
            double radius;

            if (stars == 1) {
                radius = width * 0.24;
                coords = new double[][] {
                    {cx, height * 0.45}
                };
            } else if (stars == 2) {
                radius = width * 0.17;
                double dx = width * 0.19;
                coords = new double[][] {
                    {cx - dx, height * 0.44},
                    {cx + dx, height * 0.44}
                };
            } else if (stars == 3) {
                radius = width * 0.155;
                double dx = width * 0.19;
                coords = new double[][] {
                    {cx - dx, height * 0.34},
                    {cx + dx, height * 0.34},
                    {cx,      height * 0.60}
                };
            } else if (stars == 5) {
                radius = width * 0.13;
                double dxTop = width * 0.24;
                double dxBot = width * 0.15;
                coords = new double[][] {
                    {cx - dxTop, height * 0.33},
                    {cx,         height * 0.33},
                    {cx + dxTop, height * 0.33},
                    {cx - dxBot, height * 0.58},
                    {cx + dxBot, height * 0.58}
                };
            } else {
                // 7 stars: 3 top, 3 middle, 1 bottom point
                radius = width * 0.115;
                double dxTop = width * 0.25;
                double dxMid = width * 0.22;
                coords = new double[][] {
                    {cx - dxTop, height * 0.27},
                    {cx,         height * 0.27},
                    {cx + dxTop, height * 0.27},
                    {cx - dxMid, height * 0.49},
                    {cx,         height * 0.49},
                    {cx + dxMid, height * 0.49},
                    {cx,         height * 0.72}
                };
            }

            for (double[] pt : coords) {
                Path2D.Double star = createStar(pt[0], pt[1], radius, radius * 0.45);
                g2.setColor(starColor);
                g2.fill(star);
                g2.setColor(new Color(0, 0, 0, 55));
                g2.setStroke(new BasicStroke(0.55f));
                g2.draw(star);
            }
        }

        private Path2D.Double createStar(double cx, double cy, double outerR, double innerR) {
            Path2D.Double p = new Path2D.Double();
            for (int i = 0; i < 10; i++) {
                double angle = -Math.PI / 2.0 + i * Math.PI / 5.0;
                double r = (i % 2 == 0) ? outerR : innerR;
                double sx = cx + Math.cos(angle) * r;
                double sy = cy + Math.sin(angle) * r;
                if (i == 0) {
                    p.moveTo(sx, sy);
                } else {
                    p.lineTo(sx, sy);
                }
            }
            p.closePath();
            return p;
        }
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