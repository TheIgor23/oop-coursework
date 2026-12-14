package strategy;

import strategy.movement.iMoveStrategy;

public class Hero {

    private iMoveStrategy moveStrategy;

    public Hero(iMoveStrategy moveStrategy) {
        this.moveStrategy = moveStrategy;
    }

    public void SetStrategy(iMoveStrategy newStrategy) {
        this.moveStrategy = newStrategy;
    }

    public String Move() {
        return moveStrategy.Move();
    }
}
