package tasks;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

abstract class TaskPanel extends JPanel {
    protected final JTextArea output = new JTextArea(8, 60);

    TaskPanel(String title, String description) {
        super(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(12, 0, 0, 0));
        JPanel header = new JPanel(new BorderLayout(4, 4));
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(titleLabel.getFont().deriveFont(Font.BOLD, 17f));
        header.add(titleLabel, BorderLayout.NORTH);
        header.add(new JLabel(description), BorderLayout.CENTER);
        add(header, BorderLayout.NORTH);

        output.setEditable(false);
        output.setLineWrap(true);
        output.setWrapStyleWord(true);
        output.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        JScrollPane outputScroll = new JScrollPane(output);
        outputScroll.setBorder(BorderFactory.createTitledBorder("Output"));
        outputScroll.setPreferredSize(new Dimension(700, 170));
        add(outputScroll, BorderLayout.SOUTH);
    }

    protected JPanel verticalForm() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        return panel;
    }

    protected JPanel labeled(String label, Component component) {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(new JLabel(label), BorderLayout.NORTH);
        panel.add(component, BorderLayout.CENTER);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 110));
        return panel;
    }

    protected void appendToOutput(String text) {
        output.append(text + "\n");
    }

    protected void showError(Throwable error) {
        Throwable cause = error;
        while ((cause instanceof InvocationTargetException || cause instanceof ExceptionInInitializerError)
                && cause.getCause() != null) cause = cause.getCause();
        String message = cause.getMessage();
        output.setText("Error: " + cause.getClass().getSimpleName()
                + (message == null ? "" : "\n" + message));
    }

    protected static List<Integer> parseIntegers(String text) {
        if (text == null || text.trim().isEmpty()) return new ArrayList<>();
        return Arrays.stream(text.trim().split("[,;\\s]+"))
                .filter(s -> !s.isBlank()).map(Integer::parseInt).collect(Collectors.toList());
    }

    protected static List<String> parseLines(String text) {
        return Arrays.stream(text.split("\\R", -1)).filter(s -> !s.isEmpty()).collect(Collectors.toList());
    }
}
