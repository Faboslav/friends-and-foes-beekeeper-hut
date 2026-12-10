package com.faboslav.friendsandfoes.beekeeperhut.platform.neoforge;

import com.faboslav.friendsandfoes.beekeeperhut.registry.RegistryProvider;
import com.faboslav.friendsandfoes.beekeeperhut.registry.neoforge.NeoForgeRegistryProvider;
import net.minecraft.core.Registry;

public final class RegistryPlatform implements com.faboslav.friendsandfoes.beekeeperhut.platform.RegistryPlatform
{
	@Override
	public <T> RegistryProvider<T> create(Registry<T> registry, String namespace) {
		return new NeoForgeRegistryProvider<>(registry, namespace);
	}
}
