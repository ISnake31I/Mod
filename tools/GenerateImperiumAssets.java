import javax.imageio.ImageIO;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Random;

public final class GenerateImperiumAssets {
    private static final Color BLACK = new Color(12, 16, 19);
    private static final Color IRON = new Color(39, 45, 49);
    private static final Color IRON_LIGHT = new Color(112, 122, 125);
    private static final Color GOLD = new Color(192, 151, 74);
    private static final Color RED = new Color(127, 34, 36);
    private static final Color BLUE = new Color(38, 72, 105);
    private static final Color BLUE_LIGHT = new Color(79, 125, 160);
    private static final Color ORK_GREEN = new Color(76, 130, 48);
    private static final Color CHITIN = new Color(71, 37, 83);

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
        write(weaponAtlas("plasma"), items.resolve("plasma_gun.png"));
        write(weaponAtlas("melta"), items.resolve("melta_gun.png"));
        write(weaponAtlas("heavy"), items.resolve("heavy_bolter.png"));
        write(weaponAtlas("pistol"), items.resolve("bolt_pistol.png"));
        write(weaponAtlas("shoota"), items.resolve("ork_shoota.png"));
        write(weaponAtlas("flesh"), items.resolve("tyranid_fleshborer.png"));
        write(ammoIcon(new Color(25, 68, 96), new Color(65, 205, 244)), items.resolve("plasma_cell.png"));
        write(ammoIcon(new Color(80, 46, 28), new Color(240, 117, 41)), items.resolve("promethium_cell.png"));
        write(ammoIcon(new Color(67, 63, 47), new Color(190, 149, 63)), items.resolve("scrap_round.png"));
        write(ammoIcon(new Color(68, 39, 78), new Color(163, 220, 91)), items.resolve("biomass_spike.png"));
        write(chargeCell(), items.resolve("charge_cell.png"));
        write(boltRound(), items.resolve("bolt_round.png"));
        write(lasBolt(), items.resolve("las_bolt.png"));
        write(exoskeletonIcon(), items.resolve("astartes_exoskeleton.png"));
        write(voxBeacon(), blocks.resolve("vox_beacon.png"));
        write(orkSkin(), entities.resolve("ork_boy.png"));
        write(hormagauntSkin(), entities.resolve("hormagaunt.png"));
        write(exoskeletonTexture(), entities.resolve("astartes_exoskeleton.png"));
        write(armourLayerOne(), armour.resolve("power_armor_layer_1.png"));
        write(armourLayerTwo(), armour.resolve("power_armor_layer_2.png"));
        write(icon(), assets.resolve("icon.png"));
        System.out.println("Generated high-detail 3D weapon atlases, Mk X exoskeleton surfaces and faction textures.");
    }

    private static void write(BufferedImage image, Path path) throws Exception {
        ImageIO.write(image, "png", path.toFile());
    }

    private static BufferedImage image(int width, int height) {
        return new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
    }

    private static void rect(Graphics2D g, Color color, int x, int y, int w, int h) {
        g.setColor(color);
        g.fillRect(x, y, w, h);
    }

    private static void line(Graphics2D g, Color color, int x1, int y1, int x2, int y2, float width) {
        g.setColor(color);
        g.setStroke(new BasicStroke(width));
        g.drawLine(x1, y1, x2, y2);
    }

    private static void rivet(Graphics2D g, int x, int y, int radius) {
        g.setColor(new Color(10, 13, 15));
        g.fillOval(x - radius, y - radius, radius * 2, radius * 2);
        g.setColor(new Color(198, 190, 160));
        g.fillOval(x - radius + 1, y - radius + 1, Math.max(1, radius - 1), Math.max(1, radius - 1));
        g.setColor(new Color(72, 77, 77));
        g.drawOval(x - radius, y - radius, radius * 2, radius * 2);
    }

    private static void panel(Graphics2D g, int x, int y, int w, int h,
                              Color base, Color highlight, Color shadow) {
        g.setPaint(new GradientPaint(x, y, highlight, x + w, y + h, base));
        g.fillRect(x, y, w, h);
        line(g, highlight, x, y, x + w - 1, y, 2.0F);
        line(g, shadow, x, y + h - 1, x + w - 1, y + h - 1, 2.0F);
        line(g, shadow, x + w - 1, y, x + w - 1, y + h - 1, 1.5F);
        line(g, new Color(225, 222, 204, 100), x + 2, y + 2, x + w - 3, y + 2, 1.0F);
    }

    private static void textureNoise(BufferedImage image, long seed, Color dark, Color light, int count) {
        Random random = new Random(seed);
        Graphics2D g = image.createGraphics();
        for (int i = 0; i < count; i++) {
            int x = random.nextInt(image.getWidth());
            int y = random.nextInt(image.getHeight());
            g.setColor(random.nextBoolean() ? new Color(light.getRed(), light.getGreen(), light.getBlue(), 55)
                    : new Color(dark.getRed(), dark.getGreen(), dark.getBlue(), 70));
            g.fillRect(x, y, 1 + random.nextInt(3), 1 + random.nextInt(2));
        }
        g.dispose();
    }

    private static BufferedImage weaponAtlas(String type) {
        BufferedImage im = image(128, 128);
        Graphics2D g = im.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        Color base;
        Color highlight;
        Color accent;
        switch (type) {
            case "las" -> { base = new Color(43, 59, 54); highlight = new Color(131, 151, 139); accent = new Color(56, 205, 214); }
            case "bolt" -> { base = new Color(38, 42, 44); highlight = new Color(133, 139, 134); accent = new Color(155, 43, 43); }
            case "rifle" -> { base = new Color(32, 49, 66); highlight = BLUE_LIGHT; accent = GOLD; }
            case "plasma" -> { base = new Color(26, 43, 68); highlight = new Color(104, 151, 190); accent = new Color(69, 189, 255); }
            case "melta" -> { base = new Color(58, 43, 31); highlight = new Color(166, 119, 71); accent = new Color(232, 102, 34); }
            case "heavy" -> { base = new Color(31, 34, 36); highlight = new Color(124, 129, 128); accent = new Color(196, 160, 87); }
            case "pistol" -> { base = new Color(44, 46, 48); highlight = new Color(155, 155, 145); accent = new Color(167, 49, 46); }
            case "shoota" -> { base = new Color(54, 60, 39); highlight = new Color(133, 128, 86); accent = new Color(192, 154, 57); }
            case "flesh" -> { base = new Color(62, 38, 76); highlight = new Color(151, 82, 137); accent = new Color(166, 222, 91); }
            default -> { base = new Color(43, 43, 42); highlight = IRON_LIGHT; accent = GOLD; }
        }

        rect(g, new Color(13, 16, 18), 0, 0, 128, 128);
        g.setPaint(new GradientPaint(0, 4, highlight, 128, 120, base));
        g.fillRect(3, 3, 122, 122);
        panel(g, 5, 5, 118, 118, base, highlight, BLACK);

        // A continuous industrial surface: no repeating checkerboard of square tiles.
        panel(g, 9, 12, 110, 30, base.darker(), highlight, BLACK);
        rect(g, accent, 12, 14, 104, 3);
        rect(g, new Color(16, 20, 22), 12, 18, 104, 2);
        for (int i = 0; i < 13; i++) {
            int x = 14 + i * 8;
            line(g, new Color(18, 22, 23), x, 24, x + 4, 38, 1.4F);
            line(g, new Color(180, 177, 154, 105), x + 2, 23, x + 5, 36, 0.8F);
        }

        panel(g, 10, 49, 108, 48, base, highlight, BLACK);
        panel(g, 15, 54, 98, 36, base.brighter(), highlight, BLACK);
        rect(g, new Color(14, 18, 20), 19, 59, 90, 2);
        rect(g, accent, 19, 62, 90, 2);
        rect(g, new Color(16, 20, 22), 19, 66, 90, 2);

        panel(g, 20, 72, 39, 12, new Color(18, 22, 24), highlight, BLACK);
        for (int i = 0; i < 6; i++) line(g, accent, 24 + i * 5, 74, 24 + i * 5, 82, 1.7F);
        panel(g, 67, 72, 39, 12, new Color(18, 22, 24), highlight, BLACK);
        for (int i = 0; i < 7; i++) {
            line(g, new Color(16, 20, 22), 71 + i * 5, 74, 71 + i * 5, 82, 2.1F);
            line(g, highlight, 72 + i * 5, 74, 72 + i * 5, 82, 0.7F);
        }

        for (int i = 0; i < 10; i++) {
            rivet(g, 12 + i * 11, 10, 2);
            rivet(g, 12 + i * 11, 116, 2);
        }
        panel(g, 17, 101, 43, 13, new Color(22, 26, 27), GOLD, BLACK);
        g.setColor(new Color(226, 218, 188));
        g.setFont(new Font("Dialog", Font.BOLD, 8));
        g.drawString(type.equals("flesh") ? "BIO-09" : "MUNITORUM", 21, 110);
        for (int i = 0; i < 7; i++) line(g, GOLD, 83 + i * 5, 102, 86 + i * 5, 112, 1.8F);

        if (type.equals("plasma")) {
            for (int i = 0; i < 5; i++) {
                rect(g, new Color(42, 160, 227), 23 + i * 16, 45, 8, 4);
                rect(g, new Color(186, 239, 255), 25 + i * 16, 45, 2, 4);
            }
        } else if (type.equals("melta")) {
            for (int i = 0; i < 5; i++) {
                rect(g, new Color(220, 90, 36), 23 + i * 16, 45, 8, 4);
                rect(g, new Color(246, 190, 107), 25 + i * 16, 45, 2, 4);
            }
        } else if (type.equals("shoota")) {
            for (int i = 0; i < 4; i++) line(g, new Color(36, 39, 28), 21, 45 + i * 5, 104, 45 + i * 5, 2.2F);
            rect(g, accent, 20, 92, 82, 3);
        } else if (type.equals("flesh")) {
            for (int i = 0; i < 8; i++) {
                g.setColor(new Color(157, 71, 133));
                g.fillOval(20 + i * 11, 44 + (i % 2) * 5, 6, 6);
                g.setColor(accent);
                g.drawOval(20 + i * 11, 44 + (i % 2) * 5, 6, 6);
            }
        } else if (type.equals("chain")) {
            for (int i = 0; i < 12; i++) {
                Polygon tooth = new Polygon(new int[]{16 + i * 8, 20 + i * 8, 23 + i * 8},
                        new int[]{46, 39, 46}, 3);
                g.setColor(i % 2 == 0 ? new Color(225, 225, 208) : GOLD);
                g.fillPolygon(tooth);
            }
            rect(g, RED, 15, 49, 95, 4);
        } else if (type.equals("las")) {
            panel(g, 23, 45, 82, 5, new Color(16, 27, 30), accent, BLACK);
            rect(g, new Color(177, 247, 237), 30, 46, 66, 2);
        } else if (type.equals("bolt") || type.equals("heavy") || type.equals("pistol")) {
            rect(g, accent, 24, 45, 76, 4);
            for (int i = 0; i < 9; i++) rivet(g, 25 + i * 9, 52, 1);
        } else if (type.equals("rifle")) {
            panel(g, 24, 45, 82, 6, new Color(17, 27, 39), GOLD, BLACK);
            g.setColor(new Color(173, 211, 223));
            g.drawOval(53, 44, 24, 24);
            line(g, GOLD, 65, 42, 65, 72, 1.2F);
        }

        g.dispose();
        textureNoise(im, type.hashCode() * 51L, new Color(12, 15, 17), new Color(194, 184, 155), 700);
        return im;
    }

    private static BufferedImage ammoIcon(Color casing, Color accent) {
        BufferedImage im = image(64, 64);
        Graphics2D g = im.createGraphics();
        rect(g, new Color(10, 14, 17), 0, 0, 64, 64);
        panel(g, 10, 6, 44, 52, casing, IRON_LIGHT, BLACK);
        panel(g, 16, 11, 32, 42, casing.brighter(), accent, BLACK);
        rect(g, accent, 22, 17, 20, 29);
        rect(g, new Color(233, 226, 203), 27, 19, 4, 25);
        rect(g, BLACK, 17, 45, 30, 4);
        rect(g, GOLD, 19, 50, 26, 3);
        rivet(g, 14, 12, 2); rivet(g, 50, 12, 2);
        rivet(g, 14, 52, 2); rivet(g, 50, 52, 2);
        g.dispose();
        textureNoise(im, casing.getRGB() * 31L, BLACK, IRON_LIGHT, 180);
        return im;
    }

    private static BufferedImage lasgun() { return weaponAtlas("las"); }
    private static BufferedImage boltgun() { return weaponAtlas("bolt"); }
    private static BufferedImage boltRifle() { return weaponAtlas("rifle"); }
    private static BufferedImage chainsword() { return weaponAtlas("chain"); }

    private static BufferedImage chargeCell() {
        BufferedImage im = image(64, 64);
        Graphics2D g = im.createGraphics();
        rect(g, BLACK, 0, 0, 64, 64);
        panel(g, 12, 5, 40, 54, new Color(36, 42, 43), IRON_LIGHT, BLACK);
        panel(g, 18, 12, 28, 40, new Color(27, 63, 70), new Color(85, 154, 160), BLACK);
        rect(g, new Color(28, 191, 212), 26, 17, 12, 29);
        rect(g, new Color(170, 246, 239), 29, 18, 3, 25);
        for (int y = 18; y < 46; y += 6) line(g, new Color(15, 75, 87), 20, y, 44, y, 2.0F);
        rect(g, GOLD, 21, 6, 22, 5);
        rect(g, RED, 17, 50, 30, 5);
        rivet(g, 15, 10, 2); rivet(g, 49, 10, 2);
        rivet(g, 15, 54, 2); rivet(g, 49, 54, 2);
        g.dispose();
        textureNoise(im, 7001, BLACK, IRON_LIGHT, 300);
        return im;
    }

    private static BufferedImage boltRound() {
        BufferedImage im = image(64, 64);
        Graphics2D g = im.createGraphics();
        rect(g, BLACK, 0, 0, 64, 64);
        panel(g, 21, 6, 22, 47, new Color(83, 87, 83), new Color(184, 184, 169), BLACK);
        g.setColor(new Color(165, 121, 57));
        Polygon tip = new Polygon(new int[]{21, 32, 43}, new int[]{13, 3, 13}, 3);
        g.fillPolygon(tip);
        rect(g, RED, 24, 15, 16, 8);
        rect(g, new Color(28, 33, 34), 21, 43, 22, 9);
        rect(g, GOLD, 22, 48, 20, 3);
        line(g, new Color(226, 221, 199), 27, 14, 27, 40, 2);
        for (int i = 0; i < 4; i++) {
            line(g, BLACK, 22, 28 + i * 4, 42, 28 + i * 4, 1.0F);
        }
        rivet(g, 24, 20, 1); rivet(g, 40, 20, 1);
        g.dispose();
        textureNoise(im, 7002, BLACK, IRON_LIGHT, 200);
        return im;
    }

    private static BufferedImage lasBolt() {
        BufferedImage im = image(64, 64);
        Graphics2D g = im.createGraphics();
        rect(g, new Color(13, 21, 26), 0, 0, 64, 64);
        panel(g, 20, 7, 24, 50, new Color(24, 69, 82), new Color(72, 169, 180), BLACK);
        rect(g, new Color(29, 213, 230), 25, 13, 14, 34);
        rect(g, new Color(210, 253, 247), 29, 14, 5, 29);
        rect(g, new Color(37, 139, 163), 22, 8, 20, 4);
        rect(g, new Color(37, 139, 163), 22, 52, 20, 4);
        rivet(g, 24, 10, 2); rivet(g, 40, 10, 2);
        g.dispose();
        return im;
    }

    private static BufferedImage exoskeletonIcon() {
        BufferedImage im = image(64, 64);
        Graphics2D g = im.createGraphics();
        rect(g, BLACK, 0, 0, 64, 64);
        panel(g, 5, 4, 54, 56, new Color(25, 43, 61), BLUE_LIGHT, BLACK);
        // Chest plate silhouette and oversized shoulders.
        rect(g, BLUE, 18, 17, 28, 31);
        rect(g, BLUE_LIGHT, 11, 20, 12, 18);
        rect(g, BLUE_LIGHT, 41, 20, 12, 18);
        rect(g, new Color(21, 32, 43), 23, 10, 18, 14);
        rect(g, GOLD, 20, 15, 24, 3);
        rect(g, RED, 26, 22, 12, 13);
        rect(g, new Color(229, 207, 159), 29, 23, 6, 10);
        rect(g, GOLD, 15, 41, 34, 5);
        rect(g, new Color(27, 32, 36), 21, 47, 22, 7);
        // Backpack exhausts.
        rect(g, IRON_LIGHT, 12, 8, 7, 14);
        rect(g, IRON_LIGHT, 45, 8, 7, 14);
        rect(g, RED, 13, 10, 5, 3);
        rect(g, RED, 46, 10, 5, 3);
        for (int x = 9; x < 56; x += 8) rivet(g, x, 6, 1);
        g.dispose();
        textureNoise(im, 8004, BLACK, new Color(208, 190, 148), 250);
        return im;
    }

    private static BufferedImage exoskeletonTexture() {
        BufferedImage im = image(128, 128);
        Graphics2D g = im.createGraphics();
        rect(g, new Color(22, 39, 55), 0, 0, 128, 128);
        // UV islands: helmet.
        panel(g, 2, 2, 25, 25, BLUE, BLUE_LIGHT, BLACK);
        rect(g, RED, 7, 10, 15, 7);
        rect(g, new Color(17, 24, 30), 8, 18, 13, 5);
        rect(g, GOLD, 5, 6, 19, 3);
        line(g, new Color(219, 211, 186), 8, 20, 20, 20, 1.2F);
        rivet(g, 4, 4, 1); rivet(g, 25, 4, 1);

        // Chest, abdomen and eagle breastplate.
        panel(g, 29, 25, 34, 36, BLUE, BLUE_LIGHT, BLACK);
        panel(g, 33, 29, 26, 27, new Color(31, 62, 91), BLUE_LIGHT, new Color(12, 21, 29));
        rect(g, GOLD, 33, 29, 26, 3);
        rect(g, GOLD, 33, 53, 26, 3);
        rect(g, RED, 43, 34, 9, 12);
        g.setColor(new Color(231, 211, 163));
        Polygon eagle = new Polygon(new int[]{37, 43, 47, 51, 57, 51, 47, 43},
                new int[]{37, 34, 38, 34, 37, 42, 40, 42}, 8);
        g.fillPolygon(eagle);
        line(g, GOLD, 46, 36, 46, 49, 2.0F);
        for (int x = 35; x < 60; x += 6) rivet(g, x, 31, 1);
        rivet(g, 35, 54, 1); rivet(g, 57, 54, 1);

        // Backpack and reactor housings.
        panel(g, 65, 26, 30, 37, new Color(24, 34, 43), IRON_LIGHT, BLACK);
        rect(g, GOLD, 68, 28, 24, 3);
        panel(g, 71, 33, 18, 23, new Color(31, 75, 83), new Color(112, 161, 162), BLACK);
        rect(g, new Color(46, 201, 218), 76, 37, 8, 14);
        rect(g, new Color(188, 239, 230), 79, 38, 2, 12);
        rect(g, RED, 68, 58, 24, 3);
        for (int i = 0; i < 4; i++) {
            rect(g, new Color(19, 22, 23), 67 + i * 7, 10, 4, 12);
            rect(g, IRON_LIGHT, 68 + i * 7, 11, 2, 9);
        }

        // Shoulder plates, arm bracers and reinforced knee/greave armour.
        panel(g, 3, 66, 27, 23, BLUE, BLUE_LIGHT, BLACK);
        rect(g, RED, 9, 71, 14, 12);
        rect(g, GOLD, 7, 69, 18, 2);
        rect(g, new Color(229, 211, 165), 14, 73, 4, 8);
        panel(g, 34, 66, 27, 23, BLUE, BLUE_LIGHT, BLACK);
        rect(g, RED, 40, 71, 14, 12);
        rect(g, GOLD, 38, 69, 18, 2);
        panel(g, 66, 67, 25, 22, new Color(27, 52, 74), BLUE_LIGHT, BLACK);
        for (int x = 70; x < 90; x += 5) line(g, GOLD, x, 72, x, 82, 1.1F);
        panel(g, 96, 67, 28, 22, new Color(27, 52, 74), BLUE_LIGHT, BLACK);
        rect(g, GOLD, 100, 70, 20, 2);
        rect(g, RED, 104, 75, 12, 8);
        rect(g, new Color(230, 213, 176), 109, 76, 3, 6);

        // Greaves and boots.
        panel(g, 3, 94, 27, 30, BLUE, BLUE_LIGHT, BLACK);
        rect(g, GOLD, 6, 96, 21, 3);
        rect(g, RED, 10, 104, 13, 11);
        rect(g, new Color(230, 213, 176), 15, 106, 3, 7);
        panel(g, 34, 94, 27, 30, BLUE, BLUE_LIGHT, BLACK);
        rect(g, GOLD, 37, 96, 21, 3);
        rect(g, RED, 41, 104, 13, 11);
        rect(g, new Color(230, 213, 176), 46, 106, 3, 7);
        panel(g, 66, 94, 26, 30, new Color(28, 39, 50), IRON_LIGHT, BLACK);
        rect(g, GOLD, 69, 117, 20, 3);
        for (int x = 70; x < 88; x += 5) line(g, new Color(189, 195, 189), x, 100, x, 113, 1.0F);
        panel(g, 97, 94, 27, 30, new Color(28, 39, 50), IRON_LIGHT, BLACK);
        rect(g, RED, 102, 101, 17, 11);
        rect(g, GOLD, 100, 117, 21, 3);
        for (int i = 0; i < 7; i++) rivet(g, 4 + i * 19, 126, 1);

        // Small technical stencils and warning stripes.
        g.setColor(new Color(224, 211, 172));
        g.setFont(new Font("Dialog", Font.BOLD, 6));
        g.drawString("X MK", 96, 61);
        g.drawString("A-998", 4, 62);
        for (int i = 0; i < 7; i++) {
            line(g, new Color(224, 176, 67), 99 + i * 3, 5, 102 + i * 3, 9, 1.7F);
        }
        g.dispose();
        textureNoise(im, 414122L, BLACK, new Color(190, 184, 163), 5000);
        return im;
    }

    private static BufferedImage armourLayerOne() {
        BufferedImage im = image(64, 32);
        Graphics2D g = im.createGraphics();
        rect(g, BLUE, 0, 0, 64, 32);
        for (int y = 0; y < 32; y += 8) {
            for (int x = 0; x < 64; x += 8) {
                panel(g, x, y, 8, 8, BLUE, BLUE_LIGHT, BLACK);
            }
        }
        rect(g, RED, 20, 8, 23, 14);
        rect(g, GOLD, 17, 6, 29, 2);
        rect(g, GOLD, 17, 22, 29, 2);
        g.dispose();
        return im;
    }

    private static BufferedImage armourLayerTwo() {
        BufferedImage im = image(64, 32);
        Graphics2D g = im.createGraphics();
        rect(g, new Color(30, 41, 52), 0, 0, 64, 32);
        for (int x = 0; x < 64; x += 16) {
            panel(g, x + 1, 1, 14, 30, BLUE, BLUE_LIGHT, BLACK);
            rect(g, GOLD, x + 3, 27, 10, 2);
            for (int y = 5; y < 25; y += 7) rivet(g, x + 4, y, 1);
        }
        g.dispose();
        return im;
    }

    private static BufferedImage voxBeacon() {
        BufferedImage im = image(128, 128);
        Graphics2D g = im.createGraphics();
        rect(g, new Color(53, 55, 51), 0, 0, 128, 128);
        for (int y = 0; y < 128; y += 16) {
            for (int x = 0; x < 128; x += 16) {
                panel(g, x + 1, y + 1, 14, 14, new Color(65, 67, 60),
                        new Color(120, 110, 82), new Color(18, 20, 20));
                rivet(g, x + 3, y + 3, 1);
            }
        }
        panel(g, 25, 15, 78, 98, new Color(38, 43, 44), GOLD, BLACK);
        panel(g, 34, 24, 60, 80, new Color(29, 61, 68), new Color(108, 146, 141), BLACK);
        rect(g, GOLD, 36, 26, 56, 5);
        rect(g, GOLD, 36, 98, 56, 5);
        rect(g, new Color(34, 206, 219), 51, 43, 26, 38);
        rect(g, new Color(198, 252, 240), 60, 47, 8, 30);
        rect(g, RED, 57, 34, 14, 6);
        for (int y = 88; y < 96; y += 3) line(g, IRON_LIGHT, 42, y, 86, y, 1.0F);
        rivet(g, 28, 18, 3); rivet(g, 100, 18, 3);
        rivet(g, 28, 110, 3); rivet(g, 100, 110, 3);
        g.dispose();
        textureNoise(im, 434343L, BLACK, new Color(181, 166, 133), 2600);
        return im;
    }

    private static BufferedImage orkSkin() {
        BufferedImage im = image(64, 64);
        Graphics2D g = im.createGraphics();
        rect(g, ORK_GREEN, 0, 0, 64, 64);
        // Head, neck and jaw.
        panel(g, 7, 7, 18, 17, new Color(65, 116, 43), new Color(118, 167, 66), new Color(31, 58, 27));
        rect(g, new Color(32, 44, 28), 8, 10, 16, 4);
        rect(g, new Color(237, 177, 52), 10, 13, 3, 2);
        rect(g, new Color(237, 177, 52), 18, 13, 3, 2);
        rect(g, new Color(24, 25, 20), 12, 18, 9, 2);
        rect(g, new Color(232, 222, 181), 10, 18, 3, 6);
        rect(g, new Color(232, 222, 181), 20, 18, 3, 6);
        rect(g, RED, 5, 9, 3, 12);
        rect(g, new Color(51, 86, 35), 9, 24, 14, 5);
        // Worn scrap-plate armour, rivets, leather and war paint.
        panel(g, 19, 29, 17, 18, new Color(47, 51, 49), IRON_LIGHT, BLACK);
        rect(g, RED, 21, 30, 8, 6);
        rect(g, GOLD, 23, 36, 2, 2);
        rect(g, new Color(113, 73, 40), 30, 29, 3, 16);
        panel(g, 39, 29, 14, 18, new Color(75, 118, 47), new Color(134, 168, 71), BLACK);
        rect(g, RED, 41, 30, 10, 5);
        rect(g, new Color(25, 29, 25), 41, 38, 10, 5);
        // Arms and legs.
        rect(g, new Color(82, 138, 49), 0, 31, 15, 18);
        rect(g, RED, 1, 32, 6, 8);
        rect(g, IRON, 8, 36, 6, 11);
        rect(g, new Color(84, 134, 46), 40, 48, 10, 15);
        rect(g, new Color(110, 72, 43), 21, 49, 9, 14);
        rect(g, IRON, 20, 57, 10, 5);
        rect(g, IRON, 39, 57, 11, 5);
        rect(g, GOLD, 18, 46, 18, 3);
        for (int x = 20; x < 36; x += 4) rivet(g, x, 32, 1);
        g.dispose();
        textureNoise(im, 424242L, new Color(33, 51, 28), new Color(162, 186, 98), 950);
        return im;
    }

    private static BufferedImage hormagauntSkin() {
        BufferedImage im = image(64, 64);
        Graphics2D g = im.createGraphics();
        rect(g, CHITIN, 0, 0, 64, 64);
        // Chitin plates and organic ribbing.
        for (int x = 0; x < 64; x += 8) {
            panel(g, x + 1, 1, 6, 20, new Color(42, 27, 56),
                    new Color(128, 71, 123), new Color(18, 16, 30));
            line(g, new Color(187, 102, 145), x + 2, 3, x + 6, 18, 1.2F);
        }
        rect(g, new Color(118, 59, 111), 0, 22, 64, 10);
        for (int x = 3; x < 64; x += 7) {
            line(g, new Color(37, 25, 47), x, 22, x + 1, 32, 2.0F);
        }
        panel(g, 15, 32, 34, 17, new Color(66, 36, 78), new Color(139, 77, 121), BLACK);
        for (int x = 19; x < 47; x += 5) {
            line(g, new Color(202, 105, 150), x, 34, x - 2, 46, 1.4F);
        }
        // Acid-green eyes, mandibled face and blade-like forelimbs.
        rect(g, new Color(160, 225, 102), 7, 12, 4, 3);
        rect(g, new Color(160, 225, 102), 18, 12, 4, 3);
        rect(g, new Color(23, 21, 35), 8, 13, 2, 2);
        rect(g, new Color(23, 21, 35), 19, 13, 2, 2);
        rect(g, new Color(20, 18, 31), 10, 17, 9, 3);
        rect(g, new Color(215, 187, 156), 11, 18, 2, 4);
        rect(g, new Color(215, 187, 156), 17, 18, 2, 4);
        rect(g, new Color(174, 76, 119), 0, 40, 6, 20);
        rect(g, new Color(174, 76, 119), 57, 40, 6, 20);
        line(g, new Color(212, 222, 136), 2, 43, 4, 58, 2.0F);
        line(g, new Color(212, 222, 136), 59, 43, 61, 58, 2.0F);
        // Segmented tail and dorsal spines.
        rect(g, new Color(42, 26, 57), 28, 49, 8, 13);
        for (int y = 50; y < 61; y += 3) line(g, new Color(175, 93, 150), 28, y, 36, y, 1.0F);
        g.dispose();
        textureNoise(im, 232323L, new Color(24, 17, 37), new Color(183, 121, 164), 650);
        return im;
    }

    private static BufferedImage icon() {
        BufferedImage im = image(64, 64);
        Graphics2D g = im.createGraphics();
        rect(g, new Color(9, 14, 19), 0, 0, 64, 64);
        panel(g, 4, 4, 56, 56, new Color(23, 42, 60), GOLD, BLACK);
        panel(g, 11, 10, 42, 44, BLUE, BLUE_LIGHT, BLACK);
        // Imperial skull and winged device.
        rect(g, GOLD, 18, 16, 28, 4);
        rect(g, GOLD, 24, 20, 16, 20);
        rect(g, new Color(213, 203, 177), 26, 23, 12, 12);
        rect(g, BLACK, 28, 27, 3, 3);
        rect(g, BLACK, 33, 27, 3, 3);
        rect(g, RED, 29, 34, 6, 3);
        for (int i = 0; i < 5; i++) {
            line(g, GOLD, 18, 25 + i * 3, 8 + i * 2, 23 + i * 3, 2.0F);
            line(g, GOLD, 46, 25 + i * 3, 56 - i * 2, 23 + i * 3, 2.0F);
        }
        rect(g, GOLD, 17, 45, 30, 3);
        rect(g, RED, 25, 50, 14, 3);
        g.dispose();
        textureNoise(im, 777, BLACK, new Color(208, 187, 143), 300);
        return im;
    }
}
