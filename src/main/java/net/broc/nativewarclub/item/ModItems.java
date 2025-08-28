package net.broc.nativewarclub.item;

import net.broc.nativewarclub.NativeWarClub;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
    public static final Item CLUB_HEAD = registerItem("club_head", new Item(new Item.Settings()));

    public static final Item GUNSTOCK_CLUB = registerItem("gunstock_club",
            new SwordItem(ModToolMaterials.CLUB_HEAD, new Item.Settings().attributeModifiers(SwordItem.createAttributeModifiers((ToolMaterial) ModToolMaterials.CLUB_HEAD,3, (float) -2.4))));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(NativeWarClub.MOD_ID, name), item);

    }
    public static void registerModItems() {
        NativeWarClub.LOGGER.info("Registering Mod Items for " + NativeWarClub.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(CLUB_HEAD);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(entries -> entries.add(GUNSTOCK_CLUB));
    }

}

