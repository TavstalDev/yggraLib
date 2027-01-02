package com.github.TavstalDev.yggraLib.impl.v1_21_5.items;

import com.github.TavstalDev.yggraLib.bukkit.items.IItemStackAccessor;
import com.github.TavstalDev.yggraLib.bukkit.items.IRegistryAccessor;
import com.github.TavstalDev.yggraLib.bukkit.utils.AdventureUtils;
import net.kyori.adventure.text.Component;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.components.CustomModelDataComponent;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Implementation of ItemStackAccessor for Minecraft 1.21.5.
 */
public class ItemStackAccessor_1_21_5 implements IItemStackAccessor {

    private final IRegistryAccessor registryAccessor;

    /**
     * Creates a new ItemStackAccessor_1_21_5 instance.
     * @param registryAccessor the registryAccessor value
     */
    public ItemStackAccessor_1_21_5(IRegistryAccessor registryAccessor) {
        this.registryAccessor = registryAccessor;
    }

    /** {@inheritDoc} */
    @Override
    public @Nullable String getDisplayName(ItemStack itemStack) {
        if (!itemStack.hasItemMeta())
            return null;

        ItemMeta meta = itemStack.getItemMeta();
        if (!meta.hasDisplayName())
            return null;

        Component name = meta.displayName();
        if (name == null)
            return null;

        return AdventureUtils.toLegacy(name);
    }

    /** {@inheritDoc} */
    @Override
    public @Nullable Component getDisplayNameComp(ItemStack itemStack) {
        if (!itemStack.hasItemMeta())
            return null;

        ItemMeta meta = itemStack.getItemMeta();
        if (!meta.hasDisplayName())
            return null;

        return meta.displayName();
    }

    /** {@inheritDoc} */
    @Override
    public void setDisplayName(ItemStack itemStack, String displayName) {
        ItemMeta meta = itemStack.getItemMeta();
        if (displayName == null)
        {
            meta.displayName(null);
            return;
        }
        meta.displayName(AdventureUtils.parse(displayName, true));
        itemStack.setItemMeta(meta);
    }

    /** {@inheritDoc} */
    @Override
    public void setDisplayName(ItemStack itemStack, Component displayName) {
        ItemMeta meta = itemStack.getItemMeta();
        meta.displayName(displayName);
        itemStack.setItemMeta(meta);
    }

    /** {@inheritDoc} */
    @Override
    public List<String> getLore(ItemStack itemStack) {
        if (!itemStack.hasItemMeta())
            return null;

        ItemMeta meta = itemStack.getItemMeta();
        if (!meta.hasLore())
            return null;

        List<Component> comps = meta.lore();
        if (comps == null)
            return null;

        List<String> lore = new ArrayList<>();
        for (Component line : comps)
            lore.add(AdventureUtils.toLegacy(line));
        return lore;
    }

    /** {@inheritDoc} */
    @Override
    public List<Component> getLoreComp(ItemStack itemStack) {
        if (!itemStack.hasItemMeta())
            return null;

        ItemMeta meta = itemStack.getItemMeta();
        if (!meta.hasLore())
            return null;
        return meta.lore();
    }

    /** {@inheritDoc} */
    @Override
    public void setLore(ItemStack itemStack, List<String> lore) {
        ItemMeta meta = itemStack.getItemMeta();
        List<Component> loreList = new ArrayList<>();
        for (String line : lore) {
            loreList.add(AdventureUtils.parse(line, true));
        }
        meta.lore(loreList);
        itemStack.setItemMeta(meta);
    }

    /** {@inheritDoc} */
    @Override
    public void setLoreComp(ItemStack itemStack, List<Component> lore) {
        ItemMeta meta = itemStack.getItemMeta();
        meta.lore(lore);
        itemStack.setItemMeta(meta);
    }

    /** {@inheritDoc} */
    @Override
    public int getDurability(ItemStack itemStack) {
        ItemMeta meta = itemStack.getItemMeta();
        if (meta instanceof Damageable damageable) {
            return damageable.getDamage();
        }
        return -1;
    }

