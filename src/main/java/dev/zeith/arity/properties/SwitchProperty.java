package dev.zeith.arity.properties;

import java.util.Objects;

public class SwitchProperty<T>
		implements IProperty<T>
{
	private final IProperty<? extends IProperty<? extends T>> selector;
	
	private IProperty<? extends T> selected;
	private long selectorRevision;
	private long selectedRevision;
	
	private T value;
	private long revision;
	private boolean initialized;
	
	public SwitchProperty(
			IProperty<? extends IProperty<? extends T>> selector
	)
	{
		this.selector = Objects.requireNonNull(selector);
	}
	
	@Override
	public synchronized T get()
	{
		IProperty<? extends T> current = Objects.requireNonNull(
				selector.get(),
				"Selected property cannot be null"
		);
		
		T newValue = current.get();
		
		long newSelectorRevision = selector.getRevision();
		long newSelectedRevision = current.getRevision();
		
		boolean dirty = !initialized
				|| selected != current
				|| selectorRevision != newSelectorRevision
				|| selectedRevision != newSelectedRevision;
		
		if(dirty)
		{
			if(!initialized || !Objects.equals(value, newValue))
			{
				value = newValue;
				++revision;
			}
			
			selected = current;
			selectorRevision = newSelectorRevision;
			selectedRevision = newSelectedRevision;
			initialized = true;
		}
		
		return value;
	}
	
	public IProperty<? extends T> getSelected()
	{
		get();
		return selected;
	}
	
	@Override
	public synchronized long getRevision()
	{
		get();
		return revision;
	}
}