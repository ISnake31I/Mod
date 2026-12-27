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
        write(weaponAtlas("gauss"), items.resolve("gauss_flayer.png"));
        write(weaponAtlas("pulse"), items.resolve("tau_pulse_rifle.png"));
        write(weaponAtlas("shuriken"), items.resolve("shuriken_catapult.png"));
        write(weaponAtlas("chaos"), items.resolve("chaos_bolter.png"));
        write(weaponAtlas("venom"), items.resolve("venom_cannon.png"));
        write(ammoIcon(new Color(28, 67, 45), new Color(95, 231, 137)), items.resolve("gauss_cell.png"));
        write(ammoIcon(new Color(37, 71, 108), new Color(79, 195, 234)), items.resolve("pulse_cell.png"));
        write(ammoIcon(new Color(85, 78, 64), new Color(218, 228, 216)), items.resolve("shuriken_disc.png"));
        write(ammoIcon(new Color(70, 32, 43), new Color(179, 62, 72)), items.resolve("chaos_bolt.png"));
        write(ammoIcon(new Color(63, 39, 78), new Color(179, 224, 97)), items.resolve("venom_spike.png"));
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
        write(factionWarriorTexture("guardsman"), entities.resolve("guardsman.png"));
        write(factionWarriorTexture("chaos"), entities.resolve("chaos_marine.png"));
        write(factionWarriorTexture("necron"), entities.resolve("necron_warrior.png"));
        write(factionWarriorTexture("tau"), entities.resolve("tau_fire_warrior.png"));
        write(factionWarriorTexture("aeldari"), entities.resolve("aeldari_guardian.png"));
        write(factionWarriorTexture("tyranid"), entities.resolve("tyranid_warrior.png"));
        write(factionWarriorTexture("genestealer"), entities.resolve("genestealer.png"));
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


    /**
     * Draw the six faces of a Minecraft cuboid into its standard UV net.
     * The front face is the north (-Z) face at (u + depth, v + depth).
     */
    private static void cubeNet(Graphics2D g, int u, int v,
                                float width, float height, float depth,
                                Color base, Color highlight, Color shadow) {
        int w = Math.max(1, Math.round(width));
        int h = Math.max(1, Math.round(height));
        int d = Math.max(1, Math.round(depth));
        panel(g, u + d, v, w, d, base.brighter(), highlight, shadow);
        panel(g, u + d + w, v, w, d, base.darker(), highlight, shadow);
        panel(g, u, v + d, d, h, base.darker(), highlight, shadow);
        panel(g, u + d, v + d, w, h, base, highlight, shadow);
        panel(g, u + d + w, v + d, d, h, base.darker(), highlight, shadow);
        panel(g, u + 2 * d + w, v + d, w, h, base.darker(), highlight, shadow);
    }

    private static void facePanel(Graphics2D g, int x, int y, int w, int h,
                                  Color base, Color highlight, Color shadow) {
        panel(g, x, y, w, h, base, highlight, shadow);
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
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);

        Color base, highlight, accent;
        switch (type) {
            case "las" -> { base = new Color(54, 75, 65); highlight = new Color(151, 174, 155); accent = new Color(64, 215, 224); }
            case "bolt" -> { base = new Color(44, 47, 49); highlight = new Color(161, 157, 145); accent = new Color(170, 47, 48); }
            case "rifle" -> { base = new Color(36, 56, 76); highlight = new Color(128, 166, 194); accent = GOLD; }
            case "plasma" -> { base = new Color(31, 52, 79); highlight = new Color(123, 174, 211); accent = new Color(60, 199, 255); }
            case "melta" -> { base = new Color(66, 47, 34); highlight = new Color(177, 130, 85); accent = new Color(240, 113, 42); }
            case "heavy" -> { base = new Color(35, 39, 43); highlight = new Color(151, 160, 159); accent = new Color(202, 166, 91); }
            case "pistol" -> { base = new Color(47, 49, 51); highlight = new Color(160, 161, 155); accent = new Color(179, 48, 47); }
            case "shoota" -> { base = new Color(61, 64, 42); highlight = new Color(154, 145, 95); accent = new Color(209, 166, 66); }
            case "flesh" -> { base = new Color(71, 44, 84); highlight = new Color(166, 91, 148); accent = new Color(180, 229, 98); }
            case "gauss" -> { base = new Color(34, 57, 48); highlight = new Color(126, 158, 140); accent = new Color(71, 248, 145); }
            case "pulse" -> { base = new Color(46, 72, 104); highlight = new Color(145, 177, 208); accent = new Color(240, 151, 64); }
            case "shuriken" -> { base = new Color(60, 70, 78); highlight = new Color(179, 193, 196); accent = new Color(109, 222, 209); }
            case "chaos" -> { base = new Color(62, 34, 43); highlight = new Color(160, 92, 90); accent = new Color(204, 49, 60); }
            case "venom" -> { base = new Color(60, 42, 75); highlight = new Color(154, 103, 158); accent = new Color(185, 235, 105); }
            default -> { base = IRON; highlight = IRON_LIGHT; accent = GOLD; }
        }

        // Draw in a horizontal side-view, then angle the complete weapon for the inventory icon.
        g.translate(64, 64);
        g.rotate(-Math.PI / 4.0);
        g.scale(0.72, 0.72);
        g.translate(-64, -64);

        if (type.equals("chain")) {
            // Chainsword: long toothed cutting edge, motor housing, guard and grip.
            Polygon blade = new Polygon(
                    new int[]{29,105,117,112,103,103,94,94,84,84,74,74,64,64,54,54,44,44,34},
                    new int[]{40,40,47,53,53,58,58,63,63,68,68,73,73,78,78,83,83,88,88},19);
            g.setColor(BLACK); g.fillPolygon(blade);
            Polygon edge = new Polygon(
                    new int[]{34,103,112,105,98,98,89,89,79,79,69,69,59,59,49,49,39},
                    new int[]{43,43,48,51,51,56,56,61,61,66,66,71,71,76,76,81,81},17);
            g.setColor(new Color(135,145,145)); g.fillPolygon(edge);
            for(int i=0;i<11;i++) {
                Polygon tooth = new Polygon(
                        new int[]{44+i*5,48+i*5,52+i*5},
                        new int[]{78-i*3,88-i*3,78-i*3},3);
                g.setColor(i%2==0?new Color(226,226,210):new Color(174,179,174));
                g.fillPolygon(tooth);
            }
            panel(g,20,39,20,27,base,highlight,BLACK);
            panel(g,8,43,16,17,new Color(83,48,32),new Color(169,115,67),BLACK);
            rect(g,accent,22,41,16,4);
            rect(g,GOLD,14,57,15,3);
            for(int x=25;x<38;x+=5) rivet(g,x,47,1);
        } else if (type.equals("flesh") || type.equals("venom")) {
            // Living bio-weapon, with an asymmetrical carapace, feeding grooves and spines.
            Polygon shell = new Polygon(
                    new int[]{12,24,37,48,66,82,102,116,110,98,86,72,57,42,29,16},
                    new int[]{54,43,35,32,37,31,39,50,59,69,77,85,82,77,68,61},16);
            g.setColor(BLACK); g.fillPolygon(shell);
            Polygon core = new Polygon(
                    new int[]{17,28,40,51,67,81,102,110,100,88,73,59,44,31,21},
                    new int[]{54,46,39,37,42,37,43,51,58,67,75,77,72,65,59},15);
            g.setColor(base); g.fillPolygon(core);
            for(int i=0;i<7;i++) {
                int x=31+i*10;
                Polygon spine=new Polygon(new int[]{x,x+5,x+9},new int[]{39-(i%2)*4,23-(i%2)*3,43-(i%2)*4},3);
                g.setColor(highlight); g.fillPolygon(spine);
                g.setColor(accent); g.drawLine(x+5,28,x+5,42);
            }
            for(int i=0;i<5;i++) {
                g.setColor(accent);
                g.fillOval(35+i*12,49+(i%2)*7,7,7);
                g.setColor(new Color(229,247,193));
                g.drawOval(35+i*12,49+(i%2)*7,7,7);
            }
            panel(g,13,51,17,14,new Color(37,28,44),highlight,BLACK);
            for(int i=0;i<4;i++) line(g,accent,16+i*4,55,16+i*4,62,1.3F);
        } else if (type.equals("shuriken")) {
            // Compact Aeldari catapult with a broad disc magazine.
            panel(g,25,39,71,28,base,highlight,BLACK);
            panel(g,80,45,32,16,new Color(25,34,43),highlight,BLACK);
            panel(g,9,45,27,16,base.darker(),highlight,BLACK);
            panel(g,45,26,34,18,new Color(30,43,53),accent,BLACK);
            g.setColor(accent); g.drawOval(52,30,19,12);
            g.setColor(new Color(224,237,228)); g.drawOval(56,32,11,8);
            panel(g,57,65,24,24,base.darker(),highlight,BLACK);
            for(int i=0;i<4;i++) {
                line(g,accent,59+i*5,68,62+i*5,85,1.0F);
            }
            line(g,GOLD,29,43,100,43,1.6F);
        } else {
            // A recognisable rifle/pistol silhouette: butt, receiver, barrel, grip and magazine.
            panel(g,8,48,27,25,base.darker(),highlight,BLACK);  // buttstock
            panel(g,12,52,18,16,base,highlight,BLACK);
            rect(g,BLACK,8,70,27,4);
            panel(g,31,39,60,37,base,highlight,BLACK);          // receiver
            panel(g,82,48,34,17,base.darker(),highlight,BLACK); // barrel shroud
            panel(g,103,51,16,11,new Color(22,27,30),highlight,BLACK);
            rect(g,accent,104,53,10,2);
            rect(g,new Color(18,23,26),115,51,5,11);

            // Top rail and optical assembly.
            panel(g,45,31,31,10,new Color(21,29,35),highlight,BLACK);
            panel(g,51,23,20,11,base.darker(),highlight,BLACK);
            rect(g,accent,55,26,12,2);
            rect(g,BLACK,57,22,9,2);

            // Pistol grip / hand guard.
            panel(g,43,71,19,26,base.darker(),highlight,BLACK);
            panel(g,46,75,12,18,new Color(40,44,42),highlight,BLACK);
            rect(g,BLACK,43,94,19,4);
            // Magazine / power cell.
            panel(g,67,70,19,27,base.darker(),highlight,BLACK);
            panel(g,71,73,11,20,base,highlight,BLACK);
            rect(g,accent,72,78,9,3);
            rect(g,BLACK,68,95,17,3);
            // Trigger guard, trigger and screws.
            g.setColor(BLACK); g.drawArc(53,66,23,19,180,180);
            line(g,highlight,62,73,61,82,1.4F);
            for(int x=39;x<87;x+=12) rivet(g,x,48,1);
            // Foregrip and barrel fittings.
            panel(g,89,66,17,10,new Color(25,32,38),highlight,BLACK);
            rect(g,accent,93,68,9,2);

            if(type.equals("las")) {
                panel(g,72,42,26,17,new Color(21,44,51),accent,BLACK);
                for(int i=0;i<4;i++) {
                    rect(g,accent,76+i*5,44,2,12);
                    rect(g,new Color(202,252,245),77+i*5,45,1,9);
                }
                rect(g,highlight,109,55,3,2);
            } else if(type.equals("bolt") || type.equals("rifle") || type.equals("chaos")) {
                panel(g,79,41,30,24,new Color(34,37,39),highlight,BLACK);
                rect(g,accent,84,44,20,3);
                for(int i=0;i<5;i++) rivet(g,84+i*4,61,1);
                if(type.equals("chaos")) {
                    for(int i=0;i<4;i++) {
                        Polygon spike=new Polygon(new int[]{84+i*7,88+i*7,91+i*7},
                                new int[]{42,30,42},3);
                        g.setColor(new Color(193,165,146)); g.fillPolygon(spike);
                    }
                    rect(g,new Color(126,21,34),47,34,23,3);
                }
            } else if(type.equals("plasma")) {
                panel(g,71,39,30,29,new Color(20,42,69),accent,BLACK);
                for(int i=0;i<4;i++) {
                    rect(g,accent,75+i*6,43,3,20);
                    rect(g,new Color(202,244,255),76+i*6,44,1,16);
                }
                rect(g,accent,54,25,14,4);
            } else if(type.equals("melta")) {
                panel(g,72,40,31,27,new Color(54,32,23),accent,BLACK);
                for(int i=0;i<3;i++) {
                    rect(g,accent,77+i*8,43,4,18);
                    rect(g,new Color(255,215,145),78+i*8,44,2,14);
                }
                rect(g,new Color(28,30,29),105,49,10,14);
            } else if(type.equals("heavy")) {
                panel(g,46,25,35,18,base,highlight,BLACK);
                rect(g,accent,51,28,25,3);
                panel(g,85,43,27,9,new Color(22,27,30),highlight,BLACK);
                rect(g,BLACK,96,45,3,6);
                panel(g,67,73,24,29,base.darker(),highlight,BLACK);
            } else if(type.equals("pistol")) {
                panel(g,38,36,43,36,base,highlight,BLACK);
                panel(g,67,72,19,25,base.darker(),highlight,BLACK);
                rect(g,accent,46,41,28,3);
            } else if(type.equals("shoota")) {
                line(g,new Color(20,22,17),37,39,111,45,4.0F);
                panel(g,74,35,35,25,new Color(94,71,39),new Color(190,149,74),BLACK);
                rect(g,accent,78,39,20,3);
                rivet(g,86,55,2); rivet(g,102,55,2);
            } else if(type.equals("gauss")) {
                panel(g,71,40,31,27,new Color(22,49,42),accent,BLACK);
                for(int i=0;i<5;i++) {
                    rect(g,accent,75+i*5,44,2,18);
                    rect(g,new Color(206,255,220),76+i*5,45,1,14);
                }
                line(g,accent,49,35,83,35,2.0F);
            } else if(type.equals("pulse")) {
                panel(g,72,39,30,28,new Color(29,48,76),accent,BLACK);
                rect(g,accent,77,44,20,3);
                rect(g,new Color(255,210,143),80,53,15,3);
                panel(g,52,25,22,14,new Color(34,59,84),highlight,BLACK);
            }
        }

        // Serial marks are placed on a broad receiver plate, never across the blade.
        if (type.equals("chain")) {
            panel(g,13,54,23,7,new Color(18,23,27),highlight,BLACK);
            g.setColor(new Color(232,223,194));
            g.setFont(new Font("Dialog",Font.BOLD,6));
            g.drawString("CHAIN",16,60);
        } else if (type.equals("flesh") || type.equals("venom")) {
            panel(g,43,56,31,8,new Color(26,22,32),highlight,BLACK);
            g.setColor(new Color(232,223,194));
            g.setFont(new Font("Dialog",Font.BOLD,6));
            g.drawString("BIO",48,62);
        } else {
            panel(g,40,57,34,8,new Color(18,23,27),highlight,BLACK);
            g.setColor(new Color(232,223,194));
            g.setFont(new Font("Dialog",Font.BOLD,6));
            g.drawString("MUNITORUM",44,63);
        }
        g.dispose();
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
        panel(g, 17, 5, 30, 54, new Color(33,44,47), IRON_LIGHT, BLACK);
        panel(g, 22, 12, 20, 40, new Color(20,66,74), new Color(75,168,177), BLACK);
        rect(g,new Color(31,197,214),27,18,10,27);
        rect(g,new Color(187,247,241),29,19,3,24);
        rect(g,GOLD,22,6,20,3);
        rect(g,RED,22,51,20,4);
        for(int y=20;y<46;y+=6) line(g,new Color(13,42,48),24,y,40,y,1);
        rivet(g,19,10,1); rivet(g,45,10,1); rivet(g,19,54,1); rivet(g,45,54,1);
        g.dispose();
        return im;
    }

    private static BufferedImage boltRound() {
        BufferedImage im = image(64, 64);
        Graphics2D g = im.createGraphics();
        Polygon casing = new Polygon(new int[]{22,42,42,38,38,26,26,22},
                new int[]{17,17,48,53,58,58,53,48},8);
        g.setColor(BLACK); g.fillPolygon(casing);
        Polygon shell = new Polygon(new int[]{24,40,40,36,36,28,28,24},
                new int[]{18,18,46,51,55,55,51,46},8);
        g.setColor(new Color(113,116,105)); g.fillPolygon(shell);
        Polygon tip = new Polygon(new int[]{24,32,40},new int[]{19,5,19},3);
        g.setColor(new Color(190,144,72)); g.fillPolygon(tip);
        rect(g,RED,25,25,14,7);
        rect(g,new Color(224,220,202),27,21,3,23);
        rect(g,GOLD,25,48,14,3);
        g.dispose();
        return im;
    }

    private static BufferedImage lasBolt() {
        BufferedImage im = image(64, 64);
        Graphics2D g = im.createGraphics();
        Polygon shard = new Polygon(new int[]{32,43,39,43,32,21,25,21},
                new int[]{5,17,31,49,59,49,31,17},8);
        g.setColor(new Color(17,40,49)); g.fillPolygon(shard);
        Polygon core = new Polygon(new int[]{32,39,36,39,32,25,28,25},
                new int[]{9,19,32,47,54,47,32,19},8);
        g.setColor(new Color(36,193,213)); g.fillPolygon(core);
        rect(g,new Color(207,251,246),30,16,4,29);
        g.dispose();
        return im;
    }

    private static BufferedImage exoskeletonIcon() {
        BufferedImage im = image(64, 64);
        Graphics2D g = im.createGraphics();
        panel(g,18,6,28,49,new Color(34,60,83),BLUE_LIGHT,BLACK);
        panel(g,10,16,44,27,new Color(43,75,102),BLUE_LIGHT,BLACK);
        panel(g,23,11,18,18,new Color(25,40,55),IRON_LIGHT,BLACK);
        rect(g,new Color(8,15,21),25,17,14,6);
        rect(g,new Color(53,202,216),28,19,8,2);
        rect(g,GOLD,21,29,22,3);
        rect(g,new Color(128,35,38),27,34,10,7);
        rect(g,GOLD,29,35,6,1);
        for(int x=15;x<50;x+=7) rivet(g,x,20,1);
        rect(g,new Color(28,35,42),22,44,20,9);
        g.dispose();
        return im;
    }

    private static BufferedImage exoskeletonTexture() {
        BufferedImage im = image(128, 128);
        Graphics2D g = im.createGraphics();
        Color ceramite = new Color(46, 79, 111);
        Color blueHi = new Color(135, 174, 204);
        Color shadow = new Color(14, 23, 33);
        Color steel = new Color(74, 91, 104);
        Color steelHi = new Color(174, 190, 196);
        Color gold = new Color(207, 169, 91);
        Color red = new Color(151, 42, 43);
        Color glow = new Color(51, 205, 220);

        // UV islands use exactly the same dimensions and offsets as the model.
        cubeNet(g,0,0,8,8,8,ceramite,blueHi,shadow);          // helmet
        cubeNet(g,0,22,6,2,1,steel,steelHi,shadow);           // visor strip
        cubeNet(g,20,22,6,2,1,steel,steelHi,shadow);         // lower brow
        cubeNet(g,0,26,1,3,3,ceramite,blueHi,shadow);         // left cheek
        cubeNet(g,12,26,1,3,3,ceramite,blueHi,shadow);        // right cheek
        cubeNet(g,36,0,8,12,5,ceramite,blueHi,shadow);        // torso
        cubeNet(g,68,0,8,5,1,steel,steelHi,shadow);           // breastplate
        cubeNet(g,92,0,7,3,1,new Color(30,43,56),steelHi,shadow); // abdomen
        cubeNet(g,0,30,6,8,3,new Color(34,48,60),steelHi,shadow); // backpack
        cubeNet(g,28,30,2,2,1,new Color(15,49,59),glow,shadow);   // power core
        cubeNet(g,28,34,6,2,1,new Color(27,38,47),steelHi,shadow); // ribbed plate

        cubeNet(g,36,30,4,11,5,ceramite,blueHi,shadow);       // arm
        cubeNet(g,68,30,5,4,6,new Color(54,91,126),blueHi,shadow); // pauldron
        cubeNet(g,96,30,4,4,5,steel,steelHi,shadow);          // forearm
        cubeNet(g,0,58,4,12,5,ceramite,blueHi,shadow);        // right leg
        cubeNet(g,32,58,4,12,5,ceramite,blueHi,shadow);       // left leg
        cubeNet(g,80,86,4,6,1,steel,steelHi,shadow);          // greaves
        cubeNet(g,64,58,4,3,6,new Color(31,40,49),steelHi,shadow); // right boots
        cubeNet(g,90,58,4,3,6,new Color(31,40,49),steelHi,shadow); // left boots

        // Helmet front face: inset black visor, cyan optics and layered brow.
        facePanel(g,8,8,8,8,new Color(31,46,61),blueHi,shadow);
        rect(g,red,9,9,6,1);
        rect(g,shadow,9,11,6,3);
        rect(g,new Color(25,92,110),10,12,4,1);
        rect(g,glow,11,12,3,1);
        rect(g,gold,9,15,6,1);
        for(int x=9;x<16;x+=2) rivet(g,x,8,1);

        // Breastplate front: raised aquila, layered collar and unit markings.
        facePanel(g,69,1,7,5,new Color(45,76,105),blueHi,shadow);
        rect(g,shadow,70,2,5,1);
        rect(g,gold,70,3,5,1);
        Polygon aquila=new Polygon(
                new int[]{70,72,73,74,75,76,74,73,72},
                new int[]{4,3,4,3,4,3,5,5,5},9);
        g.setColor(new Color(228,215,179)); g.fillPolygon(aquila);
        rect(g,red,72,4,2,1);
        // Chest side plates and fasteners.
        facePanel(g,41,5,8,12,ceramite,blueHi,shadow);
        rect(g,gold,42,6,6,1);
        for(int y=8;y<16;y+=3) {
            rect(g,new Color(27,40,54),42,y,6,1);
            rect(g,new Color(83,111,132),43,y,4,1);
        }
        // Segmented abdomen.
        facePanel(g,93,1,6,3,new Color(28,39,50),steelHi,shadow);
        for(int y=2;y<4;y++) line(g,gold,94,y,98,y,0.8F);

        // Backpack exhausts and reactor hazard markings.
        facePanel(g,3,33,6,8,new Color(27,38,48),steelHi,shadow);
        for(int x=4;x<9;x+=2) {
            rect(g,shadow,x,34,1,6);
            rect(g,new Color(190,71,42),x,35,1,2);
        }
        rect(g,gold,4,41,4,1);
        facePanel(g,29,31,2,2,new Color(14,48,58),glow,shadow);
        rect(g,glow,29,31,2,1);
        rect(g,new Color(213,248,241),30,32,1,1);
        facePanel(g,29,35,6,2,new Color(28,42,54),steelHi,shadow);
        for(int x=30;x<35;x+=2) rect(g,gold,x,36,1,1);

        // Pauldrons get a chapter chevron and riveted rim.
        facePanel(g,74,36,5,4,new Color(55,94,129),blueHi,shadow);
        rect(g,red,75,37,3,2);
        rect(g,gold,75,37,3,1);
        for(int x=74;x<79;x+=2) rivet(g,x,39,1);

        // Forearm housings, hazard labels and elbow rings.
        facePanel(g,101,35,4,4,steel,steelHi,shadow);
        for(int y=36;y<39;y+=2) rect(g,gold,102,y,2,1);
        // Right and left greaves.
        facePanel(g,81,87,4,6,ceramite,blueHi,shadow);
        for(int y=88;y<93;y+=2) line(g,gold,82,y,84,y,0.9F);
        // Boots: dark rubber soles and toe caps.
        facePanel(g,70,64,4,3,new Color(34,43,51),steelHi,shadow);
        facePanel(g,96,64,4,3,new Color(34,43,51),steelHi,shadow);
        rect(g,red,71,65,2,1);
        rect(g,red,97,65,2,1);

        // Fine wear on the painted surfaces only, leaving transparent UV gutters.
        for(int i=0;i<140;i++) {
            int x = 41 + (i*17)%8;
            int y = 6 + (i*11)%11;
            if((i%3)==0) rect(g,new Color(205,205,186,95),x,y,1,1);
        }

        g.dispose();
        return im;
    }

    private static BufferedImage armourLayerOne() {
        // The 3D Astartes overlay owns all visible armour geometry.
        // Keep vanilla's single-slot chest armour layer transparent.
        return image(64, 32);
    }

    private static BufferedImage armourLayerTwo() {
        // No separate leggings are used for the integrated powered exoskeleton.
        return image(64, 32);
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
        BufferedImage im = image(128, 128);
        Graphics2D g = im.createGraphics();
        Color skin = new Color(79,137,47);
        Color skinHi = new Color(143,184,83);
        Color shadow = new Color(26,43,24);

        cubeNet(g,0,0,9,9,8,skin,skinHi,shadow);
        cubeNet(g,38,0,1.5F,3,2,skin,skinHi,shadow);
        cubeNet(g,46,0,1.5F,3,2,skin,skinHi,shadow);
        cubeNet(g,54,0,6,3,2,new Color(53,84,39),skinHi,shadow);
        cubeNet(g,78,0,1,3,1,new Color(228,220,181),new Color(255,247,216),shadow);
        cubeNet(g,85,0,1,3,1,new Color(228,220,181),new Color(255,247,216),shadow);
        cubeNet(g,92,0,4,2,3,new Color(51,57,51),IRON_LIGHT,shadow);

        cubeNet(g,0,28,11,13,6,skin,skinHi,shadow);
        cubeNet(g,38,28,12,4,7,new Color(92,65,39),new Color(156,119,70),shadow);
        cubeNet(g,80,28,7,5,1,new Color(50,54,49),IRON_LIGHT,shadow);

        cubeNet(g,0,56,5,12,5,skin,skinHi,shadow);
        cubeNet(g,24,56,5,12,5,skin,skinHi,shadow);
        cubeNet(g,48,56,6,4.5F,6,new Color(54,58,52),IRON_LIGHT,shadow);
        cubeNet(g,76,56,6,4.5F,6,new Color(54,58,52),IRON_LIGHT,shadow);
        cubeNet(g,104,56,4.5F,4,5,new Color(72,79,71),IRON_LIGHT,shadow);

        cubeNet(g,0,84,5,11,5,skin,skinHi,shadow);
        cubeNet(g,24,84,5,11,5,skin,skinHi,shadow);
        cubeNet(g,48,84,6,4.5F,6,new Color(53,57,49),IRON_LIGHT,shadow);
        cubeNet(g,76,84,6,4.5F,6,new Color(53,57,49),IRON_LIGHT,shadow);

        // Ork face: heavy brow, yellow eyes, tusks and a crooked jaw.
        facePanel(g,8,8,9,9,skin,skinHi,shadow);
        rect(g,new Color(26,39,23),8,10,9,2);
        rect(g,new Color(239,180,51),9,12,2,2);
        rect(g,new Color(239,180,51),14,12,2,2);
        rect(g,new Color(16,20,16),10,13,1,2);
        rect(g,new Color(16,20,16),15,13,1,2);
        rect(g,new Color(25,24,20),10,16,6,1);
        rect(g,new Color(234,221,183),10,16,2,4);
        rect(g,new Color(234,221,183),15,16,2,4);
        rect(g,new Color(46,83,31),11,19,4,2);
        // Scarred scrap armour and crude chest glyph.
        facePanel(g,45,35,12,4,new Color(86,61,38),new Color(171,127,72),shadow);
        rect(g,GOLD,46,36,10,1);
        // Front of the main torso: scarred hide, a crude leather harness and clan paint.
        facePanel(g,6,34,11,13,skin,skinHi,shadow);
        line(g,new Color(92,57,34),7,36,16,39,2.0F);
        line(g,new Color(92,57,34),7,40,16,43,2.0F);
        facePanel(g,8,41,7,4,new Color(66,63,43),new Color(151,133,81),shadow);
        rect(g,new Color(136,35,31),9,42,5,2);
        line(g,GOLD,10,42,12,43,1.0F);
        // Uneven rivets and scratches on the shoulder/forearm fronts.
        for(int i=0;i<4;i++) {
            rivet(g,6,63+i*2,1);
            rivet(g,30,63+i*2,1);
        }
        line(g,new Color(186,178,132),7,70,9,68,1.0F);
        line(g,new Color(186,178,132),31,71,33,68,1.0F);
        // Knee plates and mismatched boot bands on both legs.
        facePanel(g,5,89,5,4,new Color(76,75,58),IRON_LIGHT,shadow);
        facePanel(g,29,89,5,4,new Color(76,75,58),IRON_LIGHT,shadow);
        rect(g,GOLD,6,90,3,1);
        rect(g,GOLD,30,90,3,1);
        facePanel(g,81,29,7,5,new Color(50,54,49),IRON_LIGHT,shadow);
        rect(g,new Color(133,37,34),82,30,5,3);
        rect(g,GOLD,83,31,3,1);
        // Shoulder plates, arm bands and rivets.
        facePanel(g,54,62,6,5,new Color(57,60,54),IRON_LIGHT,shadow);
        facePanel(g,82,62,6,5,new Color(57,60,54),IRON_LIGHT,shadow);
        rect(g,new Color(134,35,31),55,63,4,2);
        rect(g,new Color(134,35,31),83,63,4,2);
        facePanel(g,109,61,5,4,new Color(97,72,40),new Color(183,143,69),shadow);
        for(int i=0;i<4;i++) rivet(g,110+i,62,1);
        // Greaves and boots are mismatched scavenged plates.
        facePanel(g,54,89,6,5,new Color(77,78,64),IRON_LIGHT,shadow);
        facePanel(g,82,89,6,5,new Color(77,78,64),IRON_LIGHT,shadow);
        rect(g,GOLD,55,90,4,1); rect(g,GOLD,83,90,4,1);
        g.dispose();
        return im;
    }

    private static BufferedImage hormagauntSkin() {
        BufferedImage im = image(128, 128);
        Graphics2D g = im.createGraphics();
        Color chitin = new Color(64,34,79);
        Color chitinHi = new Color(149,85,147);
        Color shadow = new Color(22,16,31);

        cubeNet(g,0,0,7,7,9,chitin,chitinHi,shadow);
        cubeNet(g,36,0,5,2.5F,6,new Color(52,29,66),chitinHi,shadow);
        cubeNet(g,64,0,2,2,3,new Color(75,38,80),chitinHi,shadow);
        cubeNet(g,64,12,2,2,2,new Color(75,38,80),chitinHi,shadow);
        cubeNet(g,74,12,2,2,2,new Color(75,38,80),chitinHi,shadow);
        cubeNet(g,0,30,8,8,12,new Color(71,39,88),chitinHi,shadow);
        cubeNet(g,44,30,9,3,9,new Color(48,27,64),chitinHi,shadow);
        cubeNet(g,84,30,6,4,7,new Color(83,43,86),chitinHi,shadow);
        cubeNet(g,0,65,3,8,3,new Color(70,36,82),chitinHi,shadow);
        cubeNet(g,16,65,3,8,3,new Color(70,36,82),chitinHi,shadow);
        cubeNet(g,32,65,2,12,2,new Color(153,81,139),new Color(213,156,190),shadow);
        cubeNet(g,44,65,2,12,2,new Color(153,81,139),new Color(213,156,190),shadow);
        cubeNet(g,0,110,1.5F,3,2,new Color(89,43,105),new Color(184,115,171),shadow);
        cubeNet(g,12,110,1.5F,4,2,new Color(89,43,105),new Color(208,141,188),shadow);
        cubeNet(g,24,110,1.5F,3,2,new Color(89,43,105),new Color(184,115,171),shadow);
        cubeNet(g,58,65,4,9,4,new Color(82,42,91),chitinHi,shadow);
        cubeNet(g,78,65,4,9,4,new Color(82,42,91),chitinHi,shadow);
        cubeNet(g,0,88,5,3,6,new Color(69,35,83),chitinHi,shadow);
        cubeNet(g,25,88,5,3,6,new Color(69,35,83),chitinHi,shadow);
        cubeNet(g,50,88,3,3,11,new Color(45,26,59),chitinHi,shadow);
        cubeNet(g,82,88,2,2,5,new Color(51,27,66),chitinHi,shadow);

        // Face and sensory pits.
        facePanel(g,9,9,7,7,new Color(72,39,83),chitinHi,shadow);
        rect(g,new Color(163,232,100),10,11,2,2);
        rect(g,new Color(163,232,100),14,11,2,2);
        rect(g,new Color(13,20,24),11,12,1,1);
        rect(g,new Color(13,20,24),15,12,1,1);
        rect(g,new Color(18,16,29),11,14,4,1);
        rect(g,new Color(224,206,173),11,15,1,2);
        rect(g,new Color(224,206,173),15,15,1,2);

        // Segmented carapace plates, glossy ridges and vent-like grooves.
        facePanel(g,12,42,8,8,new Color(50,27,65),chitinHi,shadow);
        for(int i=0;i<6;i++) {
            line(g,new Color(190,109,170),57+i,43,57+i,49,1.0F);
        }
        facePanel(g,53,39,9,3,new Color(43,24,58),chitinHi,shadow);
        for(int i=0;i<5;i++) rect(g,new Color(177,92,158),54+i*2,34,1,1);
        facePanel(g,91,37,6,4,new Color(93,44,94),chitinHi,shadow);
        for(int i=0;i<4;i++) line(g,new Color(205,128,175),92+i,38,92+i,40,1.0F);

        // Scythe blades have pale cutting edges and dark central grooves.
        facePanel(g,3,68,3,8,new Color(95,47,105),new Color(197,119,167),shadow);
        facePanel(g,19,68,3,8,new Color(95,47,105),new Color(197,119,167),shadow);
        facePanel(g,34,67,2,12,new Color(103,48,106),new Color(218,202,165),shadow);
        facePanel(g,46,67,2,12,new Color(103,48,106),new Color(218,202,165),shadow);
        line(g,new Color(231,223,191),35,69,35,78,1.0F);
        line(g,new Color(231,223,191),47,69,47,78,1.0F);
        // Tail segments and hind claws.
        facePanel(g,62,69,4,9,new Color(69,35,83),chitinHi,shadow);
        facePanel(g,82,69,4,9,new Color(69,35,83),chitinHi,shadow);
        facePanel(g,6,94,5,3,new Color(69,35,83),chitinHi,shadow);
        facePanel(g,31,94,5,3,new Color(69,35,83),chitinHi,shadow);
        facePanel(g,61,99,3,3,new Color(51,29,65),chitinHi,shadow);
        facePanel(g,87,93,2,2,new Color(51,29,65),chitinHi,shadow);
        for(int i=0;i<3;i++) line(g,new Color(165,88,150),61,100+i,63,100+i,1.0F);
        line(g,new Color(231,223,191),3,70,3,75,1.0F);
        line(g,new Color(231,223,191),19,70,19,75,1.0F);
        g.dispose();
        return im;
    }

    private static BufferedImage factionWarriorTexture(String faction) {
        BufferedImage im = image(128, 128);
        Graphics2D g = im.createGraphics();
        Color armour, highlight, accent, shadow, skin;
        switch (faction) {
            case "chaos" -> { armour=new Color(58,29,39); highlight=new Color(151,86,79); accent=new Color(191,50,53); shadow=new Color(20,12,17); skin=new Color(116,73,67); }
            case "necron" -> { armour=new Color(72,87,81); highlight=new Color(159,171,153); accent=new Color(70,239,147); shadow=new Color(17,26,25); skin=new Color(59,89,79); }
            case "tau" -> { armour=new Color(49,83,125); highlight=new Color(136,171,202); accent=new Color(226,133,61); shadow=new Color(16,28,43); skin=new Color(77,102,126); }
            case "aeldari" -> { armour=new Color(65,91,99); highlight=new Color(164,195,191); accent=new Color(82,211,197); shadow=new Color(21,33,40); skin=new Color(152,165,161); }
            case "tyranid" -> { armour=new Color(69,43,83); highlight=new Color(157,93,144); accent=new Color(177,225,96); shadow=new Color(22,16,31); skin=new Color(112,70,105); }
            case "genestealer" -> { armour=new Color(65,37,85); highlight=new Color(151,83,158); accent=new Color(173,223,105); shadow=new Color(23,15,34); skin=new Color(105,62,132); }
            default -> { armour=new Color(68,78,59); highlight=new Color(148,151,108); accent=new Color(177,145,86); shadow=new Color(24,30,24); skin=new Color(180,137,100); }
        }

        cubeNet(g,0,0,7,8,7,skin,highlight,shadow);
        cubeNet(g,32,0,8,11,5,armour,highlight,shadow);
        cubeNet(g,62,0,4,10,4,armour.darker(),highlight,shadow);
        cubeNet(g,82,0,4,10,4,armour.darker(),highlight,shadow);
        cubeNet(g,42,32,5,4,5,armour,highlight,shadow);
        cubeNet(g,66,32,5,4,5,armour,highlight,shadow);
        cubeNet(g,0,56,4.4F,10,4.4F,armour.darker(),highlight,shadow);
        cubeNet(g,20,56,4.4F,10,4.4F,armour.darker(),highlight,shadow);
        cubeNet(g,88,32,6,7,1,armour.brighter(),highlight,shadow);

        // Helmet/face: faction-specific lenses and distinctive brow markings.
        facePanel(g,7,7,7,8,skin,highlight,shadow);
        rect(g,shadow,7,9,7,2);
        rect(g,accent,8,11,2,2);
        rect(g,accent,12,11,2,2);
        if(faction.equals("necron")) {
            rect(g,new Color(53,255,137),8,12,2,1);
            rect(g,new Color(53,255,137),12,12,2,1);
        }
        if(faction.equals("tyranid") || faction.equals("genestealer")) {
            rect(g,new Color(15,18,26),8,14,6,1);
            rect(g,new Color(226,203,174),8,15,1,2);
            rect(g,new Color(226,203,174),13,15,1,2);
        }

        // Chest plate, belt and faction insignia.
        facePanel(g,37,5,8,11,armour,highlight,shadow);
        rect(g,accent,39,7,4,2);
        rect(g,new Color(12,18,22),38,11,6,1);
        if(faction.equals("chaos")) {
            Polygon star = new Polygon(new int[]{40,42,44,42,40,38},new int[]{8,10,12,14,12,10},6);
            g.setColor(new Color(212,177,128)); g.fillPolygon(star);
        } else if(faction.equals("necron")) {
            rect(g,accent,40,8,2,6); rect(g,new Color(32,99,69),38,10,6,2);
        } else if(faction.equals("tau")) {
            line(g,accent,39,8,44,14,2.0F); line(g,accent,44,8,39,14,2.0F);
        } else if(faction.equals("aeldari")) {
            g.setColor(accent); g.drawOval(39,8,5,6);
        } else if(faction.equals("tyranid") || faction.equals("genestealer")) {
            for(int i=0;i<3;i++) line(g,accent,39+i*2,8,41+i*2,14,1.0F);
        } else {
            rect(g,new Color(216,202,165),40,8,2,6);
            line(g,GOLD,38,10,46,10,1.0F);
        }

        // Shoulder heraldry and forearm details.
        facePanel(g,47,37,5,4,armour,highlight,shadow);
        facePanel(g,71,37,5,4,armour,highlight,shadow);
        for(int i=0;i<4;i++) {
            rect(g,accent,48+i%2,38+i/2,1,1);
            rect(g,accent,72+i%2,38+i/2,1,1);
        }
        facePanel(g,5,60,4,10,armour.darker(),highlight,shadow);
        facePanel(g,25,60,4,10,armour.darker(),highlight,shadow);
        for(int y=62;y<69;y+=2) {
            line(g,accent,6,y,8,y,1.0F);
            line(g,accent,26,y,28,y,1.0F);
        }
        // Chest inset and unit serial marks.
        facePanel(g,89,33,6,7,armour,highlight,shadow);
        rect(g,accent,90,35,4,1);
        rect(g,shadow,90,38,4,1);
        g.dispose();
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
