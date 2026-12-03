package dev.zeith.arity.properties;

import dev.zeith.arity.DerivedProperties;
import dev.zeith.arity.functions.Function2;

import java.util.List;
import java.util.function.*;

/**
 * An abstract implementation of a property that can provide values.
 * <p>
 * Its mutability is unknown and properties should derive from one another to recompute values properly.
 */
public interface IProperty<T>
		extends Supplier<T>
{
	/**
	 * Returns the current value.
	 *
	 * @return the property value
	 */
	@Override
	T get();
	
	/**
	 * Returns the revision at which this property last changed.
	 * <p>
	 * Revisions are monotonically increasing.
	 */
	long getRevision();
	
	default <R> DerivedProperty<R> map(Function<T, R> mapper)
	{
		return DerivedProperties.of(this, mapper::apply);
	}
	
	default <B, R> DerivedProperty<R> combine(IProperty<B> other, Function2<T, B, R> mapper)
	{
		return DerivedProperties.of(this, other, mapper);
	}
	
	static <T> StableProperty<T> immutable(T stableValue)
	{
		return new StableProperty<>(stableValue);
	}
	
	static <T> LazyProperty<T> lazyImmutable(Supplier<T> stableValue)
	{
		return new LazyProperty<>(stableValue);
	}
	
	static <T> MutableProperty<T> mutable(T stableValue)
	{
		return new MutableProperty<>(stableValue);
	}
	
	static <T> SwitchProperty<T> conditional(IProperty<Boolean> value, IProperty<T> onTrue, IProperty<T> onFalse)
	{
		return new SwitchProperty<>(value.map(b -> b ? onTrue : onFalse));
	}
	
	static <T> SwitchProperty<T> switching(IProperty<Integer> value, List<IProperty<T>> switches, IProperty<T> fallback)
	{
		return new SwitchProperty<>(value.map(b -> b >= 0 && b < switches.size() ? switches.get(b) : fallback));
	}
}