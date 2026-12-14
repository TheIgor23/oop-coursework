package tasks;

import reflection.AnnotationInvoker;

import javax.swing.*;
import java.awt.*;

public class ReflectionPanel extends TaskPanel {

    AnnotationInvoker invoker;

    public ReflectionPanel() {
        super("Task 2 - Annotation and Reflection API",
                "Run annotated protected/private methods of Worker.");
        JPanel form = verticalForm();
        JButton run = new JButton("Run methods");
        run.addActionListener(e -> execute());
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttons.add(run);
        JButton clear = new JButton("Clear");
        clear.addActionListener(e -> output.setText(""));
        buttons.add(clear);
        form.add(buttons);
        add(form, BorderLayout.CENTER);


        this.invoker = new AnnotationInvoker(this::appendToOutput);
    }

    private void execute() {
        invoker.Run();
    }
}
