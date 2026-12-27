package ru.isnake.chaosrts.buildings;

import com.solegendary.reignofnether.building.BuildingClientEvents;
import com.solegendary.reignofnether.building.BuildingPlaceButton;
import com.solegendary.reignofnether.building.buildings.monsters.Mausoleum;
import com.solegendary.reignofnether.building.production.ProductionItemList;
import com.solegendary.reignofnether.hud.TooltipColours;
import com.solegendary.reignofnether.keybinds.Keybinding;
import com.solegendary.reignofnether.keybinds.Keybindings;
import com.solegendary.reignofnether.resources.ResourceCosts;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.ResourceLocation;
import ru.isnake.chaosrts.production.ChaosUnitProductionItems;

import java.util.List;

/**
 * Independent RTS production building. It reuses the vanilla Mausoleum
 * structure template, but owns a separate instance, faction key and queue.
 */
public final class ChaosCrypt extends Mausoleum {
    public ChaosCrypt() {
        super();
        this.name = "Crypt of Chaos";
        this.icon = new ResourceLocation(
                "born_in_chaos_v1", "textures/entities/bonescaller.png");
        this.productions = new ProductionItemList();
        this.productions.add(ChaosUnitProductionItems.BONE_IMP, Keybindings.abilitySlot1);
        this.productions.add(ChaosUnitProductionItems.BABY_SKELETON, Keybindings.abilitySlot2);
        this.productions.add(ChaosUnitProductionItems.BARREL_ZOMBIE, Keybindings.abilitySlot3);
        this.productions.add(ChaosUnitProductionItems.BONESCALLER, Keybindings.abilitySlot4);
        this.productions.add(ChaosUnitProductionItems.BLOODY_GADFLY, Keybindings.abilitySlot5);
    }

    @Override
    public BuildingPlaceButton getBuildButton(Keybinding hotkey) {
        MutableComponent title = Component.translatable("building.chaosrts.crypt");
        return new BuildingPlaceButton(
                title.getString(),
                this.icon,
                hotkey,
                () -> BuildingClientEvents.getBuildingToPlace() == this,
                () -> false,
                () -> true,
                List.of(
                        title.withStyle(Style.EMPTY.withBold(true)).getVisualOrderText(),
                        ResourceCosts.getFormattedCost(this.cost),
                        ResourceCosts.getFormattedPop(this.cost),
                        Component.translatable("building.chaosrts.crypt.description").getVisualOrderText()
                ),
                this
        );
    }
}
