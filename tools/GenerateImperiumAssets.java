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
        write(weaponSprite("las"),items.resolve("lasgun.png"));write(weaponSprite("bolter"),items.resolve("boltgun.png"));
        write(weaponSprite("rifle"),items.resolve("bolt_rifle.png"));write(weaponSprite("chain"),items.resolve("chainsword.png"));
        write(weaponSprite("plasma"),items.resolve("plasma_gun.png"));write(weaponSprite("melta"),items.resolve("melta_gun.png"));
        write(weaponSprite("heavy"),items.resolve("heavy_bolter.png"));write(weaponSprite("pistol"),items.resolve("bolt_pistol.png"));
        write(weaponSprite("shoota"),items.resolve("ork_shoota.png"));write(weaponSprite("flesh"),items.resolve("tyranid_fleshborer.png"));
        write(weaponSprite("gauss"),items.resolve("gauss_flayer.png"));write(weaponSprite("pulse"),items.resolve("tau_pulse_rifle.png"));
        write(weaponSprite("shuriken"),items.resolve("shuriken_catapult.png"));write(weaponSprite("chaos"),items.resolve("chaos_bolter.png"));
        write(weaponSprite("venom"),items.resolve("venom_cannon.png"));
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
        for(String id:new String[]{"plasteel_panel","imperial_bastion","aquila_shrine","manufactorum","ork_scrap_wall","waaagh_banner","chaos_altar","necron_obelisk","tau_shield_pylon","aeldari_waystone","tyranid_biomass_node","rhino_hull","leman_russ_hull","ork_trukk_hull","dreadnought_hull","titan_hull"})write(structureBlockTexture(id),blocks.resolve(id+".png"));
        write(orkSkin(), entities.resolve("ork_boy.png"));
        write(hormagauntSkin(), entities.resolve("hormagaunt.png"));
        write(factionWarriorTexture("guardsman"), entities.resolve("guardsman.png"));
        write(factionWarriorTexture("chaos"), entities.resolve("chaos_marine.png"));
        write(factionWarriorTexture("necron"), entities.resolve("necron_warrior.png"));
        write(factionWarriorTexture("tau"), entities.resolve("tau_fire_warrior.png"));
        write(factionWarriorTexture("aeldari"), entities.resolve("aeldari_guardian.png"));
        write(factionWarriorTexture("tyranid"), entities.resolve("tyranid_warrior.png"));
        write(factionWarriorTexture("genestealer"), entities.resolve("genestealer.png"));
        write(factionWarriorTexture("astartes"),entities.resolve("astartes_intercessor.png"));
        write(factionWarriorTexture("sister"),entities.resolve("battle_sister.png"));
        write(factionWarriorTexture("custodian"),entities.resolve("custodian_guard.png"));
        write(factionWarriorTexture("ork_nob"),entities.resolve("ork_nob.png"));
        write(factionWarriorTexture("gretchin"),entities.resolve("gretchin.png"));
        write(factionWarriorTexture("termagant"),entities.resolve("termagant.png"));
        write(factionWarriorTexture("immortal"),entities.resolve("necron_immortal.png"));
        write(factionWarriorTexture("crisis"),entities.resolve("tau_crisis_suit.png"));
        write(factionWarriorTexture("drukhari"),entities.resolve("drukhari_warrior.png"));
        write(factionWarriorTexture("cultist"),entities.resolve("chaos_cultist.png"));
        write(exoskeletonTexture(), entities.resolve("astartes_exoskeleton.png"));
        write(armourLayerOne(), armour.resolve("power_armor_layer_1.png"));
        write(armourLayerTwo(), armour.resolve("power_armor_layer_2.png"));
        write(icon(), assets.resolve("icon.png"));
        System.out.println("Generated flat 2D weapon sprites, faction construction textures and unit skins.");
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



 private static BufferedImage weaponSprite(String type){
  BufferedImage im=image(128,128);Graphics2D g=im.createGraphics();g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_OFF);Color base,hi,accent,shadow=BLACK;
  switch(type){
   case "las"->{base=new Color(59,73,74);hi=new Color(169,181,163);accent=new Color(205,161,83);}
   case "bolter","rifle","pistol","heavy"->{base=new Color(47,54,59);hi=new Color(160,164,157);accent=new Color(157,46,41);}
   case "chain"->{base=new Color(70,50,37);hi=new Color(184,148,94);accent=new Color(223,217,192);}
   case "plasma"->{base=new Color(42,57,72);hi=new Color(134,170,192);accent=new Color(77,213,255);}
   case "melta"->{base=new Color(69,54,42);hi=new Color(190,143,93);accent=new Color(250,145,51);}
   case "shoota"->{base=new Color(62,67,44);hi=new Color(159,146,91);accent=new Color(218,169,51);}
   case "flesh","venom"->{base=new Color(75,45,84);hi=new Color(174,100,160);accent=new Color(183,238,106);}
   case "gauss"->{base=new Color(33,56,47);hi=new Color(129,175,145);accent=new Color(80,255,150);}
   case "pulse"->{base=new Color(46,72,103);hi=new Color(147,184,212);accent=new Color(247,163,70);}
   case "shuriken"->{base=new Color(72,86,92);hi=new Color(200,215,213);accent=new Color(105,229,217);}
   case "chaos"->{base=new Color(65,31,40);hi=new Color(163,91,84);accent=new Color(214,49,56);}
   default->{base=IRON;hi=IRON_LIGHT;accent=GOLD;}
  }
  if(type.equals("chain")){Polygon b=new Polygon(new int[]{20,101,120,112,31},new int[]{39,31,38,50,57},5);g.setColor(shadow);g.fillPolygon(b);Polygon f=new Polygon(new int[]{24,100,114,108,32},new int[]{39,34,39,47,52},5);g.setColor(new Color(126,137,137));g.fillPolygon(f);line(g,new Color(231,231,214),30,39,104,35,2);for(int i=0;i<17;i++){int x=31+i*4;Polygon t=new Polygon(new int[]{x,x+3,x+4},new int[]{51,61,50},3);g.setColor(i%2==0?new Color(238,237,221):new Color(168,179,177));g.fillPolygon(t);}panel(g,12,51,43,16,new Color(77,51,33),hi,shadow);panel(g,28,64,16,26,new Color(49,47,43),hi,shadow);rect(g,accent,18,54,25,3);rivet(g,18,52,2);rivet(g,51,65,2);}
  else if(type.equals("flesh")||type.equals("venom")){Polygon b=new Polygon(new int[]{12,26,42,66,91,115,121,103,73,42,23},new int[]{57,42,40,29,39,34,51,65,70,69,67},11);g.setColor(shadow);g.fillPolygon(b);Polygon f=new Polygon(new int[]{18,30,45,68,93,112,115,101,74,43,27},new int[]{54,44,43,34,44,40,52,61,66,65,64},11);g.setColor(base);g.fillPolygon(f);line(g,hi,34,47,103,44,4);for(int i=0;i<7;i++){Polygon t=new Polygon(new int[]{44+i*9,49+i*9,54+i*9},new int[]{42,23+(i%2)*5,42},3);g.setColor(accent);g.fillPolygon(t);}g.setColor(shadow);g.fillOval(85,47,26,18);g.setColor(accent);g.fillOval(92,51,12,10);panel(g,26,63,29,14,base.darker(),hi,shadow);}
  else{Polygon stock=new Polygon(new int[]{7,31,39,37,28,10},new int[]{45,42,48,64,68,61},6);g.setColor(shadow);g.fillPolygon(stock);panel(g,10,46,27,17,base.darker(),hi,shadow);panel(g,29,36,63,31,base,hi,shadow);panel(g,45,62,17,27,base.darker(),hi,shadow);panel(g,68,61,17,25,base.darker(),hi,shadow);panel(g,81,43,35,14,base.darker(),hi,shadow);rect(g,shadow,112,40,13,20);rect(g,hi,114,43,7,3);rect(g,hi,33,39,44,2);rect(g,shadow,36,58,47,3);rect(g,shadow,43,29,43,8);rect(g,hi,45,30,39,2);rect(g,shadow,51,24,7,9);rect(g,base,53,22,3,7);rect(g,shadow,91,38,8,5);rect(g,accent,93,39,4,2);for(int i=0;i<5;i++)rect(g,shadow,59+i*5,44,2,7);for(int i=0;i<4;i++)rivet(g,34+i*12,63,2);rect(g,accent,38,47,12,3);
   if(type.equals("plasma"))for(int i=0;i<4;i++){g.setColor(shadow);g.fillOval(65+i*10,34,12,12);g.setColor(accent);g.drawOval(65+i*10,34,12,12);rect(g,new Color(208,248,255),69+i*10,37,4,2);}
   if(type.equals("melta")){panel(g,91,33,27,29,new Color(75,51,37),hi,shadow);for(int i=0;i<4;i++){rect(g,accent,95+i*5,36,2,22);rect(g,new Color(255,218,148),96+i*5,38,1,16);}}
   if(type.equals("heavy")){rect(g,shadow,86,35,35,7);rect(g,hi,90,35,29,2);rect(g,shadow,86,55,35,7);rect(g,hi,90,55,29,2);}
   if(type.equals("pistol")){rect(g,shadow,78,43,28,7);rect(g,hi,82,43,22,2);}
   if(type.equals("shoota")){Polygon c=new Polygon(new int[]{77,91,119,124,111,86},new int[]{43,35,40,54,59,55},6);g.setColor(new Color(28,31,24));g.fillPolygon(c);line(g,new Color(203,182,117),87,42,119,45,2);rect(g,new Color(174,46,32),28,39,17,9);}
   if(type.equals("gauss")){rect(g,shadow,82,44,37,8);rect(g,accent,85,46,31,2);for(int i=0;i<5;i++)rect(g,new Color(164,255,194),88+i*6,49,2,1);}
   if(type.equals("pulse")){panel(g,84,38,35,20,new Color(31,53,81),hi,shadow);rect(g,accent,89,42,24,3);}
   if(type.equals("shuriken")){panel(g,75,35,38,25,new Color(61,77,87),hi,shadow);g.setColor(accent);g.drawOval(84,39,17,14);g.drawOval(90,42,8,8);}
   if(type.equals("chaos"))for(int i=0;i<5;i++){Polygon t=new Polygon(new int[]{43+i*9,48+i*9,52+i*9},new int[]{36,20+(i%2)*5,36},3);g.setColor(accent);g.fillPolygon(t);}
   rect(g,shadow,64,69,21,5);rect(g,hi,67,71,14,2);g.setColor(shadow);g.drawArc(43,58,22,20,190,160);
  }
  rect(g,accent,25,84,25,3);rect(g,shadow,25,89,31,2);g.dispose();return im;
 }
 private static BufferedImage structureBlockTexture(String id){
  BufferedImage im=image(16,16);Graphics2D g=im.createGraphics();Color base,hi,accent;
  switch(id){case "aquila_shrine"->{base=new Color(119,103,78);hi=new Color(211,190,143);accent=GOLD;}case "manufactorum"->{base=new Color(49,56,60);hi=new Color(144,153,151);accent=GOLD;}case "ork_scrap_wall","ork_trukk_hull"->{base=new Color(64,68,44);hi=new Color(150,139,86);accent=RED;}case "waaagh_banner"->{base=new Color(49,85,35);hi=new Color(142,164,79);accent=GOLD;}case "chaos_altar"->{base=new Color(63,35,43);hi=new Color(151,89,81);accent=RED;}case "necron_obelisk"->{base=new Color(42,60,53);hi=new Color(128,164,143);accent=new Color(70,248,149);}case "tau_shield_pylon"->{base=new Color(53,79,107);hi=new Color(146,179,202);accent=new Color(232,144,65);}case "aeldari_waystone"->{base=new Color(70,83,91);hi=new Color(175,202,199);accent=new Color(101,226,215);}case "tyranid_biomass_node"->{base=new Color(70,43,80);hi=new Color(156,92,144);accent=new Color(180,232,103);}case "titan_hull","dreadnought_hull","leman_russ_hull","rhino_hull"->{base=new Color(44,53,59);hi=new Color(136,150,155);accent=RED;}default->{base=new Color(54,61,65);hi=new Color(139,150,151);accent=GOLD;}}
  rect(g,base.darker(),0,0,16,16);panel(g,1,1,14,14,base,hi,base.darker());line(g,accent,2,3,13,3,1);line(g,base.darker(),2,12,13,12,1);
  if(id.equals("necron_obelisk")||id.equals("aeldari_waystone")||id.equals("tau_shield_pylon")){rect(g,accent,7,5,2,6);rect(g,hi,6,7,4,2);}else if(id.equals("waaagh_banner")||id.equals("ork_scrap_wall")){line(g,accent,3,6,12,10,2);line(g,hi,3,10,12,6,1);}else if(id.equals("chaos_altar")){for(int i=0;i<3;i++)rect(g,accent,4+i*4,5,2,5);}else{rect(g,accent,6,6,4,4);rect(g,hi,7,7,2,2);}
  g.dispose();return im;
 }

    private static void atlasTile(Graphics2D g, int index, Color base,
                                   Color highlight, Color accent, String type) {
        int x = (index % 8) * 16;
        int y = (index / 8) * 16;
        rect(g, BLACK, x, y, 16, 16);
        panel(g, x + 1, y + 1, 14, 14, base, highlight, BLACK);

        if (type.equals("chain")) {
            if (index <= 3) {
                rect(g, new Color(49, 56, 61), x + 2, y + 3, 12, 10);
                rect(g, new Color(164, 174, 174), x + 2, y + 3, 12, 2);
                for (int i = 0; i < 4; i++) {
                    int tx = x + 3 + i * 3;
                    Polygon tooth = new Polygon(
                            new int[]{tx, tx + 2, tx + 3},
                            new int[]{y + 5, y + 11, y + 6}, 3);
                    g.setColor(i % 2 == 0 ? new Color(235, 234, 218) : new Color(188, 195, 190));
                    g.fillPolygon(tooth);
                }
                line(g, new Color(25, 30, 34), x + 2, y + 12, x + 13, y + 12, 1.0F);
            } else if (index == 4 || index == 7) {
                panel(g, x + 3, y + 2, 10, 12, new Color(72, 43, 30),
                        new Color(171, 120, 71), BLACK);
                for (int yy = y + 4; yy < y + 13; yy += 3)
                    line(g, new Color(33, 25, 22), x + 4, yy, x + 12, yy, 1.2F);
                rivet(g, x + 5, y + 4, 1);
                rivet(g, x + 11, y + 12, 1);
            } else {
                panel(g, x + 2, y + 2, 12, 12, base.darker(), highlight, BLACK);
                rect(g, accent, x + 3, y + 4, 10, 2);
                for (int i = 0; i < 3; i++) rivet(g, x + 4 + i * 4, y + 11, 1);
            }
            return;
        }

        if (type.equals("flesh") || type.equals("venom")) {
            g.setColor(base.darker());
            g.fillOval(x + 2, y + 2, 12, 12);
            g.setColor(base);
            g.fillOval(x + 3, y + 3, 10, 10);
            for (int i = 0; i < 4; i++)
                line(g, highlight, x + 4 + i * 2, y + 4, x + 5 + i * 2, y + 12, 1.0F);
            g.setColor(accent);
            g.fillOval(x + 6, y + 6, 4, 4);
            g.setColor(new Color(226, 250, 192));
            g.drawOval(x + 6, y + 6, 4, 4);
            return;
        }

        switch (index) {
            case 0 -> {
                panel(g, x + 2, y + 3, 12, 10, base.brighter(), highlight, BLACK);
                rect(g, accent, x + 3, y + 5, 10, 2);
                rect(g, new Color(17, 22, 25), x + 3, y + 9, 10, 2);
                rivet(g, x + 4, y + 4, 1);
                rivet(g, x + 12, y + 12, 1);
            }
            case 1 -> {
                rect(g, new Color(19, 23, 27), x + 2, y + 6, 12, 4);
                rect(g, highlight, x + 2, y + 5, 12, 2);
                rect(g, base, x + 3, y + 7, 10, 2);
                for (int i = 0; i < 4; i++)
                    line(g, BLACK, x + 4 + i * 2, y + 6, x + 4 + i * 2, y + 10, 1.0F);
            }
            case 2 -> {
                panel(g, x + 2, y + 2, 12, 12, new Color(20, 25, 29), highlight, BLACK);
                g.setColor(accent); g.drawOval(x + 4, y + 4, 8, 8);
                g.setColor(new Color(10, 14, 18)); g.fillOval(x + 6, y + 6, 4, 4);
                rect(g, highlight, x + 7, y + 2, 2, 2);
            }
            case 3 -> {
                panel(g, x + 2, y + 2, 12, 12, base.darker(), highlight, BLACK);
                for (int yy = y + 4; yy < y + 13; yy += 3)
                    line(g, new Color(18, 22, 24), x + 3, yy, x + 13, yy, 1.4F);
                rect(g, accent, x + 4, y + 3, 8, 1);
            }
            case 4 -> {
                panel(g, x + 2, y + 2, 12, 12, new Color(19, 31, 40), highlight, BLACK);
                rect(g, accent, x + 4, y + 4, 8, 3);
                rect(g, new Color(205, 244, 246), x + 5, y + 5, 5, 1);
                for (int yy = y + 9; yy < y + 13; yy += 2)
                    rect(g, highlight, x + 4, yy, 8, 1);
            }
            case 5 -> {
                panel(g, x + 3, y + 1, 10, 14, base.darker(), highlight, BLACK);
                rect(g, accent, x + 4, y + 4, 8, 2);
                for (int yy = y + 7; yy < y + 13; yy += 2)
                    line(g, new Color(16, 20, 22), x + 4, yy, x + 12, yy, 1.0F);
                rect(g, GOLD, x + 5, y + 13, 6, 1);
            }
            case 6 -> {
                panel(g, x + 4, y + 1, 8, 14, new Color(35, 40, 41), highlight, BLACK);
                for (int yy = y + 4; yy < y + 13; yy += 3)
                    line(g, BLACK, x + 5, yy, x + 11, yy, 1.3F);
                g.setColor(highlight); g.drawArc(x + 2, y + 6, 12, 9, 180, 180);
            }
            case 7 -> {
                panel(g, x + 2, y + 2, 12, 12, base, highlight, BLACK);
                rect(g, accent, x + 3, y + 3, 10, 2);
                for (int i = 0; i < 3; i++) rivet(g, x + 4 + i * 4, y + 11, 1);
            }
            default -> {
                panel(g, x + 2, y + 2, 12, 12, base, highlight, BLACK);
                if (type.equals("plasma")) {
                    for (int i = 0; i < 4; i++) {
                        rect(g, accent, x + 3 + i * 3, y + 4, 2, 8);
                        rect(g, new Color(209, 246, 255), x + 3 + i * 3, y + 5, 1, 5);
                    }
                } else if (type.equals("melta")) {
                    for (int i = 0; i < 3; i++) {
                        rect(g, accent, x + 4 + i * 4, y + 3, 2, 10);
                        rect(g, new Color(255, 211, 135), x + 5 + i * 4, y + 4, 1, 8);
                    }
                } else if (type.equals("gauss")) {
                    for (int i = 0; i < 4; i++) {
                        rect(g, accent, x + 3 + i * 3, y + 3, 2, 10);
                        rect(g, new Color(203, 255, 220), x + 4 + i * 3, y + 4, 1, 7);
                    }
                } else if (type.equals("pulse")) {
                    rect(g, accent, x + 3, y + 4, 10, 2);
                    rect(g, new Color(252, 216, 152), x + 4, y + 9, 8, 2);
                } else if (type.equals("shuriken")) {
                    g.setColor(accent); g.drawOval(x + 3, y + 4, 10, 8);
                    g.setColor(new Color(234, 243, 235)); g.drawOval(x + 5, y + 5, 6, 6);
                } else if (type.equals("chaos")) {
                    Polygon rune = new Polygon(
                            new int[]{x + 8, x + 12, x + 8, x + 4},
                            new int[]{y + 2, y + 8, y + 14, y + 8}, 4);
                    g.setColor(new Color(209, 176, 151)); g.fillPolygon(rune);
                    rect(g, accent, x + 4, y + 7, 8, 2);
                } else if (type.equals("shoota")) {
                    for (int yy = y + 4; yy < y + 13; yy += 3)
                        line(g, new Color(31, 34, 24), x + 3, yy, x + 13, yy, 2.0F);
                    rect(g, accent, x + 4, y + 3, 8, 2);
                } else {
                    rect(g, accent, x + 3, y + 4, 10, 2);
                    for (int i = 0; i < 3; i++) rivet(g, x + 4 + i * 4, y + 12, 1);
                }
            }
        }
    }

    private static BufferedImage weaponAtlas(String type) {
        BufferedImage im = image(128, 32);
        Graphics2D g = im.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);

        Color base, highlight, accent;
        switch (type) {
            case "las" -> { base = new Color(54, 75, 65); highlight = new Color(151, 174, 155); accent = new Color(64, 215, 224); }
            case "bolt" -> { base = new Color(44, 47, 49); highlight = new Color(161, 157, 145); accent = new Color(170, 47, 48); }
            case "rifle" -> { base = new Color(36, 56, 76); highlight = new Color(128, 166, 194); accent = GOLD; }
            case "chain" -> { base = new Color(45, 50, 53); highlight = new Color(180, 190, 188); accent = new Color(192, 52, 48); }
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

        for (int index = 0; index < 16; index++) {
            atlasTile(g, index, base, highlight, accent, type);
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
            case "astartes" -> { armour=new Color(48,65,79); highlight=new Color(145,163,173); accent=new Color(197,160,91); shadow=new Color(18,26,34); skin=new Color(124,143,150); }
            case "sister" -> { armour=new Color(92,36,47); highlight=new Color(184,147,129); accent=new Color(211,194,163); shadow=new Color(30,18,24); skin=new Color(190,148,116); }
            case "custodian" -> { armour=new Color(153,111,42); highlight=new Color(237,201,112); accent=new Color(71,45,37); shadow=new Color(33,25,18); skin=new Color(163,137,105); }
            case "ork_nob" -> { armour=new Color(67,100,43); highlight=new Color(159,157,99); accent=new Color(173,56,35); shadow=new Color(23,31,20); skin=new Color(89,145,54); }
            case "gretchin" -> { armour=new Color(82,96,55); highlight=new Color(149,139,92); accent=new Color(126,65,41); shadow=new Color(26,32,21); skin=new Color(128,167,82); }
            case "termagant" -> { armour=new Color(68,43,89); highlight=new Color(147,93,159); accent=new Color(181,224,105); shadow=new Color(21,16,33); skin=new Color(112,72,131); }
            case "immortal" -> { armour=new Color(84,101,93); highlight=new Color(179,194,173); accent=new Color(57,245,143); shadow=new Color(18,26,24); skin=new Color(63,87,75); }
            case "crisis" -> { armour=new Color(52,86,127); highlight=new Color(153,185,208); accent=new Color(236,144,63); shadow=new Color(18,31,49); skin=new Color(81,108,136); }
            case "drukhari" -> { armour=new Color(53,38,72); highlight=new Color(143,111,166); accent=new Color(73,202,193); shadow=new Color(19,15,29); skin=new Color(157,112,160); }
            case "cultist" -> { armour=new Color(66,39,39); highlight=new Color(145,92,76); accent=new Color(190,55,49); shadow=new Color(27,16,18); skin=new Color(132,91,78); }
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
