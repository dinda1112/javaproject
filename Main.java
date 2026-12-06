import javax.swing.*;
import java.awt.*;
import java.io.File;

/**
 * Main window. Each screen is a panel in a CardLayout.
 *
 * Creators:
 *   Pauland Ipa Philip (97768) - Home screen and Learn screen
 *   Dinda Shalfa (98731) - Quiz screen
 *   Charleston Campbell (97313) - Result screen and Badges & Leaderboard screen
 * Tester:  all three members
 */
public class Main extends JFrame {

    // colours
    private final Color ACCENT = new Color(52, 94, 66);
    private final Color TEXT = new Color(40, 40, 40);
    private final Color BOX_GREY = new Color(244, 244, 244);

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
    private JScrollPane lessonScrollPane;

    // quiz screen stuff that changes
    private QuizModule quiz = new QuizModule();
    private JLabel quizCountLabel;
    private JLabel quizTypeLabel;
    private JTextArea quizQuestionArea;
    private JPanel quizAnswerPanel;
    private JRadioButton[] optionButtons;   // for MCQ and true/false
    private JTextField blankField;          // for fill in the blank
    private JLabel quizFeedbackLabel;
    private JButton btnQuizAction;
    private JButton btnReviewLesson;
    private boolean answerChecked;

    // bonus for full marks
    private static final int PERFECT_BONUS = 50;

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

        mainPanel.setBackground(Color.WHITE);
        mainPanel.add(createHomePanel(), "Home");
        mainPanel.add(createLearnPanel(), "Learn");
        mainPanel.add(createQuizPanel(), "Quiz");
        mainPanel.add(createResultPanel(), "Result");
        mainPanel.add(createLeaderboardPanel(), "Leaderboard");
        add(mainPanel);

        // phone size screen
        getContentPane().setPreferredSize(new Dimension(380, 640));
        pack();
        setLocationRelativeTo(null);

