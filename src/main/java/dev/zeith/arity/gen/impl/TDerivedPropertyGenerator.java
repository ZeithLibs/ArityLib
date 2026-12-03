package dev.zeith.arity.gen.impl;

import dev.zeith.arity.gen.ITTypeGen;

import java.util.Arrays;
import java.util.stream.Collectors;

public class TDerivedPropertyGenerator
		implements ITTypeGen
{
	@Override
	public String getSubpackage()
	{
		return "properties";
	}
	
	@Override
	public String genClassname(String... args)
	{
		return "DerivedProperty" + args.length;
	}
	
	@Override
	public String genClass(String rootPackage, String clsPackage, String clsName, String... args)
	{
		return null;
	}
	
	@Override
	public String genUtilityClassName()
	{
		return "DerivedProperties";
	}
	
	@Override
	public String genUtilityClass(String rootPackage, String clsPackage, String clsName, String... KEYS)
	{
		StringBuilder sb = new StringBuilder("""
				package %s;
				
				import %s.functions.*;
				import %s.%s.*;
				
				import java.util.*;
				import java.util.function.Consumer;
				
				public class %s
				{""".formatted(
				clsPackage,
				rootPackage,
				rootPackage,
				getSubpackage(),
				clsName
		));
		
		for(int i = 1; i <= KEYS.length; i++)
		{
			String[] args = subArgs(0, i, KEYS);
			
			String upper = joinArgsUpper(args);
			
			String properties = Arrays
					.stream(args)
					.map(arg -> "IProperty<" + arg.toUpperCase() + "> " + arg.toLowerCase())
					.collect(Collectors.joining(", "));
			
			String function = "Function" + args.length + "<" + upper + ", TYPE>";
			
			String parentList = Arrays
					.stream(args)
					.map(String::toLowerCase)
					.collect(Collectors.joining(", "));
			
			String values = Arrays
					.stream(args)
					.map(arg -> arg.toLowerCase() + ".get()")
					.collect(Collectors.joining(", "));
			
			sb.append("""
					
						public static <%s, TYPE> DerivedProperty<TYPE> of(%s, %s computer)
						{
							return new DerivedProperty<>(
									List.of(%s),
									() -> computer.apply(%s)
							);
						}
					
						public static <%s, TYPE> DerivedProperty<TYPE> of(%s, %s computer, Consumer<TYPE> destructor)
						{
							return new DerivedProperty<>(
									List.of(%s),
									() -> computer.apply(%s),
									destructor
							);
						}
					""".formatted(
					upper,
					properties,
					function,
					parentList,
					values,
					
					
					upper,
					properties,
					function,
					parentList,
					values
			));
		}
		
		return sb.append("}").toString();
	}
}