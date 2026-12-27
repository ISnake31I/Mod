package ru.isnake.chaosrts.production;

import com.solegendary.reignofnether.ReignOfNether;
import com.solegendary.reignofnether.building.buildings.placements.ProductionPlacement;
import com.solegendary.reignofnether.building.production.IUnitProductionItem;
import com.solegendary.reignofnether.building.production.ProductionItem;
import com.solegendary.reignofnether.building.production.StartProductionButton;
import com.solegendary.reignofnether.building.production.StopProductionButton;
import com.solegendary.reignofnether.hud.buttons.UnitSpawnButton;
import com.solegendary.reignofnether.keybinds.Keybinding;
import com.solegendary.reignofnether.resources.ResourceCost;
import com.solegendary.reignofnether.resources.ResourceCosts;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import com.solegendary.reignofnether.unit.interfaces.Unit;

import java.util.List;

/** A production item which creates an addon-owned Reign of Nether unit. */
public final class ChaosUnitProductionItem extends ProductionItem implements IUnitProductionItem {
    private final String itemName;
    private final String translationKey;
    private final ResourceLocation icon;
    private final EntityType<? extends Unit> entityType;

    public ChaosUnitProductionItem(String itemName, String translationKey, ResourceLocation icon,
                                   EntityType<? extends Unit> entityType, ResourceCost cost) {
        super(cost);
        this.itemName = itemName;
        this.translationKey = translationKey;
        this.icon = icon;
        this.entityType = entityType;
        this.onComplete = (Level level, ProductionPlacement placement) -> {
            if (!level.isClientSide()) {
                placement.produceUnit((ServerLevel) level, this.entityType, placement.ownerName, true);
            }
        };
    }

    @Override
    public String getItemName() {
        return itemName;
    }

    @Override
    public UnitSpawnButton getPlaceButton() {
        return new UnitSpawnButton(itemName, icon, List.of(
                Component.translatable(translationKey).withStyle(Style.EMPTY.withBold(true)).getVisualOrderText(),
                Component.translatable(translationKey + ".description").getVisualOrderText()
        ));
    }

    @Override
    public StartProductionButton getStartButton(ProductionPlacement placement, Keybinding hotkey) {
        return new StartProductionButton(
                itemName, icon, hotkey,
                () -> false,
                () -> true,
                List.of(
                        Component.translatable(translationKey).withStyle(Style.EMPTY.withBold(true)).getVisualOrderText(),
                        ResourceCosts.getFormattedCost(defaultCost),
                        ResourceCosts.getFormattedPopAndTime(defaultCost),
                        FormattedCharSequence.EMPTY,
                        Component.translatable(translationKey + ".description").getVisualOrderText()
                ),
                this
        );
    }

    @Override
    public StopProductionButton getCancelButton(ProductionPlacement placement, boolean first) {
        return new StopProductionButton(itemName, icon, placement, this, first);
    }
}
