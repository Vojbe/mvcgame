package cz.cvut.fit.niadp.mvcgame.model;

import cz.cvut.fit.niadp.mvcgame.abstractfactory.GameObjectsFactoryA;
import cz.cvut.fit.niadp.mvcgame.abstractfactory.IGameObjectsFactory;
import cz.cvut.fit.niadp.mvcgame.command.AbstractGameCommand;
import cz.cvut.fit.niadp.mvcgame.config.MvcGameConfig;
import cz.cvut.fit.niadp.mvcgame.iterator.IMovingStrategyIterator;
import cz.cvut.fit.niadp.mvcgame.iterator.MovingStrategyIterator;
import cz.cvut.fit.niadp.mvcgame.model.gameobjects.*;
import cz.cvut.fit.niadp.mvcgame.observer.IObserver;
import cz.cvut.fit.niadp.mvcgame.state.IShootingMode;
import cz.cvut.fit.niadp.mvcgame.strategy.IMovingStrategy;

import java.security.SecureRandom;
import java.util.*;
import java.util.concurrent.LinkedBlockingQueue;

import static cz.cvut.fit.niadp.mvcgame.config.MvcGameConfig.MAX_X;
import static cz.cvut.fit.niadp.mvcgame.config.MvcGameConfig.MAX_Y;

public class GameModel implements IGameModel {
    private final IGameObjectsFactory gameObjectsFactory;
    private AbsCannon cannon;
    private final List<AbsMissile> missiles;
    private List<AbsEnemy> enemies;
    private List<AbsCollision> collisions;
    private final AbsGameInfo gameInfo;
    private final Set<IObserver> observers;
    private final IMovingStrategyIterator movingStrategyIterator;
    private IMovingStrategy movingStrategy;
    private final Queue<AbstractGameCommand> unexecutedCommands;
    private final Deque<AbstractGameCommand> executedCommands;
    private int score;

    private static final SecureRandom RANDOM = new SecureRandom();

    public GameModel() {
        gameObjectsFactory = new GameObjectsFactoryA(this);
        cannon = gameObjectsFactory.createCannon();
        missiles = new ArrayList<>();
        collisions = new ArrayList<>();
        enemies = generateEnemies(gameObjectsFactory);
        gameInfo = gameObjectsFactory.createGameInfo();
        observers = new HashSet<>();
        movingStrategyIterator = new MovingStrategyIterator();
        movingStrategy = movingStrategyIterator.getCurrent();
        unexecutedCommands = new LinkedBlockingQueue<>();
        executedCommands = new ArrayDeque<>();
        score = 0;
    }

    public void update() {
        gameInfo.setModel(this);
        moveMissiles();
        executeCommands();
    }

    private void executeCommands() {
        while (!unexecutedCommands.isEmpty()) {
            executedCommands.push(unexecutedCommands.poll().doExecute());
        }
    }

    private void moveMissiles() {
        missiles.forEach(AbsMissile::move);
        destroyCollision();
        destroyEnemies();
        destroyMissiles();
        notifyObservers();
    }

    private void destroyCollision() {
        collisions.removeIf(AbsCollision::readyToDestroy);
    }

    private void destroyEnemies() {
        List <AbsEnemy> toDestroy = new ArrayList<>();
        enemies.forEach(enemy -> {
            if (enemy.isDestroyed(missiles)) {
                toDestroy.add(enemy);
                collisions.add(gameObjectsFactory.createCollision(enemy.getPosition()));
                score += 100;
            }
        });

        enemies.removeAll(toDestroy);
        if (enemies.isEmpty()) {
            enemies = generateEnemies(gameObjectsFactory);
        }
    }

    private void destroyMissiles() {
        missiles.removeAll(
                missiles.stream().filter(missile -> missile.getPosition().getX() > MAX_X || missile.getPosition().getY() > MvcGameConfig.MAX_Y).toList()
        );
    }

    @Override
    public int getScore() {
        return score;
    }

    public Position getCannonPosition() {
        return cannon.getPosition();
    }

    @Override
    public AbsCannon getCannon() {
        return cannon;
    }

    public void moveCannonUp() {
        cannon.moveUp();
        notifyObservers();
    }

    public void moveCannonDown() {
        cannon.moveDown();
        notifyObservers();
    }

    public void aimCannonUp() {
        cannon.aimUp();
        notifyObservers();
    }

    public void aimCannonDown() {
        cannon.aimDown();
        notifyObservers();
    }

    public void cannonPowerUp() {
        cannon.powerUp();
        notifyObservers();
    }

    public void cannonPowerDown() {
        cannon.powerDown();
        notifyObservers();
    }

    public void cannonShoot() {
        missiles.addAll(cannon.shoot());
        notifyObservers();
    }

    public List<AbsEnemy> generateEnemies(IGameObjectsFactory gameObjectsFactory) {
        List<AbsEnemy> newEnemies = new ArrayList<>();
        int enemiesNum = RANDOM.nextInt(5, 20);
        for (int i = 0; i < enemiesNum; i++) {
            int x = RANDOM.nextInt(500, MAX_X - 200);
            int y = RANDOM.nextInt(400, MAX_Y - 100);
            newEnemies.add(gameObjectsFactory.createEnemy(new Position(x, y)));
        }
        return newEnemies;
    }

    public List<GameObject> getGameObjects() {
        List<GameObject> objectList = new ArrayList<>(missiles);
        objectList.addAll(enemies);
        objectList.addAll(collisions);
        objectList.add(cannon);
        objectList.add(gameInfo);
        return objectList;
    }

    @Override
    public void registerObserver(IObserver observer) {
        observers.add(observer);
    }

    @Override
    public void unregisterObserver(IObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        observers.forEach(IObserver::update);
    }

    public IMovingStrategy getMovingStrategy() {
        return movingStrategy;
    }

    public void toggleMovingStrategy() {
        movingStrategy = movingStrategyIterator.getNext();
    }

    public IShootingMode getShootingMode() {
        return cannon.getShootingMode();
    }

    public void toggleShootingMode() {
        cannon.toggleShootingMode();
    }

    private static class Memento {
        private AbsCannon cannon;
        private List<AbsEnemy> enemies;
        private List<AbsCollision> collisions;
        private IMovingStrategy movingStrategy;
        private int score;
    }

    public Object createMemento() {
        Memento gameModelSnapshot = new Memento();
        gameModelSnapshot.cannon = cannon.copy();
        gameModelSnapshot.enemies = new ArrayList<>(enemies.stream().map(AbsEnemy::copy).toList());
        gameModelSnapshot.collisions = new ArrayList<>(collisions.stream().map(AbsCollision::copy).toList());
        gameModelSnapshot.movingStrategy = movingStrategy;
        gameModelSnapshot.score = score;
        return gameModelSnapshot;
    }

    public void setMemento(Object memento) {
        Memento gameModelSnapshot = (Memento) memento;
        cannon = gameModelSnapshot.cannon;
        enemies = gameModelSnapshot.enemies;
        collisions = gameModelSnapshot.collisions;
        movingStrategy = gameModelSnapshot.movingStrategy;
        score = gameModelSnapshot.score;
    }

    @Override
    public void registerCommand(AbstractGameCommand command) {
        unexecutedCommands.add(command);
    }

    @Override
    public void undoLastCommand() {
        if (!executedCommands.isEmpty()) {
            executedCommands.pop().unExecute();
            notifyObservers();
        }
    }
}