package ru.isnake.chaosrts.faction;

import com.solegendary.reignofnether.api.ReignOfNetherRegistries;
import com.solegendary.reignofnether.faction.Faction;
import com.solegendary.reignofnether.faction.Factions;
import com.solegendary.reignofnether.keybinds.Keybindings;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import ru.isnake.chaosrts.buildings.ChaosCrypt;
import ru.isnake.chaosrts.buildings.ChaosFarm;
import ru.isnake.chaosrts.buildings.ChaosHauntedHouse;
import ru.isnake.chaosrts.buildings.ChaosStockpile;
import ru.isnake.chaosrts.entities.ChaosEntities;
import ru.isnake.chaosrts.production.ChaosUnitProductionItems;

/** Registers only after Reign of Nether has created its own built-in factions. */
public final class ChaosFactionRegistration {
    public static final ResourceLocation FACTION_KEY =
            ResourceLocation.fromNamespaceAndPath("chaosrts", "chaos");
    private static final String BUILDING_NAMESPACE = "chaosrts";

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
        // Factions.register(ResourceLocation, Faction) does not update the playable list.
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
        Registry.register(ReignOfNetherRegistries.BUILDING,
                ResourceLocation.fromNamespaceAndPath(BUILDING_NAMESPACE, "crypt"), crypt);
        Factions.registerStartBuilding(faction, crypt, Keybindings.abilitySlot1);

        ChaosStockpile stockpile = new ChaosStockpile();
        Registry.register(ReignOfNetherRegistries.BUILDING,
                ResourceLocation.fromNamespaceAndPath(BUILDING_NAMESPACE, "stockpile"), stockpile);
        Factions.registerBuildings(faction, stockpile, Keybindings.abilitySlot2);

        ChaosFarm farm = new ChaosFarm();
        Registry.register(ReignOfNetherRegistries.BUILDING,
                ResourceLocation.fromNamespaceAndPath(BUILDING_NAMESPACE, "farm"), farm);
        Factions.registerBuildings(faction, farm, Keybindings.abilitySlot3);

        ChaosHauntedHouse dwelling = new ChaosHauntedHouse();
        Registry.register(ReignOfNetherRegistries.BUILDING,
                ResourceLocation.fromNamespaceAndPath(BUILDING_NAMESPACE, "dwelling"), dwelling);
        Factions.registerBuildings(faction, dwelling, Keybindings.abilitySlot4);
    }
}
