package tech.luckyblock.mcmod.ctnhenergy.client.ponder;

import net.minecraft.world.item.ItemStack;

import tech.vixhentx.mcmod.ctnhlib.client.ponder.CyclingPonderButton;

import java.util.List;

/** @deprecated Use {@link CyclingPonderButton} from CTNH-Lib. */
@Deprecated
public final class CECyclingPonderButton extends CyclingPonderButton {

    public CECyclingPonderButton(int x, int y, List<ItemStack> variants) {
        super(x, y, variants);
    }
}
