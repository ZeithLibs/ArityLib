package org.zeith.libs.tuples;

import java.util.stream.Stream;

public interface ITuple
{
	int arity();
	
	Stream<?> stream();
}