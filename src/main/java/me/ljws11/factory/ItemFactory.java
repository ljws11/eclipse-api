package me.ljws11.factory;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ToolMaterial;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

/**
 * A lightweight factory for quickly registering basic items and tools.
 * Supports creative tab placement and default tool properties.
 *
 * @since 0.1
 */
public class ItemFactory {
    private final String MOD_ID;

    public ItemFactory(String modID) {
        this.MOD_ID = modID;
    }

    private Item registerItem(String itemId, Item.Settings settings) {
        Identifier id = Identifier.of(MOD_ID, itemId);
        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, id);

        if (Registries.ITEM.contains(itemKey)) {
            throw new IllegalStateException("Item '" + id + "' is already registered!");
        }

        settings = settings.registryKey(itemKey);

        Item item = new Item(settings);

        return Registry.register(Registries.ITEM, itemKey, item);
    }

    public Item registerBasicItem(String itemId) {
        return registerItem(itemId, new Item.Settings());
    }

    public Item registerBasicItem(String itemId, Item.Settings settings) {
        return registerItem(itemId, settings);
    }

    public Item registerBasicItem(String itemId, RegistryKey<ItemGroup> group) {
        return registerBasicItem(itemId, group, null, new Item.Settings());
    }

    public Item registerBasicItem(String itemId, RegistryKey<ItemGroup> group, Item afterItem) {
        return registerBasicItem(itemId, group, afterItem, new Item.Settings());
    }

    public Item registerBasicItem(String itemId, RegistryKey<ItemGroup> group, Item.Settings settings) {
        return registerBasicItem(itemId, group, null, settings);
    }

    /**
     * Registers a simple item and adds it to the given creative group at an entrypoint plus settings.
     *
     * @param itemId The registry ID of the item.
     * @param group The creative item group.
     * @param afterItem Optional item to place this after.
     * @param settings Optional item settings.
     * @return The registered Item instance.
     */
    public Item registerBasicItem(String itemId, RegistryKey<ItemGroup> group, Item afterItem, Item.Settings settings) {
        Item item = registerItem(itemId, settings);
        ItemGroupEvents.modifyEntriesEvent(group).register(entries -> {
            if (afterItem != null) entries.addAfter(afterItem, item);
            else entries.add(item);
        });
        return item;
    }

    private Item registerTool(String itemId, String type, ToolMaterial material, Item.Settings settings) {
        Item item;
        switch (type.toLowerCase()) {
            case "sword" -> item = registerItem(itemId, settings.sword(material, 3.0F, -2.4F));
            case "pickaxe" -> item = registerItem(itemId, settings.pickaxe(material, 1.0F, -2.8F));
            case "axe" -> item = registerItem(itemId, settings.axe(material, 5.0F, -3.0F));
            case "shovel" -> item = registerItem(itemId, settings.shovel(material, 1.5F, -3.0F));
            case "hoe" -> item = registerItem(itemId, settings.hoe(material, -3.0F, 0.0F));
            default -> throw new IllegalArgumentException("Unknown Tool Type: " + type);
        }
        return item;
    }

    public Item registerDefaultTool(String itemId, String type, ToolMaterial material) {
        return registerTool(itemId, type, material, new Item.Settings());
    }

    public Item registerDefaultTool(String itemId, String type, ToolMaterial material, Item.Settings settings) {
        return registerTool(itemId, type, material, settings);
    }

    public Item registerDefaultTool(String itemId, String type, ToolMaterial material, RegistryKey<ItemGroup> group) {
        return registerDefaultTool(itemId, type, material, group, null, new Item.Settings());
    }

    public Item registerDefaultTool(String itemId, String type, ToolMaterial material, RegistryKey<ItemGroup> group, Item afterItem) {
        return registerDefaultTool(itemId, type, material, group, afterItem, new Item.Settings());
    }

    public Item registerDefaultTool(String itemId, String type, ToolMaterial material, RegistryKey<ItemGroup> group, Item.Settings settings) {
        return registerDefaultTool(itemId, type, material, group, null, settings);
    }

    /**
     * Registers a default tool and adds it to the given creative group at an entrypoint plus settings.
     *
     * @param itemId The registry ID of the item.
     * @param type The type of tool you want to make (sword, pickaxe, axe, shovel, or hoe).
     * @param material The tool material you want to use.
     * @param group The creative item group.
     * @param afterItem Optional item to place this after.
     * @param settings Optional item settings.
     * @return The registered Item instance.
     */
    public Item registerDefaultTool(String itemId, String type, ToolMaterial material, RegistryKey<ItemGroup> group, Item afterItem, Item.Settings settings) {
        Item item = registerTool(itemId, type, material, settings);
        ItemGroupEvents.modifyEntriesEvent(group).register(entries -> {
            if (afterItem != null) entries.addAfter(afterItem, item);
            else entries.add(item);
        });
        return item;
    }
}