    /** {@inheritDoc} */
    @Override
    public void setDurability(ItemStack itemStack, int durability) {
        ItemMeta meta = itemStack.getItemMeta();
        if (meta instanceof Damageable damageable)
            damageable.setDamage(durability);
    }

    /** {@inheritDoc} */
    @Override
    public Map<String, Integer> getEnchants(ItemStack itemStack) {
        Map<String, Integer> enchantments = new HashMap<>();
        ItemMeta meta = itemStack.getItemMeta();
        for (Map.Entry<Enchantment, Integer> entry : meta.getEnchants().entrySet())
            enchantments.put(entry.getKey().getKey().asString(), entry.getValue());
        return enchantments;
    }

    /** {@inheritDoc} */
    @Override
    public void addEnchant(ItemStack itemStack, String name, int level) {
        Enchantment enchantment = registryAccessor.getEnchantment(name);
        if (enchantment == null)
            return;
        ItemMeta meta = itemStack.getItemMeta();
        meta.addEnchant(enchantment, level, true);
        itemStack.setItemMeta(meta);
    }

    /** {@inheritDoc} */
    @Override
    public void clearEnchants(ItemStack itemStack) {
        for (Map.Entry<Enchantment, Integer> entry : itemStack.getEnchantments().entrySet())
            itemStack.removeEnchantment(entry.getKey());
    }

    /** {@inheritDoc} */
    @Override
    public Set<ItemFlag> getHiddenFlags(ItemStack itemStack) {
        if (!itemStack.hasItemMeta())
            return Collections.emptySet();
        ItemMeta meta = itemStack.getItemMeta();
        return meta.getItemFlags();
    }

    /** {@inheritDoc} */
    @Override
    public void hideAllFlags(ItemStack itemStack) {
        ItemMeta meta = itemStack.getItemMeta();
        meta.addItemFlags(
                ItemFlag.HIDE_ATTRIBUTES,
                ItemFlag.HIDE_DESTROYS,
                ItemFlag.HIDE_ENCHANTS,
                ItemFlag.HIDE_PLACED_ON,
                ItemFlag.HIDE_UNBREAKABLE,
                ItemFlag.HIDE_ARMOR_TRIM,
                ItemFlag.HIDE_DYE,
                ItemFlag.HIDE_STORED_ENCHANTS
        );
        itemStack.setItemMeta(meta);
    }

    /** {@inheritDoc} */
    @Override
    public void hide(ItemStack itemStack, ItemFlag... flags) {
        ItemMeta meta = itemStack.getItemMeta();
        meta.addItemFlags(flags);
        itemStack.setItemMeta(meta);
    }

    /** {@inheritDoc} */
    @Override
    public Integer getAmount(ItemStack itemStack) {
        return itemStack.getAmount();
    }

    /** {@inheritDoc} */
    @Override
    public void setAmount(ItemStack itemStack, int amount) {
        itemStack.setAmount(amount);
    }

    /** {@inheritDoc} */
    @SuppressWarnings("UnstableApiUsage")
    @Override
    public Integer getCustomModelData(ItemStack itemStack) {
        if (!itemStack.hasItemMeta())
            return 0;

        ItemMeta meta = itemStack.getItemMeta();
        CustomModelDataComponent dataComponent = meta.getCustomModelDataComponent();
        return dataComponent.getFloats().getFirst().intValue();
    }

    /** {@inheritDoc} */
    @SuppressWarnings("UnstableApiUsage")
    @Override
    public void setCustomModelData(ItemStack itemStack, int customModelData) {
        ItemMeta meta = itemStack.getItemMeta();
        CustomModelDataComponent dataComponent = meta.getCustomModelDataComponent();
        List<Float> data = new ArrayList<>();
        data.add((float)customModelData);
        dataComponent.setFloats(data);
        meta.setCustomModelDataComponent(dataComponent);
        itemStack.setItemMeta(meta);
    }
}
