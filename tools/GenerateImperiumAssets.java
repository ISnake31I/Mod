import javax.imageio.ImageIO;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.nio.file.Files;
import java.nio.file.Path;

public final class GenerateImperiumAssets {
    private static final Color METAL = new Color(54, 59, 61);
    private static final Color METAL_LIGHT = new Color(145, 145, 126);
    private static final Color BRASS = new Color(190, 145, 55);
    private static final Color RED = new Color(130, 32, 29);
    private static final Color ARMOUR_BLUE = new Color(34, 65, 92);
    private static final Color ARMOUR_LIGHT = new Color(65, 111, 145);
    private static final Color ORK_GREEN = new Color(75, 135, 49);
    private static final Color CHITIN = new Color(70, 35, 73);

    public static void main(String[] args) throws Exception {
        Path root = Path.of(args[0]);
        Path items = root.resolve("assets/imperium/textures/item");
        Path blocks = root.resolve("assets/imperium/textures/block");
        Path entities = root.resolve("assets/imperium/textures/entity");
        Path armour = root.resolve("assets/imperium/textures/models/armor");
        Path assets = root.resolve("assets/imperium");
        Files.createDirectories(items);
        Files.createDirectories(blocks);
        Files.createDirectories(entities);
        Files.createDirectories(armour);
        Files.createDirectories(assets);

        write(lasgun(), items.resolve("lasgun.png"));
        write(boltgun(), items.resolve("boltgun.png"));
        write(boltRifle(), items.resolve("bolt_rifle.png"));
        write(chainsword(), items.resolve("chainsword.png"));
        write(chargeCell(), items.resolve("charge_cell.png"));
        write(boltRound(), items.resolve("bolt_round.png"));
        write(armourIcon(0), items.resolve("astartes_helmet.png"));
        write(armourIcon(1), items.resolve("astartes_chestplate.png"));
        write(armourIcon(2), items.resolve("astartes_leggings.png"));
        write(armourIcon(3), items.resolve("astartes_boots.png"));
        write(voxBeacon(), blocks.resolve("vox_beacon.png"));
        write(orkSkin(), entities.resolve("ork_boy.png"));
        write(hormagauntSkin(), entities.resolve("hormagaunt.png"));
        write(powerArmourLayerOne(), armour.resolve("power_armor_layer_1.png"));
        write(powerArmourLayerTwo(), armour.resolve("power_armor_layer_2.png"));
        write(icon(), assets.resolve("icon.png"));
        System.out.println("Generated Mk X armour, unique Ork and Tyranid skins, and faction equipment textures.");
    }

