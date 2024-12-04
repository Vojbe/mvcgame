package cz.cvut.fit.niadp.mvcgame.bridge;

import cz.cvut.fit.niadp.mvcgame.config.MvcGameConfig;
import cz.cvut.fit.niadp.mvcgame.model.Position;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

import static cz.cvut.fit.niadp.mvcgame.config.MvcGameResources.BACKGROUND_RESOURCE;
import static cz.cvut.fit.niadp.mvcgame.config.MvcGameConfig.MAX_X;
import static cz.cvut.fit.niadp.mvcgame.config.MvcGameConfig.MAX_Y;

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
        graphicsContext.clearRect(0, 0, MAX_X, MvcGameConfig.MAX_Y);
        graphicsContext.drawImage(new Image(BACKGROUND_RESOURCE), 0, 0, MAX_X, MAX_Y);
    }
}