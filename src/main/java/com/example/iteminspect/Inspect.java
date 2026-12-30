package com.example.iteminspect;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.joml.Quaternionf;

public class Inspect implements ClientModInitializer {
    private static Animations.Clip clip;
    private static Item item;
    private static long start;
    private static int variant;

    @Override
    public void onInitializeClient() {
        KeyMapping key = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.iteminspect.inspect",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_R,
                KeyMapping.Category.MISC));

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            LocalPlayer player = mc.player;
            if (player == null) {
                clip = null;
                return;
            }
            ItemStack held = player.getMainHandItem();
            // Switching item, attacking or using cancels the inspect
            if (clip != null && (held.getItem() != item
                    || mc.options.keyAttack.isDown() || mc.options.keyUse.isDown())) {
                clip = null;
            }
            while (key.consumeClick()) {
                if (!held.isEmpty()) {
                    item = held.getItem();
                    clip = pick(held, variant++);
                    start = System.nanoTime();
                }
            }
        });
    }

    private static Animations.Clip pick(ItemStack stack, int n) {
        if (stack.is(ItemTags.SWORDS)) {
            return n % 2 == 0 ? Animations.BLADE_SPIN : Animations.BLADE_TOSS;
        }
        if (stack.is(ItemTags.AXES) || stack.is(ItemTags.PICKAXES)
                || stack.is(ItemTags.SHOVELS) || stack.is(ItemTags.HOES)) {
            return n % 2 == 0 ? Animations.TOOL_FLIP : Animations.BLADE_SPIN;
        }
        if (stack.getItem() instanceof BowItem || stack.getItem() instanceof CrossbowItem) {
            return Animations.RANGED_CHECK;
        }
        if (stack.has(DataComponents.FOOD)) {
            return Animations.SNACK_FLIP;
        }
        if (stack.getItem() instanceof BlockItem) {
            return Animations.BLOCK_TOSS;
        }
        return Animations.SHOWCASE;
    }

    /** Called by the mixin while the main-hand item is being drawn. */
    public static void apply(PoseStack pose, HumanoidArm arm) {
        if (clip == null) {
            return;
        }
        float t = (System.nanoTime() - start) / 1_000_000_000f / clip.seconds();
        if (t >= 1f) {
            clip = null;
            return;
        }
        float[] v = clip.sample(t);
        float side = arm == HumanoidArm.RIGHT ? 1f : -1f;

        // Where vanilla places the held item: rotate around this point, not the camera
        float px = side * 0.56f, py = -0.52f, pz = -0.72f;

        pose.translate(px + side * v[0], py + v[1], pz + v[2]);
        pose.rotate(new Quaternionf().rotateXYZ(
                (float) Math.toRadians(v[3]),
                (float) Math.toRadians(side * v[4]),
                (float) Math.toRadians(side * v[5])));
        pose.translate(-px, -py, -pz);
    }
}
