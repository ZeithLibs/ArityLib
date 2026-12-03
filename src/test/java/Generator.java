import dev.zeith.arity.Tuples;
import dev.zeith.arity.gen.ITTypeGen;
import dev.zeith.arity.gen.impl.*;

import java.io.*;
import java.nio.file.*;

import static dev.zeith.arity.gen.TupleLibGenHelper.KEYS;

public class Generator
{
	public static void main(String[] unused)
	{
		String rootPackage = Tuples.class.getPackage().getName();
		File dir = Path.of("src", "test", "java", rootPackage.replace('.', File.separatorChar)).toFile();
		if(!dir.isDirectory())
		{
			System.err.println("Path " + dir.getAbsolutePath() + " does not exist. Not good.");
			return;
		}
		
		final ITTypeGen[] gens = {
				new TFunctionGenerator(),
				new TConsumerGenerator(),
				new TPredicateGenerator(),
				new TDerivedPropertyGenerator()
		};
		
		for(ITTypeGen gen : gens)
		{
			var sp = gen.getSubpackage();
			File subDir = sp != null ? new File(dir, sp) : dir;
			if(!subDir.isDirectory()) subDir.mkdirs();
			
			String pkg = rootPackage;
			if(sp != null) pkg += "." + sp;
			
			for(int i = 1; i <= KEYS.length; i++)
			{
				String[] args = gen.subArgs(0, i, KEYS);
				var name = gen.genClassname(args);
				var cls = gen.genClass(rootPackage, pkg, name, args);
				if(cls == null || cls.isBlank()) continue;
				try
				{
					Files.writeString(subDir.toPath().resolve(name + ".java"), cls);
				} catch(IOException e)
				{
					e.printStackTrace();
					return;
				}
			}
			
			String utilCN = gen.genUtilityClassName();
			genUtil:
			if(utilCN != null)
			{
				String utilCls = gen.genUtilityClass(rootPackage, rootPackage, utilCN, KEYS.clone());
				if(utilCls == null) break genUtil;
				
				try
				{
					Files.writeString(dir.toPath().resolve(utilCN + ".java"), utilCls);
				} catch(IOException e)
				{
					e.printStackTrace();
					return;
				}
			}
		}
	}
}