package com.faboslav.friendsandfoes.beekeeperhut.platform.forge;

import com.faboslav.friendsandfoes.beekeeperhut.registry.RegistryProvider;
import com.faboslav.friendsandfoes.beekeeperhut.registry.forge.ForgeRegistryProvider;
import net.minecraft.core.Registry;

public final class RegistryPlatform implements com.faboslav.friendsandfoes.beekeeperhut.platform.RegistryPlatform
{
	@Override
	public <T> RegistryProvider<T> create(Registry<T> registry, String namespace) {
		return new ForgeRegistryProvider<>(registry, namespace);
	}
}
