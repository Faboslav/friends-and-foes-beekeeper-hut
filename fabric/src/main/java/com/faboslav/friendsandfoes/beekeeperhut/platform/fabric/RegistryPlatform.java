package com.faboslav.friendsandfoes.beekeeperhut.platform.fabric;

import com.faboslav.friendsandfoes.beekeeperhut.registry.RegistryProvider;
import com.faboslav.friendsandfoes.beekeeperhut.registry.fabric.FabricRegistryProvider;
import net.minecraft.core.Registry;

public final class RegistryPlatform implements com.faboslav.friendsandfoes.beekeeperhut.platform.RegistryPlatform
{
	@Override
	public <T> RegistryProvider<T> create(Registry<T> registry, String namespace) {
		return new FabricRegistryProvider<>(registry, namespace);
	}
}
