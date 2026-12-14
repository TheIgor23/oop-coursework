package gui;

import tasks.ReflectionPanel;
import tasks.StrategyPanel;
import tasks.StreamsPanel;
import tasks.TranslationPanel;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MainWindow extends JFrame {
    private final JComboBox<String> taskSelector = new JComboBox<>(new String[]{
            "Task 1 - Strategy pattern", "Task 2 - Reflection and annotation",
            "Task 3 - Translator", "Task 4 - Stream API"
    });
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel cards = new JPanel(cardLayout);

    public MainWindow() {
        super("OOP Tasks");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(760, 650));
        setSize(900, 760);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBorder(new EmptyBorder(16, 16, 16, 16));
        setContentPane(root);

        JLabel heading = new JLabel("Tasks");
        heading.setFont(heading.getFont().deriveFont(Font.BOLD, 22f));
        JPanel top = new JPanel(new BorderLayout(8, 8));
        top.add(heading, BorderLayout.NORTH);
        JPanel selectorRow = new JPanel(new BorderLayout(8, 0));
        selectorRow.add(new JLabel("Choose task:"), BorderLayout.WEST);
        selectorRow.add(taskSelector, BorderLayout.CENTER);
        top.add(selectorRow, BorderLayout.SOUTH);
        root.add(top, BorderLayout.NORTH);

        cards.add(new StrategyPanel(), "0");
        cards.add(new ReflectionPanel(), "1");
        cards.add(new TranslationPanel(), "2");
        cards.add(new StreamsPanel(), "3");
        root.add(cards, BorderLayout.CENTER);

        taskSelector.addActionListener(e -> cardLayout.show(cards,
                String.valueOf(taskSelector.getSelectedIndex())));
    }
}
