package dev.zeith.arity.gen;

import java.util.Locale;
import java.util.stream.*;

public interface ITTypeGen
{
	default String getSubpackage()
	{
		return null;
	}
	
	String genClassname(String... args);
	
	String genClass(String rootPackage, String clsPackage, String clsName, String... args);
	
	default String genUtilityClassName()
	{
		return null;
	}
	
	default String genUtilityClass(String rootPackage, String clsPackage, String clsName, String... args)
	{
		return null;
	}
	
	default String joinArgs(String... args)
	{
		return String.join(", ", args);
	}
	
	default String joinArgsLower(String... args)
	{
		return joinArgs(args).toLowerCase(Locale.ROOT);
	}
	
	default String joinArgsUpper(String... args)
	{
		return joinArgs(args).toUpperCase(Locale.ROOT);
	}
	
	default String joinArgsSuperUpper(String... args)
	{
		return Stream.of(args)
		             .map(s -> "? super " + s.toUpperCase(Locale.ROOT))
		             .collect(Collectors.joining(", "));
	}
	
	default String joinParameters(String... args)
	{
		return Stream.of(args)
		             .map(s -> s.toUpperCase(Locale.ROOT) + " " + s.toLowerCase(Locale.ROOT))
		             .collect(Collectors.joining(", "));
	}
	
	default String[] subArgs(int start, String... args)
	{
		return subArgs(start, args.length - start, args);
	}
	
	default String[] subArgs(int offset, int length, String... args)
	{
		var args2 = new String[length];
		System.arraycopy(args, offset, args2, 0, length);
		return args2;
	}
}