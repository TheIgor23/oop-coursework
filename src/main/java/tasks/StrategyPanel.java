package tasks;

import strategy.Hero;
import strategy.movement.FlyStrategy;
import strategy.movement.HorseRideStrategy;
import strategy.movement.WalkStrategy;
import strategy.movement.iMoveStrategy;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class StrategyPanel extends TaskPanel {

    private static final List<iMoveStrategy> STRATEGY_LIST = List.of(
            new WalkStrategy(),
            new FlyStrategy(),
            new HorseRideStrategy()
    );

    private final JComboBox<String> strategyBox =
            new JComboBox<>(STRATEGY_LIST
                    .stream()
                    .map(s -> s.getClass().getSimpleName()).toArray(String[]::new)
            );

    private final Hero hero = new Hero(STRATEGY_LIST.getFirst());

    public StrategyPanel() {
        super("Task 1 - Strategy pattern",
                "Choose hero movement strategy.");
        JPanel form = verticalForm();
        form.add(labeled("Movement strategy", strategyBox));
        JButton run = new JButton("Move");
        run.addActionListener(e -> execute());
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttons.add(run);
        JButton clear = new JButton("Clear");
        clear.addActionListener(e -> output.setText(""));
        buttons.add(clear);
        form.add(buttons);
        add(form, BorderLayout.CENTER);
    }

    private void execute() {
        hero.SetStrategy(STRATEGY_LIST.get(strategyBox.getSelectedIndex()));
        appendToOutput(hero.Move());
    }
}
