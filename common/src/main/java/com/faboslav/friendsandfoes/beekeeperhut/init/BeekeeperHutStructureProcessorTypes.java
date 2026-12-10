package com.faboslav.friendsandfoes.beekeeperhut.init;

import com.faboslav.friendsandfoes.beekeeperhut.BeekeeperHut;
import com.faboslav.friendsandfoes.beekeeperhut.registry.RegistryProvider;
import com.faboslav.friendsandfoes.beekeeperhut.registry.RegistryProviders;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;

/**
 * @see StructureProcessorType
 */
public final class BeekeeperHutStructureProcessorTypes
{
	//? if >=26.2 {
	public static final RegistryProvider<MapCodec<? extends StructureProcessor>> STRUCTURE_PROCESSOR = RegistryProviders.create(BuiltInRegistries.STRUCTURE_PROCESSOR, BeekeeperHut.MOD_ID);
	//?} else {
	/*public static final RegistryProvider<StructureProcessorType<?>> STRUCTURE_PROCESSOR = RegistryProviders.create(BuiltInRegistries.STRUCTURE_PROCESSOR, BeekeeperHut.MOD_ID);
	*///?}

	private BeekeeperHutStructureProcessorTypes() {
	}
}
