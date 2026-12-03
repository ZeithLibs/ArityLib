package dev.zeith.arity.properties;

import java.util.*;
import java.util.function.*;

public class DerivedProperty<T>
		implements IProperty<T>
{
	private final List<IProperty<?>> parents;
	private final Supplier<T> computer;
	private final Consumer<T> destructor;
	
	private long[] parentRevisions;
	
	private T value;
	private long revision;
	
	private boolean initialized;
	
	public DerivedProperty(
			List<? extends IProperty<?>> parents,
			Supplier<T> computer
	)
	{
		this(parents, computer, null);
	}
	
	public DerivedProperty(
			List<? extends IProperty<?>> parents,
			Supplier<T> computer,
			Consumer<T> destructor
	)
	{
		this.parents = List.copyOf(parents);
		this.computer = Objects.requireNonNull(computer);
		this.destructor = destructor;
	}
	
	@Override
	public synchronized T get()
	{
		boolean dirty = !initialized;
		
		if(!dirty)
		{
			for(int i = 0; i < parents.size(); i++)
			{
				if(parentRevisions[i] != parents.get(i).getRevision())
				{
					dirty = true;
					break;
				}
			}
		}
		
		if(dirty)
			recompute();
		
		return value;
	}
	
	protected void recompute()
	{
		T newValue = computer.get();
		
		long[] revisions = new long[parents.size()];
		
		for(int i = 0; i < parents.size(); i++)
			revisions[i] = parents.get(i).getRevision();
		
		T oldValue = value;
		boolean hadOldValue = initialized;
		
		if(!initialized || !Objects.equals(value, newValue))
		{
			value = newValue;
			++revision;
		}
		
		parentRevisions = revisions;
		initialized = true;
		
		// Dispose the previous instance if it was replaced.
		if(hadOldValue && oldValue != newValue && destructor != null)
			destructor.accept(oldValue);
	}
	
	@Override
	public synchronized long getRevision()
	{
		get();
		return revision;
	}
	
	public synchronized boolean isInitialized()
	{
		return initialized;
	}
}