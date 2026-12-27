package ru.isnake.chaosrts.buildings;

import com.solegendary.reignofnether.building.BuildingClientEvents;
import com.solegendary.reignofnether.building.BuildingPlaceButton;
import com.solegendary.reignofnether.building.buildings.monsters.SpruceStockpile;
import com.solegendary.reignofnether.keybinds.Keybinding;
import com.solegendary.reignofnether.resources.ResourceCosts;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.ResourceLocation;

import java.util.List;

/** Addon-owned stockpile instance using the spruce stockpile build template. */
public final class ChaosStockpile extends SpruceStockpile {
    public ChaosStockpile() {
        super();
        this.name = "Chaos Stockpile";
        this.icon = new ResourceLocation("minecraft", "textures/block/chest.png");
    }

    @Override
    public BuildingPlaceButton getBuildButton(Keybinding hotkey) {
        MutableComponent title = Component.translatable("building.chaosrts.stockpile");
        return new BuildingPlaceButton(
                title.getString(), this.icon, hotkey,
                () -> BuildingClientEvents.getBuildingToPlace() == this,
                () -> false, () -> true,
                List.of(
                        title.withStyle(Style.EMPTY.withBold(true)).getVisualOrderText(),
                        ResourceCosts.getFormattedCost(this.cost),
                        Component.translatable("building.chaosrts.stockpile.description").getVisualOrderText()
                ),
                this
        );
    }
}
