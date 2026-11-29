package com.alteredreality.registry;

import com.alteredreality.AlteredReality;
import com.alteredreality.world.LaboratoryBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> TYPES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, AlteredReality.MOD_ID);

    public static final RegistryObject<BlockEntityType<LaboratoryBlockEntity>> LABORATORY =
            TYPES.register("laboratory", () -> BlockEntityType.Builder.of(
                    LaboratoryBlockEntity::new, ModBlocks.LABORATORY_TABLE.get()).build(null));

    private ModBlockEntities() {}
}
