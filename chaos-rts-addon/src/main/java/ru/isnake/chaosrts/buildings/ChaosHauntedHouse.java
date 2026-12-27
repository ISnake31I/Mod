package ru.isnake.chaosrts.buildings;

import com.solegendary.reignofnether.building.BuildingClientEvents;
import com.solegendary.reignofnether.building.BuildingPlaceButton;
import com.solegendary.reignofnether.building.buildings.monsters.HauntedHouse;
import com.solegendary.reignofnether.keybinds.Keybinding;
import com.solegendary.reignofnether.resources.ResourceCosts;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.ResourceLocation;

import java.util.List;

/** Addon-owned population building; the Monsters instance stays untouched. */
public final class ChaosHauntedHouse extends HauntedHouse {
    public ChaosHauntedHouse() {
        super();
        this.name = "Chaos Dwelling";
        this.icon = new ResourceLocation("minecraft", "textures/block/dark_oak_log.png");
    }

    @Override
    public BuildingPlaceButton getBuildButton(Keybinding hotkey) {
        MutableComponent title = Component.translatable("building.chaosrts.dwelling");
        return new BuildingPlaceButton(
                title.getString(), this.icon, hotkey,
                () -> BuildingClientEvents.getBuildingToPlace() == this,
                () -> false, () -> true,
                List.of(
                        title.withStyle(Style.EMPTY.withBold(true)).getVisualOrderText(),
                        ResourceCosts.getFormattedCost(this.cost),
                        ResourceCosts.getFormattedPop(this.cost),
                        Component.translatable("building.chaosrts.dwelling.description").getVisualOrderText()
                ),
                this
        );
    }
}
