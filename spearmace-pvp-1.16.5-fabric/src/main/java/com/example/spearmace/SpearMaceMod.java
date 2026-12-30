package com.example.spearmace;

import com.example.spearmace.entity.WindChargeEntity;
import com.example.spearmace.item.SpearMaceItem;
import com.example.spearmace.item.WindChargeItem;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ToolMaterials;
import net.minecraft.util.Identifier;
import net.minecraft.util.registry.Registry;

public class SpearMaceMod implements ModInitializer {
    public static final String MOD_ID = "spearmace";

    // الأدوات الأساسية
    public static final Item SPEAR_MACE = new SpearMaceItem(
            ToolMaterials.NETHERITE,
            6,
            -2.6F,
            new Item.Settings().group(ItemGroup.COMBAT).fireproof()
    );

    public static final Item WIND_CHARGE = new WindChargeItem(
            new Item.Settings().group(ItemGroup.COMBAT).maxCount(64)
    );

    // مكونات الصناعة (Crafting Materials)
    public static final Item HEAVY_CORE = new Item(
            new Item.Settings().group(ItemGroup.MATERIALS).maxCount(16).fireproof()
    );

    public static final Item BREEZE_ROD = new Item(
            new Item.Settings().group(ItemGroup.MATERIALS).maxCount(64)
    );

    // كيان مقذوفة الـ Wind Charge
    public static final EntityType<WindChargeEntity> WIND_CHARGE_ENTITY = Registry.register(
            Registry.ENTITY_TYPE,
            new Identifier(MOD_ID, "wind_charge"),
            FabricEntityTypeBuilder.<WindChargeEntity>create(SpawnGroup.MISC, WindChargeEntity::new)
                    .dimensions(EntityDimensions.fixed(0.3125F, 0.3125F))
                    .trackRangeBlocks(4)
                    .trackedUpdateRate(10)
                    .build()
    );

    @Override
    public void onInitialize() {
        Registry.register(Registry.ITEM, new Identifier(MOD_ID, "spear_mace"), SPEAR_MACE);
        Registry.register(Registry.ITEM, new Identifier(MOD_ID, "wind_charge"), WIND_CHARGE);
        Registry.register(Registry.ITEM, new Identifier(MOD_ID, "heavy_core"), HEAVY_CORE);
        Registry.register(Registry.ITEM, new Identifier(MOD_ID, "breeze_rod"), BREEZE_ROD);
    }
}
