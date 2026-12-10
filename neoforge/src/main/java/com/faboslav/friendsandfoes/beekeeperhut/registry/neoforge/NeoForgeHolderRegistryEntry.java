package com.faboslav.friendsandfoes.beekeeperhut.registry.neoforge;

import com.faboslav.friendsandfoes.beekeeperhut.registry.HolderRegistryEntry;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.registries.DeferredHolder;

public final class NeoForgeHolderRegistryEntry<T> implements HolderRegistryEntry<T>
{
	private final DeferredHolder<T, T> holder;

	public NeoForgeHolderRegistryEntry(DeferredHolder<T, T> holder) {
		this.holder = holder;
	}

	@Override
	public Holder<T> holder() {
		return this.holder;
	}

	@Override
	public Identifier getId() {
		return this.holder.getId();
	}
}
