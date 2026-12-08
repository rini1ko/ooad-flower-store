package ua.edu.ucu.apps.flowerstore.image;

import java.nio.file.Path;

/** A virtual proxy that loads the real image on the first display. */
public class ProxyImage implements MyImage {

    private final Path path;
    private volatile RealImage realImage;

    public ProxyImage(Path path) {
        if (path == null) throw new IllegalArgumentException("path cannot be null");
        this.path = path;
    }

    @Override
    public String display() {
        RealImage image = realImage;
        if (image == null) {
            synchronized (this) {
                image = realImage;
                if (image == null) realImage = image = new RealImage(path);
            }
        }
        return image.display();
    }
}
