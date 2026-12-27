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
import java.io.ByteArrayInputStream;
import java.util.Base64;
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
        writeWeaponSpriteAtlas(items);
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
        for(String id:new String[]{"imperial_bastion_kit","manufactorum_kit","ork_fort_kit","chaos_altar_kit","necron_obelisk_kit","tau_shield_generator_kit","aeldari_waystone_kit","tyranid_biomass_nest_kit","vox_relay_kit"})
            write(structureKitIcon(id),items.resolve(id+".png"));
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


    private static final String WEAPON_SPRITES_B64 = "iVBORw0KGgoAAAANSUhEUgAAAUAAAADACAMAAABCiUr0AAAAvVBMVEXJsINrq4ejeVNreGqMXDlrWFBYVFM4UUhtPixSPDdFQ0NFNzU7PDw5NDUzNDMlNzZiJyFAJyc0LCs0IiUrKzErKicqIiQkJickISUgISQZIiUfHSMgHBwaHCBYERM5EBMoFxsoDBIbGR8cGBgdExYcChEXFx4VFBwWFRYUExUUERgUEREUCg8PEhYPDxMODhMODRELDBANChENCgsJCgsICAsIBwoKBQkFBQoFBQUDAgYDAgIJAAQAAAQAAABiS/yTAAAAP3RSTlP///////////////////////////////////////////////////////////////////////////////////+jJJOaAABFuUlEQVR42u19CWOiytat7UBkTIBikiIiIPM8CZj4//+Vbxcm6aS7z+nuc88993v3pqKJGkVYtYe1q4rF4vrZ/qW2+O86nMvlV951Pv/a+/7nAGxyxwrDn78tdA3T/QTwB/YnrFbMZPzkXU65YqhV/wngDwDUGUQJfWf96btcgTHRqo8+AfyuPVuCj5gwiMKmacqm67um6/qP8c4sAwYFGjc6nwB+16YQ+Y6DuGYc+37sATzSqrx8h19zDrUgM1GPPwH8PjucCWyA2dnVEEIcr/ICx3NUNDZ9D0bZpPiEuAngrcNG+wTw29aFDPJNE0yQQVVeVO0wTNM49HELRliWURTlxcBQAC2ivuRVlLfd+Ang9RqCyU2Yi6Iz92XDcAyk2BXjI0EQOA5uHMNx1FszqBW8g6EWySnKo9BF/38CePk7N5aEroM1LQxHbsVzYH6AF2cKBKaXBg8Bx/kPYpAmMAitcldAwt/AZv4jAGqM8DdmDn4FzQhXTMRRWpzFgcWhMgpMx/dNyzHhHkZx6DuG6fuRqZSVL5gO1+lgiasvl/+bAJJADomw/XH/hsyK+dtssKcW4JROuFpRYFoaxEBf5ww/DIPAh5TsW5oGGFqOZVp+COgGJjwNNL7nwdO/LM7/hwBsQzca5mSIKfAeuK343HD9ZPy2XgAH+9sAHKgNJzX5asXxeSuYpgFAFUFURkkYhlGSN0ZQDZkVJUmYQPNcKOP8QOdaBux28X8JwDOiOMokwAwMj0ykA4+gEMWYFG8gI3lBbExCEwUI/W0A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";
    private static void writeWeaponSpriteAtlas(Path items) throws Exception {
        BufferedImage atlas=ImageIO.read(new ByteArrayInputStream(Base64.getDecoder().decode(WEAPON_SPRITES_B64)));
        String[] names={"lasgun","boltgun","bolt_rifle","bolt_pistol","heavy_bolter","plasma_gun","melta_gun",
                "chainsword","ork_shoota","tyranid_fleshborer","gauss_flayer","tau_pulse_rifle","shuriken_catapult","chaos_bolter","venom_cannon"};
        if(atlas==null||atlas.getWidth()!=320||atlas.getHeight()!=192)throw new IllegalStateException("Invalid 5x3 weapon sprite atlas");
        for(int i=0;i<names.length;i++)write(atlas.getSubimage((i%5)*64,(i/5)*64,64,64),items.resolve(names[i]+".png"));
    }


    private static BufferedImage structureKitIcon(String id) {
        BufferedImage im=image(64,64);Graphics2D g=im.createGraphics();
        Color dark=new Color(16,20,24),steel=new Color(74,83,88),hi=new Color(181,188,179),gold=new Color(211,169,87);
        rect(g,dark,0,0,64,64);panel(g,4,4,56,56,new Color(38,48,55),hi,dark);
        switch(id){
            case "imperial_bastion_kit" -> {rect(g,steel,11,26,42,26);rect(g,hi,11,23,42,4);for(int x=13;x<48;x+=8)rect(g,gold,x,18,4,8);rect(g,dark,27,34,10,18);rect(g,new Color(35,47,58),19,30,5,6);rect(g,new Color(35,47,58),40,30,5,6);}
            case "manufactorum_kit" -> {rect(g,steel,12,25,40,27);rect(g,hi,12,22,40,4);rect(g,dark,17,31,10,21);rect(g,dark,34,31,12,21);rect(g,gold,37,8,6,16);rect(g,hi,38,5,4,4);rect(g,new Color(154,58,43),14,28,36,3);}
            case "ork_fort_kit" -> {rect(g,new Color(79,78,55),10,29,44,23);for(int x=11;x<52;x+=9){rect(g,new Color(150,55,39),x,20,4,10);rect(g,gold,x+1,19,2,3);}rect(g,dark,25,36,14,16);line(g,hi,12,32,50,44,2);}
            case "chaos_altar_kit" -> {rect(g,new Color(56,34,40),12,40,40,12);rect(g,new Color(90,45,54),17,32,30,8);rect(g,new Color(28,18,25),23,25,18,8);Polygon s=new Polygon(new int[]{32,36,39,35,32,29,25,29},new int[]{11,20,27,31,28,31,27,20},8);g.setColor(new Color(195,49,52));g.fillPolygon(s);}
            case "necron_obelisk_kit" -> {rect(g,steel,17,46,30,8);rect(g,steel,23,24,18,22);rect(g,new Color(83,255,151),27,13,10,33);rect(g,hi,29,8,6,6);rect(g,new Color(83,255,151),30,4,4,4);}
            case "tau_shield_generator_kit" -> {rect(g,new Color(66,99,130),12,42,40,10);for(int x:new int[]{14,43})for(int y:new int[]{14,35}){rect(g,new Color(91,145,183),x,y,7,13);rect(g,new Color(227,148,68),x+2,y-3,3,4);}rect(g,new Color(115,206,238),23,24,18,18);rect(g,new Color(220,244,249),28,28,8,10);}
            case "aeldari_waystone_kit" -> {rect(g,new Color(108,125,133),13,44,38,9);Polygon c=new Polygon(new int[]{32,42,37,32,27,22},new int[]{7,24,42,52,42,24},6);g.setColor(new Color(101,226,215));g.fillPolygon(c);line(g,new Color(225,252,238),32,12,32,49,2);}
            case "tyranid_biomass_nest_kit" -> {g.setColor(new Color(87,48,86));g.fillOval(9,24,46,30);g.setColor(new Color(165,91,151));g.fillOval(17,28,30,23);for(int x:new int[]{16,25,39,48}){Polygon sp=new Polygon(new int[]{x-4,x,x+4},new int[]{36,9,36},3);g.setColor(new Color(187,231,104));g.fillPolygon(sp);}g.setColor(new Color(92,255,130));g.fillOval(26,33,12,12);}
            default -> {rect(g,steel,17,42,30,10);rect(g,hi,28,17,8,25);rect(g,gold,30,7,4,13);rect(g,new Color(42,193,213),24,24,20,4);for(int x:new int[]{17,43}){rect(g,steel,x,25,5,17);rect(g,gold,x+1,22,3,4);}}
        }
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
        Color ceramite = new Color(39, 66, 92);
        Color blueHi = new Color(104, 146, 178);
        Color shadow = new Color(12, 19, 26);

        cubeNet(g,0,0,8.4F,8.4F,8.4F,ceramite,blueHi,shadow);
        cubeNet(g,36,0,8.4F,12.4F,5.4F,ceramite,blueHi,shadow);
        cubeNet(g,68,0,9.0F,5.8F,1.1F,new Color(48,82,112),blueHi,shadow);
        cubeNet(g,92,0,7.4F,3.2F,0.9F,new Color(33,54,72),blueHi,shadow);
        cubeNet(g,0,30,8.0F,9.0F,3.6F,new Color(25,36,46),IRON_LIGHT,shadow);
        cubeNet(g,28,30,2.4F,2.4F,1.2F,new Color(25,75,91),new Color(101,189,205),shadow);
        cubeNet(g,36,30,4.5F,12.0F,5.1F,new Color(40,64,84),blueHi,shadow);
        cubeNet(g,68,30,6.2F,4.6F,6.5F,new Color(44,76,104),blueHi,shadow);
        cubeNet(g,96,30,5.0F,4.2F,5.8F,new Color(33,54,72),blueHi,shadow);
        cubeNet(g,0,58,4.8F,12.0F,5.2F,new Color(35,54,72),blueHi,shadow);
        cubeNet(g,32,58,4.8F,12.0F,5.2F,new Color(35,54,72),blueHi,shadow);
        cubeNet(g,64,58,5.0F,3.0F,7.0F,new Color(24,32,39),IRON_LIGHT,shadow);
        cubeNet(g,90,58,5.0F,3.0F,7.0F,new Color(24,32,39),IRON_LIGHT,shadow);
        cubeNet(g,80,86,4.5F,6.5F,1.0F,new Color(45,76,103),blueHi,shadow);
        cubeNet(g,96,86,4.5F,6.5F,1.0F,new Color(45,76,103),blueHi,shadow);
        cubeNet(g,112,86,4.0F,2.5F,0.7F,new Color(32,48,63),blueHi,shadow);

        // Helmet: dark optical slit, red brow and pale metal insignia.
        facePanel(g,8,8,9,9,new Color(26,42,57),blueHi,shadow);
        rect(g, new Color(116,34,37), 9, 9, 7, 2);
        rect(g, new Color(8,15,22), 9, 12, 7, 3);
        rect(g, new Color(55,210,218), 11, 13, 4, 1);
        rect(g, GOLD, 9, 8, 7, 1);

        // Breastplate front and winged device.
        facePanel(g,69,1,9,6,new Color(41,73,102),blueHi,shadow);
        rect(g,GOLD,70,2,7,1);
        g.setColor(new Color(228,215,181));
        Polygon eagle = new Polygon(new int[]{70,73,75,78,76,74,72},new int[]{4,3,4,3,6,5,6},7);
        g.fillPolygon(eagle);
        rect(g,new Color(139,38,39),73,4,2,2);
        // Abdominal segmented plates.
        facePanel(g,93,1,7,3,new Color(25,36,46),IRON_LIGHT,shadow);
        for(int i=0;i<4;i++) line(g,GOLD,94+i*2,2,94+i*2,3,1.0F);

        // Reactor backpack with four raised exhausts.
        facePanel(g,4,34,8,9,new Color(23,33,43),IRON_LIGHT,shadow);
        for(int i=0;i<4;i++) {
            panel(g,5+i*2,35,1,6,new Color(12,17,20),IRON_LIGHT,shadow);
            rect(g,new Color(193,73,40),5+i*2,36,1,2);
        }
        rect(g,GOLD,5,42,6,1);
        // Chest-mounted power core.
        facePanel(g,29,31,2,2,new Color(15,42,52),new Color(93,210,225),shadow);
        rect(g,new Color(53,211,228),29,31,2,1);
        rect(g,new Color(190,246,236),30,32,1,1);

        // Pauldrons carry heraldic markings; forearms and greaves have rivets.
        facePanel(g,74,37,6,5,new Color(46,77,105),blueHi,shadow);
        rect(g,new Color(122,32,35),75,38,4,3);
        rect(g,GOLD,76,38,2,1);
        facePanel(g,102,36,5,4,new Color(31,49,65),blueHi,shadow);
        for(int i=0;i<4;i++) rivet(g,103+i,37,1);
        facePanel(g,5,63,5,12,new Color(34,53,70),blueHi,shadow);
        facePanel(g,37,63,5,12,new Color(34,53,70),blueHi,shadow);
        for(int i=0;i<5;i++) {
            rect(g,GOLD,6,65+i*2,3,1);
            rect(g,GOLD,38,65+i*2,3,1);
        }
        facePanel(g,71,65,5,3,new Color(28,37,45),IRON_LIGHT,shadow);
        facePanel(g,97,65,5,3,new Color(28,37,45),IRON_LIGHT,shadow);
        // Distinctive knee shield and red warning panels on the shins.
        facePanel(g,81,87,5,7,new Color(41,68,92),blueHi,shadow);
        facePanel(g,97,87,5,7,new Color(41,68,92),blueHi,shadow);
        rect(g,GOLD,82,88,3,1); rect(g,GOLD,98,88,3,1);
        rect(g,new Color(123,36,36),82,91,3,2);
        rect(g,new Color(123,36,36),98,91,3,2);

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
        BufferedImage im=image(128,128);Graphics2D g=im.createGraphics();
        Color armour,highlight,accent,shadow,skin;
        switch(faction){
            case "chaos"->{armour=new Color(58,29,39);highlight=new Color(151,86,79);accent=new Color(191,50,53);shadow=new Color(20,12,17);skin=new Color(116,73,67);}
            case "necron","immortal"->{armour=new Color(72,87,81);highlight=new Color(159,171,153);accent=new Color(70,239,147);shadow=new Color(17,26,25);skin=new Color(59,89,79);}
            case "tau"->{armour=new Color(49,83,125);highlight=new Color(136,171,202);accent=new Color(226,133,61);shadow=new Color(16,28,43);skin=new Color(77,102,126);}
            case "aeldari"->{armour=new Color(65,91,99);highlight=new Color(164,195,191);accent=new Color(82,211,197);shadow=new Color(21,33,40);skin=new Color(152,165,161);}
            case "tyranid","termagant"->{armour=new Color(69,43,83);highlight=new Color(157,93,144);accent=new Color(177,225,96);shadow=new Color(22,16,31);skin=new Color(112,70,105);}
            case "genestealer"->{armour=new Color(65,37,85);highlight=new Color(151,83,158);accent=new Color(173,223,105);shadow=new Color(23,15,34);skin=new Color(105,62,132);}
            case "astartes"->{armour=new Color(48,65,79);highlight=new Color(145,163,173);accent=new Color(197,160,91);shadow=new Color(18,26,34);skin=new Color(124,143,150);}
            case "sister"->{armour=new Color(92,36,47);highlight=new Color(184,147,129);accent=new Color(211,194,163);shadow=new Color(30,18,24);skin=new Color(190,148,116);}
            case "custodian"->{armour=new Color(153,111,42);highlight=new Color(237,201,112);accent=new Color(71,45,37);shadow=new Color(33,25,18);skin=new Color(163,137,105);}
            case "ork_nob"->{armour=new Color(67,100,43);highlight=new Color(159,157,99);accent=new Color(173,56,35);shadow=new Color(23,31,20);skin=new Color(89,145,54);}
            case "gretchin"->{armour=new Color(82,96,55);highlight=new Color(149,139,92);accent=new Color(126,65,41);shadow=new Color(26,32,21);skin=new Color(128,167,82);}
            case "crisis"->{armour=new Color(52,86,127);highlight=new Color(153,185,208);accent=new Color(236,144,63);shadow=new Color(18,31,49);skin=new Color(81,108,136);}
            case "drukhari"->{armour=new Color(53,38,72);highlight=new Color(143,111,166);accent=new Color(73,202,193);shadow=new Color(19,15,29);skin=new Color(157,112,160);}
            case "cultist"->{armour=new Color(66,39,39);highlight=new Color(145,92,76);accent=new Color(190,55,49);shadow=new Color(27,16,18);skin=new Color(132,91,78);}
            default->{armour=new Color(68,78,59);highlight=new Color(148,151,108);accent=new Color(177,145,86);shadow=new Color(24,30,24);skin=new Color(180,137,100);}
        }

        // Match every primary cube to the geometry dimensions in FactionWarriorModel.
        float hw=7,hh=8,hd=7,bw=8,bh=11,bd=5,aw=4,ah=10,ad=4,lw=4.4F,lh=10,ld=4.4F;
        if(faction.equals("ork_nob")){hw=8;bw=9;bd=6;aw=4.5F;ad=4.5F;lw=4.8F;ld=4.8F;}
        if(faction.equals("gretchin")){hw=6;hh=7;hd=6;bw=6;bh=8;bd=4;aw=3;ah=7;ad=3;lw=3.3F;lh=7;ld=3.3F;}
        if(faction.equals("termagant")){hh=6;bh=9;bd=6;ah=9;}
        if(faction.equals("necron")||faction.equals("immortal")){bw=6.5F;bd=4;aw=3.4F;ad=3.4F;lw=3.6F;ld=3.6F;}
        if(faction.equals("crisis")){hw=6.5F;hh=7;hd=6.5F;bw=9;bh=10;bd=6;aw=4.8F;ah=10;ad=4.8F;lw=4.8F;lh=10;ld=4.8F;}
        if(faction.equals("aeldari")||faction.equals("drukhari")){bw=6.5F;bd=4;aw=3.4F;ad=3.4F;lw=3.8F;ld=3.8F;}
        if(faction.equals("tyranid")||faction.equals("genestealer")){hh=7;bw=8.5F;bh=10;bd=5.5F;aw=4.2F;ah=9;ad=4.2F;}

        cubeNet(g,0,0,hw,hh,hd,skin,highlight,shadow);
        cubeNet(g,32,0,bw,bh,bd,armour,highlight,shadow);
        cubeNet(g,62,0,aw,ah,ad,armour.darker(),highlight,shadow);
        cubeNet(g,82,0,aw,ah,ad,armour.darker(),highlight,shadow);
        cubeNet(g,42,32,5,4,5,armour,highlight,shadow);
        cubeNet(g,66,32,5,4,5,armour,highlight,shadow);
        cubeNet(g,0,56,lw,lh,ld,armour.darker(),highlight,shadow);
        cubeNet(g,20,56,lw,lh,ld,armour.darker(),highlight,shadow);
        cubeNet(g,88,32,6,7,1,armour.brighter(),highlight,shadow);
        cubeNet(g,0,32,8,3,5.6F,armour.darker(),highlight,shadow);
        if(faction.equals("astartes")||faction.equals("chaos")||faction.equals("custodian")||faction.equals("crisis"))cubeNet(g,96,0,6,8,3,armour.darker(),highlight,shadow);
        if(faction.equals("sister")||faction.equals("drukhari")||faction.equals("cultist"))cubeNet(g,96,48,4,8,1,armour.darker(),highlight,shadow);
        if(faction.equals("necron")||faction.equals("immortal"))cubeNet(g,96,64,6,5,1,armour,highlight,shadow);
        if(faction.equals("tyranid")||faction.equals("termagant")||faction.equals("genestealer"))cubeNet(g,112,64,2,8,2,armour.darker(),highlight,shadow);
        if(faction.equals("aeldari")||faction.equals("drukhari")||faction.equals("custodian"))cubeNet(g,112,0,1,3,2,armour,highlight,shadow);
        if(faction.equals("ork_nob")||faction.equals("chaos")||faction.equals("drukhari")||faction.equals("tyranid")||faction.equals("termagant")||faction.equals("genestealer"))cubeNet(g,112,24,2,4,2,armour,highlight,shadow);
        if(faction.equals("crisis"))cubeNet(g,112,40,4,4,3,armour,highlight,shadow);

        // Helmet/face.
        facePanel(g,7,7,(int)hw,(int)hh,skin,highlight,shadow);
        rect(g,shadow,8,9,Math.max(3,(int)hw-1),2);
        if(faction.equals("necron")||faction.equals("immortal")){rect(g,new Color(50,255,140),9,11,2,2);rect(g,new Color(50,255,140),13,11,2,2);rect(g,shadow,9,14,6,1);}
        else if(faction.equals("gretchin")){rect(g,new Color(244,192,60),8,11,2,2);rect(g,new Color(244,192,60),13,11,2,2);rect(g,shadow,9,12,1,1);rect(g,shadow,14,12,1,1);rect(g,new Color(235,224,184),10,15,4,2);}
        else if(faction.equals("tyranid")||faction.equals("termagant")||faction.equals("genestealer")){rect(g,new Color(155,236,99),8,11,2,2);rect(g,new Color(155,236,99),13,11,2,2);rect(g,shadow,9,12,1,1);rect(g,shadow,14,12,1,1);for(int i=0;i<4;i++)line(g,accent,8+i*2,16,9+i*2,18,1);}
        else if(faction.equals("custodian")){rect(g,new Color(34,28,23),8,11,7,2);rect(g,new Color(255,215,100),9,11,5,1);rect(g,new Color(238,212,142),10,15,3,1);}
        else if(faction.equals("crisis")||faction.equals("tau")){rect(g,new Color(24,37,51),8,11,7,2);rect(g,accent,9,11,2,2);rect(g,accent,13,11,2,2);}
        else if(faction.equals("sister")){rect(g,new Color(28,19,24),8,11,7,2);rect(g,new Color(219,192,163),9,11,5,1);rect(g,accent,10,15,3,1);}
        else if(faction.equals("cultist")){rect(g,new Color(25,15,17),8,11,7,4);rect(g,accent,10,12,3,1);rect(g,new Color(225,206,171),9,15,1,2);rect(g,new Color(225,206,171),14,15,1,2);}
        else{rect(g,accent,8,11,2,2);rect(g,accent,13,11,2,2);rect(g,new Color(18,20,20),9,12,1,1);rect(g,new Color(18,20,20),14,12,1,1);}

        // Faction insignia.
        facePanel(g,37,5,8,11,armour,highlight,shadow);
        if(faction.equals("chaos")||faction.equals("cultist")){Polygon s=new Polygon(new int[]{40,42,44,42,40,38},new int[]{8,10,12,14,12,10},6);g.setColor(new Color(221,185,138));g.fillPolygon(s);rect(g,accent,41,9,2,4);}
        else if(faction.equals("necron")||faction.equals("immortal")){rect(g,accent,40,8,2,6);rect(g,new Color(32,99,69),38,10,6,2);for(int y=7;y<15;y+=2)line(g,highlight,39,y,44,y,1);}
        else if(faction.equals("tau")||faction.equals("crisis")){line(g,accent,39,8,44,14,2);line(g,accent,44,8,39,14,2);rect(g,new Color(230,235,226),41,9,2,4);}
        else if(faction.equals("aeldari")||faction.equals("drukhari")){g.setColor(accent);g.drawOval(39,8,5,6);line(g,highlight,42,7,42,15,1.2F);if(faction.equals("drukhari"))line(g,new Color(43,236,216),39,14,45,8,1.5F);}
        else if(faction.equals("sister")){g.setColor(new Color(235,221,193));g.drawOval(40,8,4,4);line(g,accent,42,7,42,15,1.3F);line(g,accent,39,11,45,11,1.3F);}
        else if(faction.equals("custodian")){g.setColor(new Color(255,223,130));g.drawOval(39,7,6,7);rect(g,new Color(54,34,24),41,9,2,3);for(int i=0;i<3;i++)line(g,new Color(255,228,147),38+i,6,40+i,4,1);}
        else if(faction.equals("astartes")){Polygon aquila=new Polygon(new int[]{38,40,42,44,46,44,42,40},new int[]{10,8,10,8,10,13,12,13},8);g.setColor(new Color(227,217,184));g.fillPolygon(aquila);rect(g,accent,41,12,2,3);}
        else if(faction.equals("ork_nob")||faction.equals("gretchin")){rect(g,new Color(130,34,28),39,8,6,2);line(g,new Color(239,197,72),39,12,45,9,2);if(faction.equals("ork_nob"))line(g,shadow,38,7,45,14,2);}
        else if(faction.equals("tyranid")||faction.equals("termagant")||faction.equals("genestealer")){for(int i=0;i<3;i++)line(g,accent,39+i*2,8,41+i*2,14,1);rect(g,highlight,40,13,4,1);}
        else{rect(g,new Color(216,202,165),40,8,2,6);line(g,accent,38,10,46,10,1);}

        facePanel(g,47,37,5,4,armour,highlight,shadow);facePanel(g,71,37,5,4,armour,highlight,shadow);
        if(faction.equals("astartes")||faction.equals("custodian")||faction.equals("sister")){rect(g,accent,48,38,3,2);rect(g,new Color(230,220,190),73,38,2,2);line(g,highlight,48,41,52,37,1);}
        else if(faction.equals("ork_nob")){line(g,accent,47,38,52,41,2);rect(g,new Color(148,36,31),73,38,2,2);}
        else if(faction.equals("necron")||faction.equals("immortal")){rect(g,accent,48,38,3,2);rect(g,new Color(49,245,140),73,38,2,2);}
        else if(faction.equals("tyranid")||faction.equals("termagant")||faction.equals("genestealer")){for(int y=38;y<42;y++)rect(g,accent,48+(y%2),y,2,1);for(int y=38;y<42;y++)rect(g,highlight,73-(y%2),y,2,1);}
        else for(int i=0;i<4;i++){rect(g,accent,48+i%2,38+i/2,1,1);rect(g,accent,72+i%2,38+i/2,1,1);}

        if(faction.equals("astartes")||faction.equals("chaos")||faction.equals("custodian")||faction.equals("crisis")){facePanel(g,97,1,6,8,armour,highlight,shadow);for(int y=2;y<8;y+=2)line(g,accent,98,y,101,y,1);rect(g,shadow,108,2,3,5);rect(g,accent,109,3,1,3);}
        if(faction.equals("sister")||faction.equals("drukhari")||faction.equals("cultist")){facePanel(g,97,49,4,8,armour.darker(),highlight,shadow);if(faction.equals("sister")){line(g,accent,98,50,99,55,1);line(g,accent,102,50,101,55,1);}if(faction.equals("drukhari")){line(g,new Color(53,234,222),98,50,101,56,1.5F);rect(g,accent,100,53,1,2);}if(faction.equals("cultist")){rect(g,accent,98,51,2,4);rect(g,shadow,101,51,2,4);}}
        if(faction.equals("necron")||faction.equals("immortal")){facePanel(g,97,65,6,5,armour,highlight,shadow);for(int x=97;x<103;x+=2)line(g,accent,x,65,x,69,1.2F);}
        if(faction.equals("crisis")){facePanel(g,113,41,4,4,armour,highlight,shadow);rect(g,accent,114,42,2,2);rect(g,new Color(235,238,226),115,43,1,1);}
        if(faction.equals("tyranid")||faction.equals("termagant")||faction.equals("genestealer")){facePanel(g,113,65,2,8,armour,highlight,shadow);for(int y=66;y<72;y+=2)rect(g,accent,113,y,2,1);}
        if(faction.equals("ork_nob")||faction.equals("chaos")||faction.equals("drukhari")||faction.equals("tyranid")||faction.equals("termagant")||faction.equals("genestealer")){facePanel(g,113,25,2,4,armour,highlight,shadow);line(g,accent,113,25,114,28,1.2F);}

        facePanel(g,5,60,4,10,armour.darker(),highlight,shadow);facePanel(g,25,60,4,10,armour.darker(),highlight,shadow);
        for(int y=62;y<69;y+=2){line(g,accent,6,y,8,y,1);line(g,accent,26,y,28,y,1);}
        for(int i=0;i<80;i++)if(i%3==0)rect(g,new Color(220,218,190,90),34+(i*7)%7,4+(i*11)%10,1,1);
        g.dispose();return im;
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
