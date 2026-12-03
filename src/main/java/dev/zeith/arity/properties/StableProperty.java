package dev.zeith.arity.properties;

public final class StableProperty<T>
		implements IProperty<T>
{
	private final T value;
	
	public StableProperty(T value)
	{
		this.value = value;
	}
	
	@Override
	public T get()
	{
		return value;
	}
	
	@Override
	public long getRevision()
	{
		return 0L;
	}
}