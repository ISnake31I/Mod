import javax.imageio.ImageIO;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

public final class GenerateImperiumAssets {
    private static final Color TRANSPARENT = new Color(0, 0, 0, 0);
    private static final Color METAL = new Color(54, 59, 61);
    private static final Color METAL_LIGHT = new Color(145, 145, 126);
    private static final Color BRASS = new Color(190, 145, 55);
    private static final Color RED = new Color(130, 32, 29);

    public static void main(String[] args) throws Exception {
        Path root = Path.of(args[0]);
        Path items = root.resolve("assets/imperium/textures/item");
        Path blocks = root.resolve("assets/imperium/textures/block");
        Path entities = root.resolve("assets/imperium/textures/entity");
        Path assets = root.resolve("assets/imperium");
        Files.createDirectories(items);
        Files.createDirectories(blocks);
        Files.createDirectories(entities);
        Files.createDirectories(assets);

        ImageIO.write(lasgun(), "png", items.resolve("lasgun.png").toFile());
        ImageIO.write(boltgun(), "png", items.resolve("boltgun.png").toFile());
        ImageIO.write(chargeCell(), "png", items.resolve("charge_cell.png").toFile());
        ImageIO.write(boltRound(), "png", items.resolve("bolt_round.png").toFile());
        ImageIO.write(voxBeacon(), "png", blocks.resolve("vox_beacon.png").toFile());
        ImageIO.write(orkSkin(), "png", entities.resolve("ork_boy.png").toFile());
        ImageIO.write(icon(), "png", assets.resolve("icon.png").toFile());
        System.out.println("Generated Imperium's Frontier textures.");
    }

    private static BufferedImage image(int w, int h) {
        return new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
    }

    private static void rect(Graphics2D g, Color c, int x, int y, int w, int h) {
        g.setColor(c);
        g.fillRect(x, y, w, h);
    }

    private static BufferedImage lasgun() {
        BufferedImage im = image(16, 16);
        Graphics2D g = im.createGraphics();
        rect(g, METAL, 1, 6, 13, 4);
        rect(g, new Color(39, 43, 45), 2, 5, 9, 6);
        rect(g, METAL_LIGHT, 10, 6, 5, 2);
        rect(g, new Color(25, 28, 29), 14, 6, 2, 2);
        rect(g, RED, 6, 5, 4, 2);
        rect(g, BRASS, 7, 7, 2, 1);
        rect(g, new Color(76, 80, 68), 5, 3, 4, 2);
        rect(g, METAL_LIGHT, 5, 3, 3, 1);
        rect(g, new Color(88, 55, 35), 5, 10, 3, 4);
        rect(g, METAL, 4, 12, 4, 2);
        rect(g, BRASS, 2, 7, 1, 2);
        g.dispose();
        return im;
    }

    private static BufferedImage boltgun() {
        BufferedImage im = image(16, 16);
        Graphics2D g = im.createGraphics();
        rect(g, new Color(42, 43, 42), 1, 5, 13, 6);
        rect(g, METAL_LIGHT, 11, 6, 4, 3);
        rect(g, new Color(25, 27, 28), 14, 6, 2, 3);
        rect(g, RED, 4, 4, 5, 2);
        rect(g, BRASS, 5, 6, 3, 2);
        rect(g, METAL_LIGHT, 3, 5, 2, 1);
        rect(g, new Color(84, 55, 35), 6, 10, 3, 4);
        rect(g, METAL, 5, 13, 5, 1);
        rect(g, BRASS, 2, 7, 1, 2);
        rect(g, new Color(75, 79, 78), 9, 3, 3, 2);
        rect(g, RED, 10, 4, 2, 1);
        g.dispose();
        return im;
    }

    private static BufferedImage chargeCell() {
        BufferedImage im = image(16, 16);
        Graphics2D g = im.createGraphics();
        rect(g, new Color(30, 34, 36), 4, 2, 8, 12);
        rect(g, METAL_LIGHT, 5, 3, 6, 10);
        rect(g, new Color(70, 105, 113), 6, 4, 4, 7);
        rect(g, new Color(40, 205, 215), 7, 5, 2, 5);
        rect(g, BRASS, 6, 1, 4, 2);
        rect(g, RED, 5, 12, 6, 2);
        rect(g, new Color(18, 21, 22), 6, 14, 4, 1);
        g.dispose();
        return im;
    }

