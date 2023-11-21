package org.zeith.libs.tuples.consumers;


import java.util.function.BiConsumer;
import java.util.Objects;

@FunctionalInterface
public interface Consumer2<A, B>
		extends BiConsumer<A, B>
{
	@Override
	void accept(A a, B b);

	default Consumer2<A, B> andThen(Consumer2<? super A, ? super B> after)
	{
		Objects.requireNonNull(after);
		return (a, b) ->
		{
			accept(a, b);
			after.accept(a, b);
		};
	}

	default Consumer1<B> constL(A a)
	{
		return (b) -> accept(a, b);
	}

	default Consumer1<A> constR(B b)
	{
		return (a) -> accept(a, b);
	}
}