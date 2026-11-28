package org.mbds.hadoop.saleschannel;        

import org.apache.hadoop.fs.Path;                           
import org.apache.hadoop.mapreduce.Job;                     
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;   
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat; 
import org.apache.hadoop.conf.Configuration;              
import org.apache.hadoop.util.GenericOptionsParser;

import org.apache.hadoop.io.Text;                          
import org.apache.hadoop.io.DoubleWritable;  

import org.mbds.hadoop.saleschannel.writable.SalesChannelValue;

public class SalesChannel {
    public static void main(String[] args) throws Exception 
	{
		Configuration conf=new Configuration();            
		String[] ourArgs=new GenericOptionsParser(conf, args).getRemainingArgs();
		Job job=Job.getInstance(conf, "saleschannel"); 

		job.setJarByClass(SalesChannel.class);                   
		job.setMapperClass(SalesChannelMap.class);               
		job.setReducerClass(SalesChannelReduce.class);            

		// Types de sortie du Mapper
		job.setMapOutputKeyClass(Text.class);
		job.setMapOutputValueClass(SalesChannelValue.class);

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
