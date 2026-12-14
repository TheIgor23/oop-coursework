package tasks;

import translator.Dictionary;
import translator.Translator;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class TranslationPanel extends TaskPanel {
    private final JTextField dictionaryPath = new JTextField("dictionary.txt");
    private final JTextArea sourceText = new JTextArea(9, 60);

    public TranslationPanel() {
        super("Task 3 - Translate",
                "Choose dictionary file, enter or upload text to translate.");
        JPanel form = verticalForm();

        JButton chooseDictionary = new JButton("File...");
        chooseDictionary.addActionListener(e -> chooseFile(dictionaryPath));
        JPanel dictRow = new JPanel(new BorderLayout(6, 0));
        dictRow.add(dictionaryPath, BorderLayout.CENTER);
        dictRow.add(chooseDictionary, BorderLayout.EAST);
        form.add(labeled("Dictionary file", dictRow));

        sourceText.setLineWrap(true);
        sourceText.setWrapStyleWord(true);
        JScrollPane sourceScroll = new JScrollPane(sourceText);
        sourceScroll.setPreferredSize(new Dimension(700, 190));
        form.add(labeled("Text to translate", sourceScroll));

        JButton loadText = new JButton("Upload text from file...");
        loadText.addActionListener(e -> loadTextFile());
        JButton translate = new JButton("Translate");
        translate.addActionListener(e -> translate());
        JButton clear = new JButton("Clear input and result");
        clear.addActionListener(e -> { sourceText.setText(""); output.setText(""); });
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttons.add(loadText);
        buttons.add(translate);
        buttons.add(clear);
        form.add(buttons);
        add(new JScrollPane(form), BorderLayout.CENTER);
    }

    private void chooseFile(JTextField target) {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Choose file dictionary");
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION)
            target.setText(chooser.getSelectedFile().getAbsolutePath());
    }

    private void loadTextFile() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Choose text file");
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                sourceText.setText(Files.readString(chooser.getSelectedFile().toPath(), StandardCharsets.UTF_8));
            } catch (IOException ex) {
                showError(ex);
            }
        }
    }

    private void translate() {
        try {
            String pathText = dictionaryPath.getText().trim();
            if (pathText.isEmpty()) throw new IllegalArgumentException("Select dictionary file.");
            if (sourceText.getText().isEmpty()) throw new IllegalArgumentException("Text to translate is empty.");

            Dictionary dictionary = Dictionary.load(Path.of(pathText));

            Translator translator = new Translator(dictionary.getWords());
            String translated = translator.translate(sourceText.getText());

            output.setText(String.valueOf(translated));
        } catch (Throwable ex) {
            showError(ex);
        }
    }
}
