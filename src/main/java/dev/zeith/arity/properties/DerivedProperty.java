package dev.zeith.arity.properties;

import java.util.*;
import java.util.function.Supplier;

public class DerivedProperty<T>
		implements IProperty<T>
{
	private final List<IProperty<?>> parents;
	private final Supplier<T> computer;
	
	private long[] parentRevisions;
	
	private T value;
	private long revision;
	private boolean initialized;
	
	public DerivedProperty(
			List<? extends IProperty<?>> parents,
			Supplier<T> computer
	)
	{
		this.parents = List.copyOf(parents);
		this.computer = Objects.requireNonNull(computer);
	}
	
	@Override
	public T get()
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
		
		if(!initialized || !Objects.equals(value, newValue))
		{
			value = newValue;
			++revision;
		}
		
		parentRevisions = revisions;
		initialized = true;
	}
	
	@Override
	public long getRevision()
	{
		get();
		return revision;
	}
}