        cardLayout.show(mainPanel, "Home");
    }

    // ---------- Home screen ----------
    private JPanel createHomePanel() {
        JPanel panel = new BackgroundPanel(new BorderLayout());

        // top part: app name + greeting
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setOpaque(false);
        header.setBorder(makeHeaderBorder());

        JLabel title = new JLabel("Java Language Learning app");
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        title.setForeground(TEXT);

        JLabel greeting = new JLabel("Hi, " + student.getName() + "! Let's learn some Java today.");
        greeting.setFont(new Font("SansSerif", Font.PLAIN, 13));
        greeting.setForeground(TEXT);

        header.add(title);
        header.add(greeting);

        // middle part: tip of the day
        JPanel tipPanel = new JPanel(new BorderLayout(5, 8));
        tipPanel.setOpaque(false);
        tipPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 8, 20));

        tipCountLabel = new JLabel();
        tipCountLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        tipCountLabel.setForeground(ACCENT);

        tipArea = new JTextArea();
        tipArea.setEditable(false);
        tipArea.setFocusable(false);   // no cursor
        tipArea.setLineWrap(true);
        tipArea.setWrapStyleWord(true);
        tipArea.setFont(new Font("SansSerif", Font.PLAIN, 15));
        tipArea.setBackground(BOX_GREY);
        tipArea.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));

        JButton btnNextTip = makeButton("Next tip");
        btnNextTip.addActionListener(e -> {
            tipIndex = (tipIndex + 1) % content.getTipCount();
            showTip();
        });

        JPanel tipBox = new JPanel(new BorderLayout(0, 8));
        tipBox.setOpaque(false);
        tipBox.add(tipCountLabel, BorderLayout.NORTH);
        tipBox.add(tipArea, BorderLayout.CENTER);
        tipBox.add(btnNextTip, BorderLayout.SOUTH);
        tipPanel.add(tipBox, BorderLayout.NORTH);

        tipIndex = content.getTodayTipIndex();
        showTip();

        // bottom part: menu buttons
        JPanel menu = new JPanel(new GridLayout(4, 1, 0, 10));
        menu.setOpaque(false);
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
        panel.setOpaque(false);

        // top part: header + back to home
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(makeHeaderBorder());

        JLabel learnTitle = new JLabel("Learn Java");
        learnTitle.setFont(new Font("SansSerif", Font.BOLD, 18));
        learnTitle.setForeground(TEXT);

        JButton btnHome = new JButton("< Home");
        btnHome.setFocusPainted(false);
        btnHome.addActionListener(e -> cardLayout.show(mainPanel, "Home"));

        header.add(learnTitle, BorderLayout.WEST);
        header.add(btnHome, BorderLayout.EAST);

        // middle part: lesson content
        JPanel lessonPanel = new JPanel();
        lessonPanel.setLayout(new BoxLayout(lessonPanel, BoxLayout.Y_AXIS));
        lessonPanel.setOpaque(false);
        lessonPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        lessonCountLabel = new JLabel();
        lessonCountLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        lessonCountLabel.setForeground(ACCENT);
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
        lessonExampleArea.setFont(new Font("Monospaced", Font.PLAIN, 11));
        lessonExampleArea.setBackground(BOX_GREY);
        lessonExampleArea.setOpaque(true);
        lessonExampleArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        lessonPanel.add(lessonCountLabel);
        lessonPanel.add(lessonTitleLabel);
        lessonPanel.add(lessonBodyArea);
        lessonPanel.add(lessonImageLabel);
        lessonPanel.add(lessonExampleArea);

        lessonScrollPane = new JScrollPane(lessonPanel);
        lessonScrollPane.setBorder(null);
        lessonScrollPane.setOpaque(false);
        lessonScrollPane.getViewport().setOpaque(false);
        lessonScrollPane.getVerticalScrollBar().setUnitIncrement(16);

        // bottom part: prev / next navigation
        JPanel navPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        navPanel.setOpaque(false);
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
            } else {
                startQuiz();   // last lesson goes to quiz
            }
        });

        navPanel.add(btnPrevLesson);
        navPanel.add(btnNextLesson);

        panel.add(header, BorderLayout.NORTH);
        panel.add(lessonScrollPane, BorderLayout.CENTER);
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
        btnNextLesson.setText(lessonIndex == count - 1 ? "Take the Quiz >" : "Next >");

        // back to the top
        SwingUtilities.invokeLater(() -> lessonScrollPane.getViewport().setViewPosition(new Point(0, 0)));
    }

    // lesson pop-up for the review button
    private void showLessonPopup(int index) {
        String text = learningModule.getPageContent(index);
        String example = learningModule.getPageExample(index);
        if (!example.isEmpty()) {
            text += "\n\nExample:\n" + example;
        }

        JTextArea area = makeReadOnlyTextArea();
        area.setText(text);
        area.setCaretPosition(0);
        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(300, 260));

        JOptionPane.showMessageDialog(this, scroll, learningModule.getPageTitle(index),
                JOptionPane.PLAIN_MESSAGE);
    }

    // load image and resize to fit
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
        panel.setOpaque(false);

        // top part: header + back to home
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(makeHeaderBorder());

        JLabel quizTitle = new JLabel("Java Quiz");
        quizTitle.setFont(new Font("SansSerif", Font.BOLD, 18));
        quizTitle.setForeground(TEXT);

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
        questionPanel.setOpaque(false);
        questionPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        quizCountLabel = new JLabel();
        quizCountLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        quizCountLabel.setForeground(ACCENT);
        quizCountLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        quizTypeLabel = new JLabel();
        quizTypeLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        quizTypeLabel.setForeground(Color.GRAY);
        quizTypeLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        quizTypeLabel.setBorder(BorderFactory.createEmptyBorder(2, 0, 10, 0));

        quizQuestionArea = makeReadOnlyTextArea();
        quizQuestionArea.setFont(new Font("SansSerif", Font.BOLD, 16));
        quizQuestionArea.setBackground(BOX_GREY);
        quizQuestionArea.setOpaque(true);
        quizQuestionArea.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        quizAnswerPanel = new JPanel();
        quizAnswerPanel.setLayout(new BoxLayout(quizAnswerPanel, BoxLayout.Y_AXIS));
        quizAnswerPanel.setOpaque(false);
        quizAnswerPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        quizAnswerPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));

        quizFeedbackLabel = new JLabel(" ");
        quizFeedbackLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        quizFeedbackLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // shows after a wrong answer
        btnReviewLesson = new JButton();
        btnReviewLesson.setFocusPainted(false);
        btnReviewLesson.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnReviewLesson.setVisible(false);
        btnReviewLesson.addActionListener(e ->
                showLessonPopup(quiz.getCurrentQuestion().getLessonNumber() - 1));

        questionPanel.add(quizCountLabel);
        questionPanel.add(quizTypeLabel);
        questionPanel.add(quizQuestionArea);
        questionPanel.add(quizAnswerPanel);
        questionPanel.add(quizFeedbackLabel);
        questionPanel.add(Box.createVerticalStrut(8));
        questionPanel.add(btnReviewLesson);

        JPanel questionHolder = new JPanel(new BorderLayout());
        questionHolder.setOpaque(false);
        questionHolder.add(questionPanel, BorderLayout.NORTH);

        JScrollPane scrollPane = new JScrollPane(questionHolder);
        scrollPane.setBorder(null);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        // bottom part: Submit / Next button
        JPanel navPanel = new JPanel(new GridLayout(1, 1));
        navPanel.setOpaque(false);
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
                rb.setOpaque(false);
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
            // Enter = click
            blankField.addActionListener(e -> btnQuizAction.doClick());

            quizAnswerPanel.add(hint);
            quizAnswerPanel.add(Box.createVerticalStrut(6));
            quizAnswerPanel.add(blankField);
        }

        quizFeedbackLabel.setText(" ");
        btnReviewLesson.setVisible(false);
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
            quizFeedbackLabel.setForeground(ACCENT);
            quizFeedbackLabel.setText("Correct! +" + q.getPoints() + " points");
        } else {
            quizFeedbackLabel.setForeground(new Color(198, 40, 40));
            quizFeedbackLabel.setText("Not quite. Answer: " + q.getCorrectAnswer());

            int lesson = q.getLessonNumber();
            if (lesson > 0) {
                btnReviewLesson.setText("Review Lesson " + lesson + ": "
                        + learningModule.getPageTitle(lesson - 1));
                btnReviewLesson.setVisible(true);
            }
        }

        answerChecked = true;
        btnQuizAction.setText(quiz.hasNextQuestion() ? "Next >" : "See result");
    }

    private void finishQuiz() {
        int percent = quiz.getScorePercent();

        // bonus if all correct
        int bonus = (quiz.getCorrectCount() == quiz.getQuestionCount()) ? PERFECT_BONUS : 0;

        // save first so the rank includes this quiz
        student.addPoints(quiz.getPointsEarned(), bonus);
        student.saveScoreToFile(percent);

        resultPercentLabel.setText(percent + "%");
        resultMessageLabel.setText(quiz.getResultMessage());
        resultCorrectLabel.setText(quiz.getCorrectCount() + " out of " + quiz.getQuestionCount() + " correct");
        String pointsText = "Points this quiz: " + quiz.getPointsEarned();
        if (bonus > 0) pointsText += " (+" + bonus + " perfect bonus)";
        resultPointsLabel.setText(pointsText);
        resultTotalLabel.setText("Best quiz points: " + student.getTotalPoints());
        resultBadgeLabel.setText("Badge: " + student.getBadge(percent));
        resultRankLabel.setText(String.format("Overall Rank: %s (Avg: %.1f%%)",
                student.getRank(), student.getAverageScore()));

        cardLayout.show(mainPanel, "Result");
    }

    // ---------- Result screen ----------
    private JPanel createResultPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(makeHeaderBorder());

        JLabel resultTitle = new JLabel("Quiz Result");
        resultTitle.setFont(new Font("SansSerif", Font.BOLD, 18));
        resultTitle.setForeground(TEXT);
        header.add(resultTitle, BorderLayout.WEST);

        // middle part: score, badge and rank
        JPanel scorePanel = new JPanel();
        scorePanel.setLayout(new BoxLayout(scorePanel, BoxLayout.Y_AXIS));
        scorePanel.setOpaque(false);
        scorePanel.setBorder(BorderFactory.createEmptyBorder(25, 20, 15, 20));

        resultPercentLabel = makeCentredLabel(40, Font.BOLD, ACCENT);
        resultMessageLabel = makeCentredLabel(18, Font.BOLD, TEXT);
        resultCorrectLabel = makeCentredLabel(14, Font.PLAIN, Color.DARK_GRAY);
        resultPointsLabel = makeCentredLabel(14, Font.PLAIN, Color.DARK_GRAY);
        resultTotalLabel = makeCentredLabel(14, Font.PLAIN, Color.DARK_GRAY);
        resultBadgeLabel = makeCentredLabel(16, Font.BOLD, ACCENT);
        resultRankLabel = makeCentredLabel(14, Font.BOLD, Color.DARK_GRAY);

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
        menu.setOpaque(false);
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

    // ---------- Leaderboard screen ----------
    private JPanel createLeaderboardPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);

        // top part: header + back to home
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(makeHeaderBorder());

        JLabel lbTitle = new JLabel("Leaderboard");
        lbTitle.setFont(new Font("SansSerif", Font.BOLD, 18));
        lbTitle.setForeground(TEXT);

        JButton btnHome = new JButton("< Home");
        btnHome.setFocusPainted(false);
        btnHome.addActionListener(e -> cardLayout.show(mainPanel, "Home"));

        header.add(lbTitle, BorderLayout.WEST);
        header.add(btnHome, BorderLayout.EAST);

        // middle part: rank + top scores
        JPanel contentPanel = new JPanel(new BorderLayout(0, 12));
        contentPanel.setOpaque(false);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JPanel statsCard = new JPanel(new GridLayout(2, 1, 0, 4));
        statsCard.setBackground(BOX_GREY);
        statsCard.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));

        lbRankLabel = new JLabel();
        lbRankLabel.setFont(new Font("SansSerif", Font.BOLD, 15));
        lbRankLabel.setForeground(ACCENT);

        lbPointsLabel = new JLabel();
        lbPointsLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lbPointsLabel.setForeground(Color.DARK_GRAY);

        statsCard.add(lbRankLabel);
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

        lbRankLabel.setText(student.getName() + "  |  Rank: " + student.getRank());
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
        area.setOpaque(false);   // transparent
        return area;
    }

    // grey line under the title
    private javax.swing.border.Border makeHeaderBorder() {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(210, 210, 210)),
                BorderFactory.createEmptyBorder(14, 20, 12, 20));
    }

    // ---------- helpers ----------
    private void showTip() {
        tipCountLabel.setText("Tip " + (tipIndex + 1) + " of " + content.getTipCount());
        tipArea.setText(content.getTip(tipIndex));
    }

    // normal button
    private JButton makeButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("SansSerif", Font.PLAIN, 14));
        btn.setFocusPainted(false);
        return btn;
    }

    // home screen background (images/background.png)
    private static class BackgroundPanel extends JPanel {

        private Image background;

        BackgroundPanel(LayoutManager layout) {
            super(layout);
            setBackground(Color.WHITE);
            for (String path : new String[] {"images/background.png", "images/background.jpg"}) {
                if (new File(path).exists()) {
                    background = new ImageIcon(path).getImage();
                    break;
                }
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (background == null) return;

            // fill the screen without stretching
            int imgW = background.getWidth(this);
            int imgH = background.getHeight(this);
            double scale = Math.max((double) getWidth() / imgW, (double) getHeight() / imgH);
            int w = (int) (imgW * scale);
            int h = (int) (imgH * scale);
            g.drawImage(background, (getWidth() - w) / 2, (getHeight() - h) / 2, w, h, this);

            g.setColor(new Color(255, 255, 255, 140));
            g.fillRect(0, 0, getWidth(), getHeight());
        }
    }

    public static void main(String[] args) {
        // use the Windows/Mac look
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // keep the default look
        }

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