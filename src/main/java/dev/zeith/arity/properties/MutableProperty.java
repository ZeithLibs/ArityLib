package dev.zeith.arity.properties;

import java.util.Objects;

public class MutableProperty<T>
		implements IProperty<T>
{
	private T value;
	private long revision;
	
	public MutableProperty(T initialValue)
	{
		this.value = initialValue;
	}
	
	@Override
	public T get()
	{
		return value;
	}
	
	public void set(T value)
	{
		if(Objects.equals(this.value, value))
			return;
		
		this.value = value;
		++revision;
	}
	
	@Override
	public long getRevision()
	{
		return revision;
	}
}