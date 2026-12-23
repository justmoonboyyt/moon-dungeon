package net.justmoonboy.moon_dungeon.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.justmoonboy.moon_dungeon.MoonDungeon;
import net.justmoonboy.moon_dungeon.block.ModBlocks;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.Unbreakable;

public class ModItems {
    public static Item register(Item item, String id) {
        ResourceLocation itemID = ResourceLocation.fromNamespaceAndPath(MoonDungeon.MOD_ID, id);

        Item registeredItem = Registry.register(BuiltInRegistries.ITEM, itemID, item);

        return registeredItem;
    }

    public static final ResourceKey<CreativeModeTab> CUSTOM_ITEM_GROUP_KEY = ResourceKey.create(BuiltInRegistries.CREATIVE_MODE_TAB.key(), ResourceLocation.fromNamespaceAndPath(MoonDungeon.MOD_ID, "item_group"));
    public static final CreativeModeTab CUSTOM_ITEM_GROUP = FabricItemGroup.builder()
            .icon(() -> new ItemStack(ModBlocks.MOON_ROCK))
            .title(Component.translatable("itemGroup.moon_dungeon"))
            .build();

    public static final Item EARTHSHINE_DAGGER = register(
            new SwordItem(Tiers.NETHERITE,
                    new Item.Properties()
                            .attributes(SwordItem.createAttributes(Tiers.NETHERITE, 0, -2.0F))
                            .component(DataComponents.UNBREAKABLE, new Unbreakable(true))
            ), "earthshine_dagger"
    );

    public static void initialize() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, CUSTOM_ITEM_GROUP_KEY, CUSTOM_ITEM_GROUP);

        ItemGroupEvents.modifyEntriesEvent(CUSTOM_ITEM_GROUP_KEY).register(itemGroup -> {
            itemGroup.accept(ModBlocks.MOON_ROCK.asItem());
            itemGroup.accept(ModItems.EARTHSHINE_DAGGER);
        });
    }
}
