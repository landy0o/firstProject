package com.example.examplemod.items;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public class Wand extends Item {
    public Wand() {
        super(new Properties().durability(64));
    }

    @Override
    public InteractionResult useOn(UseOnContext context) { // context - данные события
        Player player = context.getPlayer(); // игрок с события
        Level level = context.getLevel(); // текущий мир
        var pos = context.getClickedPos(); // координаты блока на который нажали
        BlockState currentState = level.getBlockState(pos); // получить блок из мира на который нажали (текущий)

        var replaceBlock = Blocks.GOLD_BLOCK; // блок на который будет заменяться текущий


        // Если это уже нужный блок — ничего не делаем
        if (currentState.is(replaceBlock)) { // проверка является ли блок тем на который будет заменен
            return InteractionResult.PASS;
        }

        if (!level.isClientSide && player != null) { // код выполняется на серверной части
            level.setBlock(pos, replaceBlock.defaultBlockState(), 3); // 3 - обновление блока
            level.playSound(null, pos, SoundEvents.EXPERIENCE_ORB_PICKUP, SoundSource.BLOCKS, 1.0f, 1.0f);

            // Т.к. предмет с прочностью, тратим 1 ед. прочности:
            context.getItemInHand().hurtAndBreak(1, player, p -> p.broadcastBreakEvent(context.getHand()));

//             context.getItemInHand().shrink(1);

            player.getCooldowns().addCooldown(this, 20);
        }

        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
