package cz.cvut.fit.niadp.mvcgame.bridge;

import cz.cvut.fit.niadp.mvcgame.model.Position;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

import static cz.cvut.fit.niadp.mvcgame.config.MvcGameConfig.*;
import static cz.cvut.fit.niadp.mvcgame.config.MvcGameResources.BACKGROUND_RESOURCE;

public class JavaFxGraphics implements IGameGraphicsImplementor {
    private final GraphicsContext graphicsContext;

    public JavaFxGraphics(GraphicsContext graphicsContext) {
        this.graphicsContext = graphicsContext;
    }

    @Override
    public void drawImage(String imagePath, Position position) {
        graphicsContext.drawImage(new Image(imagePath), position.getX(), position.getY());
    }

    @Override
    public void drawText(String text, Position position) {
        graphicsContext.fillText(text, position.getX(), position.getY());
    }

    @Override
    public void clear() {
        graphicsContext.clearRect(MIN_X, MIN_Y, MAX_X, MAX_Y);
        graphicsContext.drawImage(new Image(BACKGROUND_RESOURCE), MIN_X, MIN_Y, MAX_X, MAX_Y);
    }
}