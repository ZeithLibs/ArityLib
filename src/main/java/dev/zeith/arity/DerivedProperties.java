package dev.zeith.arity;

import dev.zeith.arity.functions.*;
import dev.zeith.arity.properties.*;

import java.util.*;
import java.util.function.Consumer;

public class DerivedProperties
{
	public static <A, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, Function1<A, TYPE> computer)
	{
		return new DerivedProperty<>(
				List.of(a),
				() -> computer.apply(a.get())
		);
	}
	
	public static <A, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, Function1<A, TYPE> computer, Consumer<TYPE> destructor)
	{
		return new DerivedProperty<>(
				List.of(a),
				() -> computer.apply(a.get()),
				destructor
		);
	}
	
	public static <A, B, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, Function2<A, B, TYPE> computer)
	{
		return new DerivedProperty<>(
				List.of(a, b),
				() -> computer.apply(a.get(), b.get())
		);
	}
	
	public static <A, B, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, Function2<A, B, TYPE> computer, Consumer<TYPE> destructor)
	{
		return new DerivedProperty<>(
				List.of(a, b),
				() -> computer.apply(a.get(), b.get()),
				destructor
		);
	}
	
	public static <A, B, C, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, Function3<A, B, C, TYPE> computer)
	{
		return new DerivedProperty<>(
				List.of(a, b, c),
				() -> computer.apply(a.get(), b.get(), c.get())
		);
	}
	
	public static <A, B, C, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, Function3<A, B, C, TYPE> computer, Consumer<TYPE> destructor)
	{
		return new DerivedProperty<>(
				List.of(a, b, c),
				() -> computer.apply(a.get(), b.get(), c.get()),
				destructor
		);
	}
	
	public static <A, B, C, D, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, Function4<A, B, C, D, TYPE> computer)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get())
		);
	}
	
	public static <A, B, C, D, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, Function4<A, B, C, D, TYPE> computer, Consumer<TYPE> destructor)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get()),
				destructor
		);
	}
	
	public static <A, B, C, D, E, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, Function5<A, B, C, D, E, TYPE> computer)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get())
		);
	}
	
	public static <A, B, C, D, E, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, Function5<A, B, C, D, E, TYPE> computer, Consumer<TYPE> destructor)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get()),
				destructor
		);
	}
	
	public static <A, B, C, D, E, F, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, Function6<A, B, C, D, E, F, TYPE> computer)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get())
		);
	}
	
	public static <A, B, C, D, E, F, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, Function6<A, B, C, D, E, F, TYPE> computer, Consumer<TYPE> destructor)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get()),
				destructor
		);
	}
	
	public static <A, B, C, D, E, F, G, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, Function7<A, B, C, D, E, F, G, TYPE> computer)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get())
		);
	}
	
	public static <A, B, C, D, E, F, G, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, Function7<A, B, C, D, E, F, G, TYPE> computer, Consumer<TYPE> destructor)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get()),
				destructor
		);
	}
	
	public static <A, B, C, D, E, F, G, H, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, Function8<A, B, C, D, E, F, G, H, TYPE> computer)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get())
		);
	}
	
	public static <A, B, C, D, E, F, G, H, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, Function8<A, B, C, D, E, F, G, H, TYPE> computer, Consumer<TYPE> destructor)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get()),
				destructor
		);
	}
	
	public static <A, B, C, D, E, F, G, H, I, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, IProperty<I> i, Function9<A, B, C, D, E, F, G, H, I, TYPE> computer)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h, i),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get(), i.get())
		);
	}
	
	public static <A, B, C, D, E, F, G, H, I, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, IProperty<I> i, Function9<A, B, C, D, E, F, G, H, I, TYPE> computer, Consumer<TYPE> destructor)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h, i),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get(), i.get()),
				destructor
		);
	}
	
	public static <A, B, C, D, E, F, G, H, I, J, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, IProperty<I> i, IProperty<J> j, Function10<A, B, C, D, E, F, G, H, I, J, TYPE> computer)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h, i, j),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get(), i.get(), j.get())
		);
	}
	
	public static <A, B, C, D, E, F, G, H, I, J, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, IProperty<I> i, IProperty<J> j, Function10<A, B, C, D, E, F, G, H, I, J, TYPE> computer, Consumer<TYPE> destructor)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h, i, j),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get(), i.get(), j.get()),
				destructor
		);
	}
	
	public static <A, B, C, D, E, F, G, H, I, J, K, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, IProperty<I> i, IProperty<J> j, IProperty<K> k, Function11<A, B, C, D, E, F, G, H, I, J, K, TYPE> computer)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h, i, j, k),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get(), i.get(), j.get(), k.get())
		);
	}
	
	public static <A, B, C, D, E, F, G, H, I, J, K, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, IProperty<I> i, IProperty<J> j, IProperty<K> k, Function11<A, B, C, D, E, F, G, H, I, J, K, TYPE> computer, Consumer<TYPE> destructor)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h, i, j, k),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get(), i.get(), j.get(), k.get()),
				destructor
		);
	}
	
	public static <A, B, C, D, E, F, G, H, I, J, K, L, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, IProperty<I> i, IProperty<J> j, IProperty<K> k, IProperty<L> l, Function12<A, B, C, D, E, F, G, H, I, J, K, L, TYPE> computer)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h, i, j, k, l),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get(), i.get(), j.get(), k.get(), l.get())
		);
	}
	
	public static <A, B, C, D, E, F, G, H, I, J, K, L, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, IProperty<I> i, IProperty<J> j, IProperty<K> k, IProperty<L> l, Function12<A, B, C, D, E, F, G, H, I, J, K, L, TYPE> computer, Consumer<TYPE> destructor)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h, i, j, k, l),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get(), i.get(), j.get(), k.get(), l.get()),
				destructor
		);
	}
	
	public static <A, B, C, D, E, F, G, H, I, J, K, L, M, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, IProperty<I> i, IProperty<J> j, IProperty<K> k, IProperty<L> l, IProperty<M> m, Function13<A, B, C, D, E, F, G, H, I, J, K, L, M, TYPE> computer)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h, i, j, k, l, m),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get(), i.get(), j.get(), k.get(), l.get(), m.get())
		);
	}
	
	public static <A, B, C, D, E, F, G, H, I, J, K, L, M, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, IProperty<I> i, IProperty<J> j, IProperty<K> k, IProperty<L> l, IProperty<M> m, Function13<A, B, C, D, E, F, G, H, I, J, K, L, M, TYPE> computer, Consumer<TYPE> destructor)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h, i, j, k, l, m),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get(), i.get(), j.get(), k.get(), l.get(), m.get()),
				destructor
		);
	}
	
	public static <A, B, C, D, E, F, G, H, I, J, K, L, M, N, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, IProperty<I> i, IProperty<J> j, IProperty<K> k, IProperty<L> l, IProperty<M> m, IProperty<N> n, Function14<A, B, C, D, E, F, G, H, I, J, K, L, M, N, TYPE> computer)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h, i, j, k, l, m, n),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get(), i.get(), j.get(), k.get(), l.get(), m.get(), n.get())
		);
	}
	
	public static <A, B, C, D, E, F, G, H, I, J, K, L, M, N, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, IProperty<I> i, IProperty<J> j, IProperty<K> k, IProperty<L> l, IProperty<M> m, IProperty<N> n, Function14<A, B, C, D, E, F, G, H, I, J, K, L, M, N, TYPE> computer, Consumer<TYPE> destructor)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h, i, j, k, l, m, n),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get(), i.get(), j.get(), k.get(), l.get(), m.get(), n.get()),
				destructor
		);
	}
	
	public static <A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, IProperty<I> i, IProperty<J> j, IProperty<K> k, IProperty<L> l, IProperty<M> m, IProperty<N> n, IProperty<O> o, Function15<A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, TYPE> computer)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h, i, j, k, l, m, n, o),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get(), i.get(), j.get(), k.get(), l.get(), m.get(), n.get(), o.get())
		);
	}
	
	public static <A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, IProperty<I> i, IProperty<J> j, IProperty<K> k, IProperty<L> l, IProperty<M> m, IProperty<N> n, IProperty<O> o, Function15<A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, TYPE> computer, Consumer<TYPE> destructor)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h, i, j, k, l, m, n, o),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get(), i.get(), j.get(), k.get(), l.get(), m.get(), n.get(), o.get()),
				destructor
		);
	}
	
	public static <A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, IProperty<I> i, IProperty<J> j, IProperty<K> k, IProperty<L> l, IProperty<M> m, IProperty<N> n, IProperty<O> o, IProperty<P> p, Function16<A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, TYPE> computer)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get(), i.get(), j.get(), k.get(), l.get(), m.get(), n.get(), o.get(), p.get())
		);
	}
	
	public static <A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, IProperty<I> i, IProperty<J> j, IProperty<K> k, IProperty<L> l, IProperty<M> m, IProperty<N> n, IProperty<O> o, IProperty<P> p, Function16<A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, TYPE> computer, Consumer<TYPE> destructor)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get(), i.get(), j.get(), k.get(), l.get(), m.get(), n.get(), o.get(), p.get()),
				destructor
		);
	}
	
	public static <A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, IProperty<I> i, IProperty<J> j, IProperty<K> k, IProperty<L> l, IProperty<M> m, IProperty<N> n, IProperty<O> o, IProperty<P> p, IProperty<Q> q, Function17<A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, TYPE> computer)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get(), i.get(), j.get(), k.get(), l.get(), m.get(), n.get(), o.get(), p.get(), q.get())
		);
	}
	
	public static <A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, IProperty<I> i, IProperty<J> j, IProperty<K> k, IProperty<L> l, IProperty<M> m, IProperty<N> n, IProperty<O> o, IProperty<P> p, IProperty<Q> q, Function17<A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, TYPE> computer, Consumer<TYPE> destructor)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get(), i.get(), j.get(), k.get(), l.get(), m.get(), n.get(), o.get(), p.get(), q.get()),
				destructor
		);
	}
	
	public static <A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, IProperty<I> i, IProperty<J> j, IProperty<K> k, IProperty<L> l, IProperty<M> m, IProperty<N> n, IProperty<O> o, IProperty<P> p, IProperty<Q> q, IProperty<R> r, Function18<A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, TYPE> computer)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get(), i.get(), j.get(), k.get(), l.get(), m.get(), n.get(), o.get(), p.get(), q.get(), r.get())
		);
	}
	
	public static <A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, IProperty<I> i, IProperty<J> j, IProperty<K> k, IProperty<L> l, IProperty<M> m, IProperty<N> n, IProperty<O> o, IProperty<P> p, IProperty<Q> q, IProperty<R> r, Function18<A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, TYPE> computer, Consumer<TYPE> destructor)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get(), i.get(), j.get(), k.get(), l.get(), m.get(), n.get(), o.get(), p.get(), q.get(), r.get()),
				destructor
		);
	}
	
	public static <A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, IProperty<I> i, IProperty<J> j, IProperty<K> k, IProperty<L> l, IProperty<M> m, IProperty<N> n, IProperty<O> o, IProperty<P> p, IProperty<Q> q, IProperty<R> r, IProperty<S> s, Function19<A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, TYPE> computer)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get(), i.get(), j.get(), k.get(), l.get(), m.get(), n.get(), o.get(), p.get(), q.get(), r.get(), s.get())
		);
	}
	
	public static <A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, IProperty<I> i, IProperty<J> j, IProperty<K> k, IProperty<L> l, IProperty<M> m, IProperty<N> n, IProperty<O> o, IProperty<P> p, IProperty<Q> q, IProperty<R> r, IProperty<S> s, Function19<A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, TYPE> computer, Consumer<TYPE> destructor)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get(), i.get(), j.get(), k.get(), l.get(), m.get(), n.get(), o.get(), p.get(), q.get(), r.get(), s.get()),
				destructor
		);
	}
	
	public static <A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, IProperty<I> i, IProperty<J> j, IProperty<K> k, IProperty<L> l, IProperty<M> m, IProperty<N> n, IProperty<O> o, IProperty<P> p, IProperty<Q> q, IProperty<R> r, IProperty<S> s, IProperty<T> t, Function20<A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, TYPE> computer)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get(), i.get(), j.get(), k.get(), l.get(), m.get(), n.get(), o.get(), p.get(), q.get(), r.get(), s.get(), t.get())
		);
	}
	
	public static <A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, IProperty<I> i, IProperty<J> j, IProperty<K> k, IProperty<L> l, IProperty<M> m, IProperty<N> n, IProperty<O> o, IProperty<P> p, IProperty<Q> q, IProperty<R> r, IProperty<S> s, IProperty<T> t, Function20<A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, TYPE> computer, Consumer<TYPE> destructor)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get(), i.get(), j.get(), k.get(), l.get(), m.get(), n.get(), o.get(), p.get(), q.get(), r.get(), s.get(), t.get()),
				destructor
		);
	}
	
	public static <A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, IProperty<I> i, IProperty<J> j, IProperty<K> k, IProperty<L> l, IProperty<M> m, IProperty<N> n, IProperty<O> o, IProperty<P> p, IProperty<Q> q, IProperty<R> r, IProperty<S> s, IProperty<T> t, IProperty<U> u, Function21<A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, TYPE> computer)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t, u),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get(), i.get(), j.get(), k.get(), l.get(), m.get(), n.get(), o.get(), p.get(), q.get(), r.get(), s.get(), t.get(), u.get())
		);
	}
	
	public static <A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, IProperty<I> i, IProperty<J> j, IProperty<K> k, IProperty<L> l, IProperty<M> m, IProperty<N> n, IProperty<O> o, IProperty<P> p, IProperty<Q> q, IProperty<R> r, IProperty<S> s, IProperty<T> t, IProperty<U> u, Function21<A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, TYPE> computer, Consumer<TYPE> destructor)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t, u),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get(), i.get(), j.get(), k.get(), l.get(), m.get(), n.get(), o.get(), p.get(), q.get(), r.get(), s.get(), t.get(), u.get()),
				destructor
		);
	}
	
	public static <A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, V, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, IProperty<I> i, IProperty<J> j, IProperty<K> k, IProperty<L> l, IProperty<M> m, IProperty<N> n, IProperty<O> o, IProperty<P> p, IProperty<Q> q, IProperty<R> r, IProperty<S> s, IProperty<T> t, IProperty<U> u, IProperty<V> v, Function22<A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, V, TYPE> computer)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t, u, v),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get(), i.get(), j.get(), k.get(), l.get(), m.get(), n.get(), o.get(), p.get(), q.get(), r.get(), s.get(), t.get(), u.get(), v.get())
		);
	}
	
	public static <A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, V, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, IProperty<I> i, IProperty<J> j, IProperty<K> k, IProperty<L> l, IProperty<M> m, IProperty<N> n, IProperty<O> o, IProperty<P> p, IProperty<Q> q, IProperty<R> r, IProperty<S> s, IProperty<T> t, IProperty<U> u, IProperty<V> v, Function22<A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, V, TYPE> computer, Consumer<TYPE> destructor)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t, u, v),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get(), i.get(), j.get(), k.get(), l.get(), m.get(), n.get(), o.get(), p.get(), q.get(), r.get(), s.get(), t.get(), u.get(), v.get()),
				destructor
		);
	}
	
	public static <A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, V, W, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, IProperty<I> i, IProperty<J> j, IProperty<K> k, IProperty<L> l, IProperty<M> m, IProperty<N> n, IProperty<O> o, IProperty<P> p, IProperty<Q> q, IProperty<R> r, IProperty<S> s, IProperty<T> t, IProperty<U> u, IProperty<V> v, IProperty<W> w, Function23<A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, V, W, TYPE> computer)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t, u, v, w),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get(), i.get(), j.get(), k.get(), l.get(), m.get(), n.get(), o.get(), p.get(), q.get(), r.get(), s.get(), t.get(), u.get(), v.get(), w.get())
		);
	}
	
	public static <A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, V, W, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, IProperty<I> i, IProperty<J> j, IProperty<K> k, IProperty<L> l, IProperty<M> m, IProperty<N> n, IProperty<O> o, IProperty<P> p, IProperty<Q> q, IProperty<R> r, IProperty<S> s, IProperty<T> t, IProperty<U> u, IProperty<V> v, IProperty<W> w, Function23<A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, V, W, TYPE> computer, Consumer<TYPE> destructor)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t, u, v, w),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get(), i.get(), j.get(), k.get(), l.get(), m.get(), n.get(), o.get(), p.get(), q.get(), r.get(), s.get(), t.get(), u.get(), v.get(), w.get()),
				destructor
		);
	}
	
	public static <A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, V, W, X, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, IProperty<I> i, IProperty<J> j, IProperty<K> k, IProperty<L> l, IProperty<M> m, IProperty<N> n, IProperty<O> o, IProperty<P> p, IProperty<Q> q, IProperty<R> r, IProperty<S> s, IProperty<T> t, IProperty<U> u, IProperty<V> v, IProperty<W> w, IProperty<X> x, Function24<A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, V, W, X, TYPE> computer)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t, u, v, w, x),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get(), i.get(), j.get(), k.get(), l.get(), m.get(), n.get(), o.get(), p.get(), q.get(), r.get(), s.get(), t.get(), u.get(), v.get(), w.get(), x.get())
		);
	}
	
	public static <A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, V, W, X, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, IProperty<I> i, IProperty<J> j, IProperty<K> k, IProperty<L> l, IProperty<M> m, IProperty<N> n, IProperty<O> o, IProperty<P> p, IProperty<Q> q, IProperty<R> r, IProperty<S> s, IProperty<T> t, IProperty<U> u, IProperty<V> v, IProperty<W> w, IProperty<X> x, Function24<A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, V, W, X, TYPE> computer, Consumer<TYPE> destructor)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t, u, v, w, x),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get(), i.get(), j.get(), k.get(), l.get(), m.get(), n.get(), o.get(), p.get(), q.get(), r.get(), s.get(), t.get(), u.get(), v.get(), w.get(), x.get()),
				destructor
		);
	}
	
	public static <A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, V, W, X, Y, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, IProperty<I> i, IProperty<J> j, IProperty<K> k, IProperty<L> l, IProperty<M> m, IProperty<N> n, IProperty<O> o, IProperty<P> p, IProperty<Q> q, IProperty<R> r, IProperty<S> s, IProperty<T> t, IProperty<U> u, IProperty<V> v, IProperty<W> w, IProperty<X> x, IProperty<Y> y, Function25<A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, V, W, X, Y, TYPE> computer)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t, u, v, w, x, y),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get(), i.get(), j.get(), k.get(), l.get(), m.get(), n.get(), o.get(), p.get(), q.get(), r.get(), s.get(), t.get(), u.get(), v.get(), w.get(), x.get(), y.get())
		);
	}
	
	public static <A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, V, W, X, Y, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, IProperty<I> i, IProperty<J> j, IProperty<K> k, IProperty<L> l, IProperty<M> m, IProperty<N> n, IProperty<O> o, IProperty<P> p, IProperty<Q> q, IProperty<R> r, IProperty<S> s, IProperty<T> t, IProperty<U> u, IProperty<V> v, IProperty<W> w, IProperty<X> x, IProperty<Y> y, Function25<A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, V, W, X, Y, TYPE> computer, Consumer<TYPE> destructor)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t, u, v, w, x, y),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get(), i.get(), j.get(), k.get(), l.get(), m.get(), n.get(), o.get(), p.get(), q.get(), r.get(), s.get(), t.get(), u.get(), v.get(), w.get(), x.get(), y.get()),
				destructor
		);
	}
	
	public static <A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, V, W, X, Y, Z, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, IProperty<I> i, IProperty<J> j, IProperty<K> k, IProperty<L> l, IProperty<M> m, IProperty<N> n, IProperty<O> o, IProperty<P> p, IProperty<Q> q, IProperty<R> r, IProperty<S> s, IProperty<T> t, IProperty<U> u, IProperty<V> v, IProperty<W> w, IProperty<X> x, IProperty<Y> y, IProperty<Z> z, Function26<A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, V, W, X, Y, Z, TYPE> computer)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t, u, v, w, x, y, z),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get(), i.get(), j.get(), k.get(), l.get(), m.get(), n.get(), o.get(), p.get(), q.get(), r.get(), s.get(), t.get(), u.get(), v.get(), w.get(), x.get(), y.get(), z.get())
		);
	}
	
	public static <A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, V, W, X, Y, Z, TYPE> DerivedProperty<TYPE> of(IProperty<A> a, IProperty<B> b, IProperty<C> c, IProperty<D> d, IProperty<E> e, IProperty<F> f, IProperty<G> g, IProperty<H> h, IProperty<I> i, IProperty<J> j, IProperty<K> k, IProperty<L> l, IProperty<M> m, IProperty<N> n, IProperty<O> o, IProperty<P> p, IProperty<Q> q, IProperty<R> r, IProperty<S> s, IProperty<T> t, IProperty<U> u, IProperty<V> v, IProperty<W> w, IProperty<X> x, IProperty<Y> y, IProperty<Z> z, Function26<A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, V, W, X, Y, Z, TYPE> computer, Consumer<TYPE> destructor)
	{
		return new DerivedProperty<>(
				List.of(a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t, u, v, w, x, y, z),
				() -> computer.apply(a.get(), b.get(), c.get(), d.get(), e.get(), f.get(), g.get(), h.get(), i.get(), j.get(), k.get(), l.get(), m.get(), n.get(), o.get(), p.get(), q.get(), r.get(), s.get(), t.get(), u.get(), v.get(), w.get(), x.get(), y.get(), z.get()),
				destructor
		);
	}
}