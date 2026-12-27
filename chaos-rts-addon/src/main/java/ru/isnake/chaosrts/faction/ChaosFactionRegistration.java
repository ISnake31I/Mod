package ru.isnake.chaosrts.faction;

import com.solegendary.reignofnether.api.ReignOfNetherRegistries;
import com.solegendary.reignofnether.faction.Faction;
import com.solegendary.reignofnether.faction.Factions;
import com.solegendary.reignofnether.keybinds.Keybindings;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import ru.isnake.chaosrts.buildings.ChaosCrypt;
import ru.isnake.chaosrts.entities.ChaosEntities;
import ru.isnake.chaosrts.production.ChaosUnitProductionItems;

/** Registers only after Reign of Nether has created its own built-in factions. */
public final class ChaosFactionRegistration {
    public static final ResourceLocation FACTION_KEY =
            ResourceLocation.fromNamespaceAndPath("chaosrts", "chaos");
    public static final ResourceLocation BUILDING_KEY =
            ResourceLocation.fromNamespaceAndPath("chaosrts", "crypt");

    private ChaosFactionRegistration() {}

    public static void register() {
        if (ReignOfNetherRegistries.FACTIONS.getOptional(FACTION_KEY).isPresent()) {
            return;
        }

        Faction faction = new Faction()
                .setIcon(ResourceLocation.fromNamespaceAndPath(
                        "born_in_chaos_v1", "textures/entities/bone_imp.png"))
                .setWorkerIcon(ResourceLocation.fromNamespaceAndPath(
                        "born_in_chaos_v1", "textures/entities/bone_imp.png"))
                .noCubeMap();
        faction.setKey(FACTION_KEY);
        Factions.register(FACTION_KEY, faction);
        Factions.PLAYABLE_FACTIONS.add(FACTION_KEY);

        Factions.registerWorkerEntity(faction, ChaosEntities.BONE_IMP.get(),
                ChaosUnitProductionItems.BONE_IMP);
        Factions.registerScoutEntity(faction, ChaosEntities.BABY_SKELETON.get(),
                ChaosUnitProductionItems.BABY_SKELETON);
        Factions.registerEntity(faction, ChaosEntities.BARREL_ZOMBIE.get(),
                ChaosUnitProductionItems.BARREL_ZOMBIE);
        Factions.registerEntity(faction, ChaosEntities.BONESCALLER.get(),
                ChaosUnitProductionItems.BONESCALLER);
        Factions.registerEntity(faction, ChaosEntities.BLOODY_GADFLY.get(),
                ChaosUnitProductionItems.BLOODY_GADFLY);

        ChaosCrypt crypt = new ChaosCrypt();
        Registry.register(ReignOfNetherRegistries.BUILDING, BUILDING_KEY, crypt);
        Factions.registerStartBuilding(faction, crypt, Keybindings.abilitySlot1);
    }
}
