package com.faboslav.friendsandfoes.beekeeperhut.platform;

import com.faboslav.friendsandfoes.beekeeperhut.registry.RegistryProvider;
import net.minecraft.core.Registry;

public interface RegistryPlatform
{
	<T> RegistryProvider<T> create(Registry<T> registry, String namespace);
}
