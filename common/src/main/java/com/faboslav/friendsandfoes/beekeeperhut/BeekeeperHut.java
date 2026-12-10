package com.faboslav.friendsandfoes.beekeeperhut;

import com.faboslav.friendsandfoes.beekeeperhut.init.BeekeeperHutStructureProcessorTypes;
import com.faboslav.friendsandfoes.beekeeperhut.platform.PlatformHooks;
import net.minecraft.resources.Identifier;

@SuppressWarnings({"deprecation", "removal"})
public final class BeekeeperHut
{
	public static final String MOD_ID = "beekeeperhut";

	public static Identifier makeID(String path) {
		//? if >=1.21 {
		return Identifier.tryBuild(
			MOD_ID,
			path
		);
		//?} else {
		/*return new Identifier(
			MOD_ID,
			path
		);
		*///?}
	}

	public static void init() {
		PlatformHooks.PROCESSOR_TYPES.init();
		BeekeeperHutStructureProcessorTypes.STRUCTURE_PROCESSOR.init();
	}
}