    private static BufferedImage boltRound() {
        BufferedImage im = image(16, 16);
        Graphics2D g = im.createGraphics();
        rect(g, new Color(70, 72, 70), 6, 3, 4, 10);
        rect(g, BRASS, 6, 2, 4, 3);
        rect(g, new Color(190, 55, 32), 7, 1, 2, 2);
        rect(g, new Color(125, 91, 48), 5, 9, 6, 4);
        rect(g, new Color(37, 39, 39), 5, 12, 6, 2);
        rect(g, METAL_LIGHT, 7, 4, 1, 4);
        g.dispose();
        return im;
    }

    private static BufferedImage voxBeacon() {
        BufferedImage im = image(16, 16);
        Graphics2D g = im.createGraphics();
        rect(g, new Color(73, 72, 64), 0, 0, 16, 16);
        for (int i = 0; i < 16; i += 4) rect(g, new Color(88, 82, 66), i, 0, 1, 16);
        rect(g, new Color(36, 39, 39), 2, 2, 12, 12);
        rect(g, BRASS, 3, 3, 10, 1);
        rect(g, BRASS, 3, 12, 10, 1);
        rect(g, new Color(49, 77, 80), 4, 5, 8, 5);
        rect(g, new Color(42, 206, 211), 6, 6, 4, 3);
        rect(g, new Color(190, 47, 35), 7, 4, 2, 1);
        rect(g, METAL_LIGHT, 1, 7, 2, 2);
        rect(g, METAL_LIGHT, 13, 7, 2, 2);
        g.dispose();
        return im;
    }

    private static BufferedImage orkSkin() {
        BufferedImage im = image(64, 64);
        Graphics2D g = im.createGraphics();
        rect(g, new Color(67, 119, 49), 0, 0, 64, 64);
        // Head, face and crude tusks.
        rect(g, new Color(80, 140, 55), 8, 8, 8, 8);
        rect(g, new Color(38, 48, 34), 8, 9, 8, 2);
        rect(g, new Color(230, 177, 82), 9, 11, 2, 1);
        rect(g, new Color(230, 177, 82), 13, 11, 2, 1);
        rect(g, new Color(25, 28, 23), 11, 13, 3, 1);
        rect(g, new Color(230, 218, 172), 9, 14, 2, 2);
        rect(g, new Color(230, 218, 172), 14, 14, 1, 2);
        rect(g, new Color(50, 77, 37), 0, 0, 8, 8);
        rect(g, RED, 1, 2, 6, 3);
        // Chest plate, leather straps and red shoulder armor.
        rect(g, new Color(46, 49, 45), 20, 20, 8, 12);
        rect(g, RED, 20, 20, 4, 4);
        rect(g, BRASS, 22, 24, 2, 2);
        rect(g, new Color(116, 77, 42), 24, 20, 2, 12);
        rect(g, new Color(90, 133, 52), 44, 20, 4, 12);
        rect(g, RED, 44, 20, 4, 4);
        rect(g, new Color(90, 133, 52), 36, 52, 4, 12);
        rect(g, new Color(112, 78, 44), 20, 52, 4, 12);
        rect(g, new Color(52, 54, 50), 20, 60, 4, 4);
        rect(g, new Color(52, 54, 50), 36, 60, 4, 4);
        // Dark leather belt and scraps.
        rect(g, new Color(47, 39, 31), 20, 29, 8, 2);
        rect(g, BRASS, 23, 29, 2, 2);
        rect(g, new Color(110, 75, 42), 32, 20, 8, 12);
        rect(g, RED, 32, 22, 4, 3);
        g.dispose();
        return im;
    }

    private static BufferedImage icon() {
        BufferedImage im = image(64, 64);
        Graphics2D g = im.createGraphics();
        rect(g, new Color(14, 18, 21), 0, 0, 64, 64);
        rect(g, new Color(105, 79, 39), 4, 4, 56, 56);
        rect(g, new Color(22, 27, 29), 7, 7, 50, 50);
        rect(g, RED, 12, 12, 40, 40);
        rect(g, new Color(185, 149, 83), 18, 17, 28, 7);
        rect(g, new Color(185, 149, 83), 25, 24, 14, 21);
        rect(g, new Color(185, 149, 83), 18, 43, 28, 6);
        rect(g, new Color(35, 40, 39), 23, 29, 18, 10);
        rect(g, new Color(40, 204, 207), 29, 29, 6, 9);
        g.dispose();
        return im;
    }
}
