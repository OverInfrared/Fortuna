package infrared.fortuna.resources;

import com.mojang.serialization.Lifecycle;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderSet;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Stream;

public final class PredicatePatchedProvider implements HolderLookup.Provider
{
    private final HolderLookup.Provider delegate;
    private final PredicateLookup predicateLookup = new PredicateLookup();

    private PredicatePatchedProvider(HolderLookup.Provider delegate)
    {
        this.delegate = delegate;
    }

    public static HolderLookup.Provider of(HolderLookup.Provider delegate)
    {
        if (delegate.lookup(Registries.PREDICATE).isPresent())
            return delegate;
        return new PredicatePatchedProvider(delegate);
    }

    @Override
    public Stream<ResourceKey<? extends Registry<?>>> listRegistryKeys()
    {
        return Stream.concat(delegate.listRegistryKeys(), Stream.of(Registries.PREDICATE));
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> Optional<? extends HolderLookup.RegistryLookup<T>> lookup(ResourceKey<? extends Registry<? extends T>> key)
    {
        if (Registries.PREDICATE.equals(key))
            return Optional.of((HolderLookup.RegistryLookup<T>) predicateLookup);
        return delegate.lookup(key);
    }

    private static final class PredicateLookup implements HolderLookup.RegistryLookup<LootItemCondition>
    {
        private final Map<ResourceKey<LootItemCondition>, Holder.Reference<LootItemCondition>> refs = new HashMap<>();

        @Override
        public ResourceKey<? extends Registry<? extends LootItemCondition>> key()
        {
            return Registries.PREDICATE;
        }

        @Override
        public Lifecycle registryLifecycle()
        {
            return Lifecycle.stable();
        }

        @Override
        public Optional<Holder.Reference<LootItemCondition>> get(ResourceKey<LootItemCondition> key)
        {
            return Optional.of(refs.computeIfAbsent(key, k -> Holder.Reference.createStandAlone(this, k)));
        }

        @Override
        public Optional<HolderSet.Named<LootItemCondition>> get(TagKey<LootItemCondition> key)
        {
            return Optional.empty();
        }

        @Override
        public Stream<Holder.Reference<LootItemCondition>> listElements()
        {
            return refs.values().stream();
        }

        @Override
        public Stream<HolderSet.Named<LootItemCondition>> listTags()
        {
            return Stream.empty();
        }
    }
}
