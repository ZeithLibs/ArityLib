package org.zeith.libs.tuples.gen.impl;

import org.zeith.libs.tuples.gen.ITTypeGen;

import java.util.*;

public class TPredicateGenerator
		implements ITTypeGen
{
	@Override
	public String getSubpackage()
	{
		return "predicates";
	}
	
	@Override
	public String genClassname(String... args)
	{
		return "Predicate" + args.length;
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
			importOpt = "\n\nimport java.util.function.Predicate;";
			extendsOpt = "\n\t\textends Predicate<%s>".formatted(upper);
			overrideOpt = "\n\t@Override";
		}
		else if(args.length == 2)
		{
			importOpt = "\n\nimport java.util.function.BiPredicate;";
			extendsOpt = "\n\t\textends BiPredicate<%s>".formatted(upper);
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
					boolean test(%s);
					
					default %s<%s> and(%s<%s> other)
					{
						Objects.requireNonNull(other);
						return (%s) -> test(%s) && other.test(%s);
					}
					
					default %s<%s> negate()
					{
						return (%s) -> !test(%s);
					}
					
					default %s<%s> or(%s<%s> other)
					{
						Objects.requireNonNull(other);
						return (%s) -> test(%s) || other.test(%s);
					}%s
				}""".formatted(clsPackage,
				importOpt,
				clsName, upper, extendsOpt,
				overrideOpt,
				params,
				clsName, upper, clsName, joinArgsSuperUpper(args), lower, lower, lower,
				clsName, upper, lower, lower,
				clsName, upper, clsName, joinArgsSuperUpper(args), lower, lower, lower,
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
							return (%s) -> test(%s, %s);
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
							return (%s) -> test(%s, %s);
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