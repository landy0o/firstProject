package com.example.examplemod.items;

import com.example.examplemod.ModBlocks;
import com.example.examplemod.ModCreativeModeTabs;
import com.example.examplemod.ModItems;
import com.example.examplemod.blocks.ChargedGlass;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.registries.ForgeRegistries;

public class ChargedWand extends Item {
    public ChargedWand() {
        super(new Properties().durability(64));
    }

    private boolean removeItemsFromInventory(Player player, Item itemToRemove, int amount) {
        int remainingToRemove = amount;

        // Проверяем оффхенд (левую руку)
        ItemStack offhandStack = player.getInventory().offhand.get(0);
        if (offhandStack.is(itemToRemove)) {
            int toRemoveFromOffhand = Math.min(remainingToRemove, offhandStack.getCount());
            offhandStack.shrink(toRemoveFromOffhand);
            if (offhandStack.isEmpty()) {
                player.getInventory().offhand.set(0, ItemStack.EMPTY);
            }
            remainingToRemove -= toRemoveFromOffhand;

            if (remainingToRemove <= 0) {
                return true;
            }
        }

        // Проверяем основной инвентарь (36 слотов: хотбар + основной)
        for (int i = 0; i < player.getInventory().items.size(); i++) {
            ItemStack slotStack = player.getInventory().items.get(i);

            if (slotStack.is(itemToRemove)) {
                int toRemoveFromSlot = Math.min(remainingToRemove, slotStack.getCount());
                slotStack.shrink(toRemoveFromSlot);

                if (slotStack.isEmpty()) {
                    player.getInventory().items.set(i, ItemStack.EMPTY);
                }

                remainingToRemove -= toRemoveFromSlot;

                if (remainingToRemove <= 0) {
                    return true;
                }
            }
        }

        // Если не хватило предметов
        return false;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) { // context - данные события
        Player player = context.getPlayer(); // игрок с события
        Level level = context.getLevel(); // текущий мир
        var pos = context.getClickedPos(); // координаты блока на который нажали
        BlockState currentState = level.getBlockState(pos); // получить блок из мира на который нажали (текущий)

        var replaceBlock = ModBlocks.CHARGED_GLASS.get(); // блок на который будет заменяться текущий

        var neededBlock = ModBlocks.DISCHARGED_GLASS.get();

        var neededItem = ModItems.CHARGED_FRAGMENT_ITEM.get();

        var isNotCreative = !player.getAbilities().instabuild;

        // Если это уже нужный блок — ничего не делаем
        if (currentState.is(replaceBlock) || !currentState.is(neededBlock)) { // проверка является ли блок тем на который будет заменен
            return InteractionResult.PASS;
        }

        if (isNotCreative && player.getInventory().countItem(neededItem) == 0) { // Количество больше 0
            return InteractionResult.PASS;
        }


        if (!level.isClientSide && player != null) { // код выполняется на серверной части
            level.setBlock(pos, replaceBlock.defaultBlockState(), 3); // 3 - обновление блока
            level.playSound(null, pos, SoundEvents.EXPERIENCE_ORB_PICKUP, SoundSource.BLOCKS, 1.0f, 1.0f);

            // Т.к. предмет с прочностью, тратим 1 ед. прочности:
            context.getItemInHand().hurtAndBreak(1, player, p -> p.broadcastBreakEvent(context.getHand()));

//             context.getItemInHand().shrink(1);

            if (isNotCreative) { // если не в креативе
                removeItemsFromInventory(player, neededItem, 1); // удаление предмета
            }

            player.getCooldowns().addCooldown(this, 20);
        }

        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
