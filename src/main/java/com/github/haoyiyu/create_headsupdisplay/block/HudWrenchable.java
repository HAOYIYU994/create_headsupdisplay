package com.github.haoyiyu.create_headsupdisplay.block;

import com.simibubi.create.content.equipment.wrench.IWrenchable;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.state.BlockState;

/**
 * 让 HUD 方块支持机械动力扳手（Create Wrench）：
 * <ul>
 *   <li>潜行 + 右键：直接拆除方块并放入背包（使用 {@link IWrenchable#onSneakWrenched} 默认实现，
 *       含 BlockEvent.BreakEvent 掉落事件与音效）。</li>
 *   <li>普通右键：返回 PASS，保持方块原有交互（例如打开配置界面），不进行扳手旋转。</li>
 * </ul>
 */
public interface HudWrenchable extends IWrenchable {
    @Override
    default InteractionResult onWrenched(BlockState state, UseOnContext context) {
        return InteractionResult.PASS;
    }
}
