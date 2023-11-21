package org.zeith.libs.tuples.gen.impl;

import org.zeith.libs.tuples.gen.ITTypeGen;

import java.util.*;

public class TConsumerGenerator
		implements ITTypeGen
{
	@Override
	public String getSubpackage()
	{
		return "consumers";
	}
	
	@Override
	public String genClassname(String... args)
	{
		return "Consumer" + args.length;
	}
	
	@Override
	public String genClass(String rootPackage, String clsPackage, String clsName, String... args)
	{
		var upper = joinArgsUpper(args);
		var lower = joinArgsLower(args);
		var params = joinParameters(args);
		
		var extendsOpt = "";
		var overrideOpt = "";
		var importOpt = "";
		
		if(args.length == 1)
		{
			importOpt = "\n\nimport java.util.function.Consumer;";
			extendsOpt = "\n\t\textends Consumer<%s>".formatted(upper);
			overrideOpt = "\n\t@Override";
		}
		else if(args.length == 2)
		{
			importOpt = "\n\nimport java.util.function.BiConsumer;";
			extendsOpt = "\n\t\textends BiConsumer<%s>".formatted(upper);
			overrideOpt = "\n\t@Override";
		}
		
		List<String> constL = new ArrayList<>(), constR = new ArrayList<>();
		constants(constL, constR, args);
		
		return """
				package %s;
				%s
				import java.util.Objects;
				
				@FunctionalInterface
				public interface %s<%s>%s
				{%s
					void accept(%s);
					
					default %s<%s> andThen(%s<%s> after)
					{
						Objects.requireNonNull(after);
						return (%s) ->
						{
							accept(%s);
							after.accept(%s);
						};
					}%s
				}""".formatted(clsPackage,
				importOpt,
				clsName, upper, extendsOpt,
				overrideOpt,
				params,
				clsName, upper, clsName, joinArgsSuperUpper(args),
				lower,
				lower,
				lower,
				(constL.isEmpty() && constR.isEmpty() ? "" : """
						\n\n\t%s
						
						\t%s""".formatted(
						String.join("\n\t\n\t", constL),
						String.join("\n\t\n\t", constR)
				))
		);
	}
	
	public void constants(List<String> constL, List<String> constR, String... args)
	{
		for(int i = 1; i <= args.length; i++)
		{
			String[] keys = subArgs(0, i, args);
			String[] keysRev = subArgs(i, args);
			if(keysRev.length == 0) continue;
			
			var upper = joinArgsUpper(keys);
			var lower = joinArgsLower(keys);
			var params = joinParameters(keys);
			
			var upperRev = joinArgsUpper(keysRev);
			var lowerRev = joinArgsLower(keysRev);
			
			constL.add("""
					default %s<%s> constL(%s)
						{
							return (%s) -> accept(%s, %s);
						}""".formatted(
					genClassname(keysRev),
					upperRev,
					params,
					lowerRev,
					lower,
					lowerRev
			));
			
			constR.add("""
					default %s<%s> constR(%s)
						{
							return (%s) -> accept(%s, %s);
						}""".formatted(
					genClassname(keys),
					upper,
					joinParameters(keysRev),
					lower,
					lower,
					lowerRev
			));
		}
		
		Collections.reverse(constR);
	}
}