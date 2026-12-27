package ru.isnake.chaosrts.buildings;

import com.solegendary.reignofnether.building.BuildingClientEvents;
import com.solegendary.reignofnether.building.BuildingPlaceButton;
import com.solegendary.reignofnether.building.buildings.monsters.PumpkinFarm;
import com.solegendary.reignofnether.keybinds.Keybinding;
import com.solegendary.reignofnether.resources.ResourceCosts;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.ResourceLocation;

import java.util.List;

/** Addon-owned food farm instance, independent from the Monsters farm. */
public final class ChaosFarm extends PumpkinFarm {
    public ChaosFarm() {
        super();
        this.name = "Chaos Garden";
        this.icon = new ResourceLocation("minecraft", "textures/block/pumpkin_side.png");
    }

    @Override
    public BuildingPlaceButton getBuildButton(Keybinding hotkey) {
        MutableComponent title = Component.translatable("building.chaosrts.farm");
        return new BuildingPlaceButton(
                title.getString(), this.icon, hotkey,
                () -> BuildingClientEvents.getBuildingToPlace() == this,
                () -> false, () -> true,
                List.of(
                        title.withStyle(Style.EMPTY.withBold(true)).getVisualOrderText(),
                        ResourceCosts.getFormattedCost(this.cost),
                        ResourceCosts.getFormattedPop(this.cost),
                        Component.translatable("building.chaosrts.farm.description").getVisualOrderText()
                ),
                this
        );
    }
}