    private static void write(BufferedImage image, Path path) throws Exception {
        ImageIO.write(image, "png", path.toFile());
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

    private static BufferedImage boltRifle() {
        BufferedImage im = image(16, 16);
        Graphics2D g = im.createGraphics();
        rect(g, new Color(35, 43, 48), 0, 5, 15, 5);
        rect(g, ARMOUR_BLUE, 2, 4, 8, 3);
        rect(g, METAL_LIGHT, 9, 6, 6, 2);
        rect(g, new Color(20, 24, 27), 14, 5, 2, 3);
        rect(g, RED, 3, 4, 4, 1);
        rect(g, BRASS, 4, 7, 3, 1);
        rect(g, new Color(93, 62, 42), 5, 9, 3, 5);
        rect(g, METAL, 4, 12, 5, 2);
        rect(g, new Color(28, 33, 37), 9, 3, 2, 3);
        rect(g, BRASS, 2, 6, 1, 2);
        g.dispose();
        return im;
    }

    private static BufferedImage chainsword() {
        BufferedImage im = image(16, 16);
        Graphics2D g = im.createGraphics();
        rect(g, new Color(47, 51, 52), 7, 1, 3, 10);
        rect(g, METAL_LIGHT, 8, 1, 1, 9);
        rect(g, BRASS, 6, 2, 1, 8);
        rect(g, RED, 7, 3, 3, 2);
        rect(g, new Color(25, 28, 30), 6, 8, 5, 3);
        rect(g, new Color(111, 70, 42), 7, 10, 3, 4);
        rect(g, BRASS, 6, 13, 5, 1);
        for (int i = 2; i < 10; i += 2) rect(g, new Color(192, 197, 187), 10, i, 2, 1);
        rect(g, new Color(190, 45, 37), 10, 5, 2, 2);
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

    private static BufferedImage armourIcon(int type) {
        BufferedImage im = image(16, 16);
        Graphics2D g = im.createGraphics();
        rect(g, new Color(22, 29, 34), 2, 2, 12, 12);
        rect(g, ARMOUR_BLUE, 3, 3, 10, 10);
        rect(g, ARMOUR_LIGHT, 4, 4, 8, 2);
        rect(g, BRASS, 3, 3, 10, 1);
        rect(g, BRASS, 3, 12, 10, 1);
        if (type == 0) {
            rect(g, RED, 5, 6, 6, 5);
            rect(g, new Color(220, 199, 144), 6, 7, 4, 1);
            rect(g, new Color(220, 199, 144), 7, 9, 2, 2);
        } else if (type == 1) {
            rect(g, ARMOUR_LIGHT, 4, 6, 8, 5);
            rect(g, RED, 7, 6, 2, 3);
            rect(g, BRASS, 5, 8, 6, 1);
        } else if (type == 2) {
            rect(g, ARMOUR_LIGHT, 4, 5, 3, 6);
            rect(g, ARMOUR_LIGHT, 9, 5, 3, 6);
            rect(g, BRASS, 7, 6, 2, 4);
        } else {
            rect(g, ARMOUR_LIGHT, 4, 5, 3, 6);
            rect(g, ARMOUR_LIGHT, 9, 5, 3, 6);
            rect(g, new Color(24, 28, 30), 4, 10, 8, 2);
        }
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
        rect(g, ORK_GREEN, 0, 0, 64, 64);
        // Distinct ork face: heavy brow, wide jaw, tusks and red war paint.
        rect(g, new Color(52, 94, 37), 8, 8, 8, 8);
        rect(g, new Color(30, 43, 27), 8, 9, 8, 3);
        rect(g, new Color(238, 180, 51), 9, 11, 2, 1);
        rect(g, new Color(238, 180, 51), 13, 11, 2, 1);
        rect(g, new Color(30, 25, 20), 11, 13, 3, 1);
        rect(g, new Color(236, 220, 175), 9, 14, 2, 3);
        rect(g, new Color(236, 220, 175), 14, 14, 2, 3);
        rect(g, RED, 4, 10, 3, 6);
        rect(g, new Color(53, 77, 37), 0, 0, 8, 8);
        rect(g, RED, 1, 2, 6, 3);

        // Scrap-metal torso, crude leather straps and plated shoulders.
        rect(g, new Color(55, 57, 52), 20, 20, 8, 12);
        rect(g, RED, 20, 20, 4, 4);
        rect(g, BRASS, 22, 24, 2, 2);
        rect(g, new Color(116, 77, 42), 24, 20, 2, 12);
        rect(g, new Color(86, 128, 45), 44, 20, 4, 12);
        rect(g, RED, 44, 20, 4, 4);
        rect(g, METAL_LIGHT, 46, 25, 1, 3);
        rect(g, new Color(92, 136, 49), 36, 52, 4, 12);
        rect(g, new Color(112, 78, 44), 20, 52, 4, 12);
        rect(g, new Color(52, 54, 50), 20, 60, 4, 4);
        rect(g, new Color(52, 54, 50), 36, 60, 4, 4);
        rect(g, new Color(47, 39, 31), 20, 29, 8, 2);
        rect(g, BRASS, 23, 29, 2, 2);
        rect(g, new Color(110, 75, 42), 32, 20, 8, 12);
        rect(g, RED, 32, 22, 4, 3);
        rect(g, new Color(25, 27, 24), 42, 22, 3, 5);
        g.dispose();
        return im;
    }

    private static BufferedImage hormagauntSkin() {
        BufferedImage im = image(64, 64);
        Graphics2D g = im.createGraphics();
        rect(g, new Color(83, 47, 82), 0, 0, 64, 64);
        // Carapace plates.
        rect(g, new Color(36, 24, 48), 0, 0, 20, 13);
        rect(g, new Color(51, 30, 63), 20, 0, 22, 14);
        rect(g, new Color(30, 23, 39), 42, 0, 22, 15);
        rect(g, new Color(124, 54, 96), 3, 2, 14, 2);
        rect(g, new Color(125, 55, 94), 23, 2, 16, 2);
        rect(g, new Color(117, 48, 85), 45, 3, 15, 2);

        // Segmented flesh, ribs and limb bands.
        rect(g, new Color(117, 60, 104), 0, 18, 64, 11);
        for (int x = 2; x < 64; x += 8) rect(g, new Color(49, 33, 61), x, 18, 2, 11);
        rect(g, new Color(35, 27, 43), 20, 30, 24, 12);
        rect(g, new Color(99, 50, 93), 22, 31, 20, 9);
        rect(g, new Color(25, 23, 36), 23, 34, 18, 2);

        // Acid-green eyes and chitin blade highlights.
        rect(g, new Color(154, 209, 94), 5, 10, 3, 2);
        rect(g, new Color(154, 209, 94), 12, 10, 3, 2);
        rect(g, new Color(35, 25, 45), 6, 11, 1, 1);
        rect(g, new Color(35, 25, 45), 13, 11, 1, 1);
        rect(g, new Color(201, 111, 144), 4, 43, 4, 16);
        rect(g, new Color(201, 111, 144), 56, 43, 4, 16);
        rect(g, new Color(185, 225, 118), 5, 45, 2, 10);
        rect(g, new Color(185, 225, 118), 57, 45, 2, 10);
        g.dispose();
        return im;
    }

    private static BufferedImage powerArmourLayerOne() {
        BufferedImage im = image(64, 32);
        Graphics2D g = im.createGraphics();
        rect(g, new Color(25, 37, 49), 0, 0, 64, 32);

        // Helmet plate.
        rect(g, ARMOUR_BLUE, 1, 1, 14, 14);
        rect(g, ARMOUR_LIGHT, 2, 2, 12, 3);
        rect(g, new Color(15, 22, 29), 3, 7, 10, 5);
        rect(g, RED, 5, 8, 6, 2);
        rect(g, BRASS, 1, 14, 14, 1);

        // Torso and backpack segments.
        rect(g, ARMOUR_BLUE, 16, 16, 16, 15);
        rect(g, ARMOUR_LIGHT, 17, 16, 14, 3);
        rect(g, BRASS, 17, 29, 14, 2);
        rect(g, RED, 21, 21, 6, 6);
        rect(g, new Color(230, 215, 164), 23, 22, 2, 4);

        // Shoulder and upper arm plates.
        rect(g, ARMOUR_BLUE, 40, 16, 8, 15);
        rect(g, ARMOUR_LIGHT, 40, 16, 8, 3);
        rect(g, BRASS, 40, 28, 8, 2);
        rect(g, RED, 42, 20, 4, 5);
        rect(g, ARMOUR_BLUE, 32, 16, 8, 15);
        rect(g, ARMOUR_LIGHT, 33, 16, 6, 3);
        rect(g, BRASS, 33, 28, 6, 2);

        // Imperial gold trim, rivets and hazard details.
        for (int x = 2; x < 15; x += 4) rect(g, BRASS, x, 4, 1, 1);
        for (int x = 18; x < 31; x += 4) rect(g, BRASS, x, 19, 1, 1);
        rect(g, new Color(20, 25, 29), 50, 16, 13, 15);
        rect(g, BRASS, 51, 17, 11, 2);
        rect(g, RED, 53, 21, 7, 6);
        rect(g, new Color(230, 215, 164), 55, 22, 3, 4);
        g.dispose();
        return im;
    }

    private static BufferedImage powerArmourLayerTwo() {
        BufferedImage im = image(64, 32);
        Graphics2D g = im.createGraphics();
        rect(g, new Color(25, 37, 49), 0, 0, 64, 32);
        // Two reinforced greaves and articulated knee joints.
        rect(g, ARMOUR_BLUE, 0, 0, 16, 16);
        rect(g, ARMOUR_LIGHT, 1, 1, 14, 3);
        rect(g, BRASS, 2, 13, 12, 2);
        rect(g, RED, 4, 6, 8, 5);
        rect(g, new Color(230, 215, 164), 7, 7, 2, 3);

        rect(g, ARMOUR_BLUE, 16, 16, 16, 16);
        rect(g, ARMOUR_LIGHT, 17, 17, 14, 3);
        rect(g, BRASS, 18, 29, 12, 2);
        rect(g, RED, 20, 22, 8, 5);
        rect(g, new Color(230, 215, 164), 23, 23, 2, 3);

        rect(g, ARMOUR_BLUE, 32, 0, 16, 16);
        rect(g, ARMOUR_LIGHT, 33, 1, 14, 3);
        rect(g, BRASS, 34, 13, 12, 2);
        rect(g, RED, 36, 6, 8, 5);
        rect(g, new Color(230, 215, 164), 39, 7, 2, 3);

        rect(g, ARMOUR_BLUE, 48, 16, 16, 16);
        rect(g, ARMOUR_LIGHT, 49, 17, 14, 3);
        rect(g, BRASS, 50, 29, 12, 2);
        rect(g, RED, 52, 22, 8, 5);
        rect(g, new Color(230, 215, 164), 55, 23, 2, 3);
        g.dispose();
        return im;
    }

    private static BufferedImage icon() {
        BufferedImage im = image(64, 64);
        Graphics2D g = im.createGraphics();
        rect(g, new Color(12, 17, 22), 0, 0, 64, 64);
        rect(g, new Color(159, 119, 52), 4, 4, 56, 56);
        rect(g, new Color(20, 31, 43), 7, 7, 50, 50);
        rect(g, ARMOUR_BLUE, 13, 12, 38, 40);
        rect(g, ARMOUR_LIGHT, 18, 15, 28, 8);
        rect(g, RED, 20, 26, 24, 16);
        rect(g, new Color(227, 204, 148), 26, 28, 12, 12);
        rect(g, new Color(20, 28, 35), 29, 29, 6, 10);
        rect(g, BRASS, 16, 45, 32, 4);
        g.dispose();
        return im;
    }
}
