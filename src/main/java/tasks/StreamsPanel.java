package tasks;

import streams.StreamTasks;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

public class StreamsPanel extends TaskPanel {
    private final JTextField averageInput = new JTextField("1, 2, 2, 3, 4, 4, 5");
    private final JTextArea transformInput = new JTextArea("string\nspbstu\nasus", 3, 40);
    private final JTextField uniqueInput = new JTextField("1, 2, 2, 3, 4, 4, 5");
    private final JTextField lastInput = new JTextField("alpha, beta, gamma");
    private final JTextField evenInput = new JTextField("1, 2, 3, 4, 5, 6");
    private final JTextArea mapInput = new JTextArea("Apple\nBanana\nCherry", 3, 40);

    public StreamsPanel() {
        super("Task 4 - Stream API",
                "Complete all inputs. Program will run all methods and show results.");
        JPanel form = verticalForm();
        form.add(labeled("1. Average", averageInput));
        form.add(labeled("2. 'new_' prefix", new JScrollPane(transformInput)));
        form.add(labeled("3. Unique squares", uniqueInput));
        form.add(labeled("4. Last element", lastInput));
        form.add(labeled("5. Sum of evens", evenInput));
        form.add(labeled("6. Strings to Map", new JScrollPane(mapInput)));

        JButton run = new JButton("Run");
        run.addActionListener(e -> execute());
        JButton clear = new JButton("Clear");
        clear.addActionListener(e -> output.setText(""));
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttons.add(run);
        buttons.add(clear);
        form.add(buttons);
        add(new JScrollPane(form), BorderLayout.CENTER);
    }

    private void execute() {

        StringBuilder result = new StringBuilder();

        List<Integer> averageValues = parseIntegers(averageInput.getText());
        Object average = StreamTasks.average(averageValues);
        result.append("1. Average: ").append(average).append('\n');

        List<String> transformValues = parseLines(transformInput.getText());
        Object transformed = StreamTasks.addPrefix(transformValues);
        result.append("2. 'new_' prefix: ").append(transformed).append('\n');

        List<Integer> uniqueValues = parseIntegers(uniqueInput.getText());
        Object squares = StreamTasks.uniqueSquares(uniqueValues);
        result.append("3. Unique squares: ").append(squares).append('\n');

        List<String> collectionValues = Arrays.stream(lastInput.getText().split("[,;]", -1))
                .map(String::trim).filter(s -> !s.isEmpty()).collect(Collectors.toList());
        try {
            Object last = StreamTasks.lastElement(collectionValues);
            result.append("4. Last element: ").append(last).append('\n');
        } catch (NoSuchElementException ex) {
            result.append("4. Last element: error - ")
                    .append(ex.getMessage()).append('\n');
        }

        List<Integer> evenValues = parseIntegers(evenInput.getText());
        int[] evenArray = evenValues.stream().mapToInt(Integer::intValue).toArray();
        Object evenSum = StreamTasks.sumEven(evenArray);
        result.append("5. Sum of even: ").append(evenSum).append('\n');

        List<String> mapValues = parseLines(mapInput.getText());
        Object map = StreamTasks.stringsToMap(mapValues);
        result.append("6. Map: ").append(map).append('\n');

        output.setText(result.toString());

    }
}
