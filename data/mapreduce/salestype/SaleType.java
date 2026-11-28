package org.mbds.hadoop.salestype;                          

import org.apache.hadoop.fs.Path;                           
import org.apache.hadoop.mapreduce.Job;                     
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;   
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat; 
import org.apache.hadoop.conf.Configuration;              
import org.apache.hadoop.util.GenericOptionsParser;    
import org.apache.hadoop.io.Text;                          
import org.apache.hadoop.io.DoubleWritable;                   


public class SaleType                                         
{
	public static void main(String[] args) throws Exception // point d'entrée appelé par « yarn jar »
	{
		Configuration conf=new Configuration();             // charge la configuration du cluster
		String[] ourArgs=new GenericOptionsParser(conf, args).getRemainingArgs();
		Job job=Job.getInstance(conf, "saletype"); // crée le job ; ce nom apparaît dans l'interface YARN (localhost:8088)

		job.setJarByClass(SaleType.class);                    // indique à YARN quel jar envoyer aux NodeManagers
		job.setMapperClass(SaleTypeMap.class);                // classe exécutée pendant la phase map
		job.setReducerClass(SaleTypeReduce.class);            // classe exécutée pendant la phase reduce

		// Types de sortie du Mapper
		job.setMapOutputKeyClass(Text.class);
		job.setMapOutputValueClass(DoubleWritable.class);

		// Types de sortie du Reducer
		job.setOutputKeyClass(Text.class);
		job.setOutputValueClass(Text.class);

		FileInputFormat.addInputPath(job, new Path(ourArgs[0]));   // 1er argument : fichier d'entrée dans HDFS (sales.csv)
		FileOutputFormat.setOutputPath(job, new Path(ourArgs[1])); // 2e argument : dossier de sortie dans HDFS ; il ne doit pas déjà exister

		if(job.waitForCompletion(true))                     // soumet le job à YARN, affiche la progression et attend la fin
			System.exit(0);                                 // succès : code retour 0
		System.exit(-1);                                    // échec : code retour -1
	}
}
