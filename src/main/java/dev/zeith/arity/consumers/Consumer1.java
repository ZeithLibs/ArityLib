package dev.zeith.arity.consumers;


import java.util.Objects;
import java.util.function.Consumer;

@FunctionalInterface
public interface Consumer1<A>
		extends Consumer<A>
{
	@Override
	void accept(A a);

	default Consumer1<A> andThen(Consumer1<? super A> after)
	{
		Objects.requireNonNull(after);
		return (a) ->
		{
			accept(a);
			after.accept(a);
		};
	}
}