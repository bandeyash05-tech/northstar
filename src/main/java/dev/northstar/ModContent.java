package dev.northstar;

import dev.northstar.item.*;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.block.*;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.sound.SoundEvent;
import net.minecraft.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ModContent {
    private static final List<Item> ALL = new ArrayList<>();

    public static final Block GINGERBREAD_BLOCK = block("gingerbread_block", new Block(AbstractBlock.Settings.create().strength(0.8f).sounds(BlockSoundGroup.WOOD)));
    public static final Block CANDY_CANE_BLOCK = block("candy_cane_block", new PillarBlock(AbstractBlock.Settings.create().strength(0.8f).sounds(BlockSoundGroup.WOOD)));
    public static final Block RED_PRESENT = block("red_present", new Block(AbstractBlock.Settings.create().strength(0.8f).sounds(BlockSoundGroup.WOOD)));
    public static final Block GREEN_PRESENT = block("green_present", new Block(AbstractBlock.Settings.create().strength(0.8f).sounds(BlockSoundGroup.WOOD)));
    public static final Block BLUE_PRESENT = block("blue_present", new Block(AbstractBlock.Settings.create().strength(0.8f).sounds(BlockSoundGroup.WOOD)));
    public static final Block FAIRY_LIGHTS = block("fairy_lights", new Block(AbstractBlock.Settings.create().strength(0.8f).sounds(BlockSoundGroup.WOOD).luminance(x -> 15)));
    public static final Block ICE_BRICK = block("ice_brick", new Block(AbstractBlock.Settings.create().strength(0.8f).sounds(BlockSoundGroup.WOOD)));
    public static final Block CHRISTMAS_LEAVES = block("christmas_leaves", new Block(AbstractBlock.Settings.create().strength(0.8f).sounds(BlockSoundGroup.WOOD).luminance(x -> 7)));
    public static final Block TREE_STAR = block("tree_star", new Block(AbstractBlock.Settings.create().strength(0.8f).sounds(BlockSoundGroup.WOOD).luminance(x -> 15)));
    public static final Block CHRISTMAS_LANTERN = block("christmas_lantern", new LanternBlock(AbstractBlock.Settings.create().strength(0.8f).sounds(BlockSoundGroup.WOOD).nonOpaque().luminance(x -> 15)));

    public static final Item SNOWFLAKE_CRYSTAL = item("snowflake_crystal", new Item(new Item.Settings()));
    public static final Item CANDY_CANE = item("candy_cane", new Item(food(3)));
    public static final Item GINGERBREAD_MAN = item("gingerbread_man", new Item(food(5)));
    public static final Item REINDEER_TREAT = item("reindeer_treat", new Item(new Item.Settings()));
    public static final Item GIFT_BOX = item("gift_box", new GiftItem(new Item.Settings()));
    public static final Item WAND = item("christmas_wand", new WandItem(new Item.Settings().maxCount(1)));
    public static final Item COMPASS = item("north_star_compass", new PoleCompassItem(new Item.Settings().maxCount(1)));
    public static final Item ADVENT = item("advent_calendar", new AdventItem(new Item.Settings().maxCount(1)));
    public static final SoundEvent BELLS = sound("sleigh_bells");
    public static final SoundEvent MAGIC = sound("magic");

    private static Item.Settings food(int n) {
        return new Item.Settings().food(new FoodComponent.Builder().nutrition(n).saturationModifier(0.4f).alwaysEdible().build());
    }

    private static <T extends Item> T item(String name, T item) {
        ALL.add(item);
        return Registry.register(Registries.ITEM, Northstar.id(name), item);
    }

    private static Block block(String name, Block block) {
        Registry.register(Registries.BLOCK, Northstar.id(name), block);
        item(name, new BlockItem(block, new Item.Settings()));
        return block;
    }

    private static SoundEvent sound(String name) {
        return Registry.register(Registries.SOUND_EVENT, Northstar.id(name), SoundEvent.of(Northstar.id(name)));
    }

    static void spawnEgg(String name, net.minecraft.entity.EntityType<? extends net.minecraft.entity.mob.MobEntity> type, int a, int b) {
        item(name, new SpawnEggItem(type, a, b, new Item.Settings()));
    }

    static void registerGroup() {
        Registry.register(Registries.ITEM_GROUP, Northstar.id("christmas"), FabricItemGroup.builder()
                .displayName(Text.translatable("itemGroup.northstar.christmas"))
                .icon(() -> new ItemStack(TREE_STAR))
                .entries((context, entries) -> ALL.forEach(entries::add))
                .build());
    }
}
