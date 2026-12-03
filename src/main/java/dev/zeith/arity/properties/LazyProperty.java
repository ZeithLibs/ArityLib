package dev.zeith.arity.properties;

import java.util.Objects;
import java.util.function.Supplier;

public class LazyProperty<T>
		implements IProperty<T>
{
	private final Supplier<T> supplier;
	
	private T value;
	private long revision;
	private boolean initialized;
	
	public LazyProperty(Supplier<T> supplier)
	{
		this.supplier = Objects.requireNonNull(supplier);
	}
	
	@Override
	public synchronized T get()
	{
		if(!initialized)
		{
			value = supplier.get();
			initialized = true;
			++revision;
		}
		
		return value;
	}
	
	public boolean isInitialized()
	{
		return initialized;
	}
	
	@Override
	public long getRevision()
	{
		return revision;
	}
}