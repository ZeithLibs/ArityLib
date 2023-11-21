package org.zeith.libs.tuples.gen.impl;

import org.zeith.libs.tuples.gen.ITTypeGen;

import java.util.*;

public class TFunctionGenerator
		implements ITTypeGen
{
	@Override
	public String getSubpackage()
	{
		return "functions";
	}
	
	@Override
	public String genClassname(String... args)
	{
		return "Function" + args.length;
	}
	
	@Override
	public String genClass(String rootPackage, String clsPackage, String clsName, String... args)
	{
		var upper = joinArgsUpper(args);
		var lower = joinArgsLower(args);
		var params = joinParameters(args);
		var consumerType = "Consumer" + args.length;
		
		var extendsOpt = "";
		var overrideOpt = "";
		
		if(args.length == 1)
		{
			extendsOpt = "\n\t\textends Function<%s, RES>".formatted(upper);
			overrideOpt = "\n\t@Override";
		}
		else if(args.length == 2)
		{
			extendsOpt = "\n\t\textends BiFunction<%s, RES>".formatted(upper);
			overrideOpt = "\n\t@Override";
		}
		
		List<String> constL = new ArrayList<>(), constR = new ArrayList<>();
		constants(constL, constR, args);
		
		return """
				package %s;
				
				import java.util.function.*;
				
				import %s.consumers.%s;
				
				@FunctionalInterface
				public interface %s<%s, RES>%s
				{%s
					RES apply(%s);
					
					default <RES_MAPPED> %s<%s, RES_MAPPED> map(Function<RES, RES_MAPPED> mapper)
					{
						return (%s) -> mapper.apply(apply(%s));
					}
					
					default %s<%s> ignoreResult()
					{
						return this::apply;
					}%s
				}""".formatted(clsPackage,
				rootPackage, consumerType,
				clsName, upper, extendsOpt,
				overrideOpt,
				params,
				clsName, upper,
				lower, lower,
				consumerType, upper,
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
					default %s<%s, RES> constL(%s)
						{
							return (%s) -> apply(%s, %s);
						}""".formatted(
					genClassname(keysRev),
					upperRev,
					params,
					lowerRev,
					lower,
					lowerRev
			));
			
			constR.add("""
					default %s<%s, RES> constR(%s)
						{
							return (%s) -> apply(%s, %s);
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