package com.github.haoyiyu.create_headsupdisplay.integration;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.CuriosApi;
import com.github.haoyiyu.create_headsupdisplay.item.HeadMountDisplayItem;

/**
 * Curios API 集成（软依赖）。
 * 当 Curios 未安装时，所有方法安全降级。
 * <p>
 * 注意：本类引用了 Curios API，调用方须用 try-catch 包裹
 * —— 若 Curios 不存在，类加载失败会被捕获。
 */
public class CuriosIntegration {

    /**
     * 查找玩家装备的头戴显示器，优先原版头盔槽，其次 Curios 饰品栏。
     *
     * @param player 要检查的玩家
     * @return 找到的 ItemStack，未找到则返回 {@link ItemStack#EMPTY}
     */
    public static ItemStack findHeadMountDisplay(Player player) {
        // 1. 原版头盔槽
        ItemStack head = player.getItemBySlot(EquipmentSlot.HEAD);
        if (head.getItem() instanceof HeadMountDisplayItem) return head;

        // 2. Curios 饰品栏
        try {
            return CuriosApi.getCuriosInventory(player)
                    .flatMap(handler -> handler.findFirstCurio(stack ->
                            stack.getItem() instanceof HeadMountDisplayItem))
                    .map(sr -> sr.stack())
                    .orElse(ItemStack.EMPTY);
        } catch (Exception e) {
            return ItemStack.EMPTY;
        }
    }

    /**
     * 检查玩家是否在 Curios 饰品栏中装备了头戴显示器。
     *
     * @param player 要检查的玩家
     * @return true 如果玩家在任意 Curios 槽位中装备了头戴显示器
     */
    public static boolean isWearingHeadMountDisplay(Player player) {
        return !findHeadMountDisplay(player).isEmpty();
    }
}
