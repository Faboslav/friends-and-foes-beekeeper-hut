package com.faboslav.friendsandfoes.beekeeperhut.forge;

import com.faboslav.friendsandfoes.beekeeperhut.BeekeeperHut;
import net.minecraftforge.fml.common.Mod;

@Mod(BeekeeperHut.MOD_ID)
@SuppressWarnings({"all", "deprecated", "removal"})
public final class BeekeeperHutForge
{
	public BeekeeperHutForge() {
		BeekeeperHut.init();
	}
}
