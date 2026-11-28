package org.mbds.hadoop.salestype;                         

import org.apache.hadoop.io.Text;                        
import org.apache.hadoop.io.DoubleWritable;                  
import org.apache.hadoop.mapreduce.Reducer;               
import java.util.Iterator;                                
import java.util.Locale;

import javax.naming.Context;

import java.io.IOException;                            


public class SaleTypeReduce extends Reducer<Text, DoubleWritable, Text, Text> // types : <clé entrée, valeur entrée, clé sortie, valeur sortie>
{                                
	@Override           
  	public void reduce(Text key, Iterable<DoubleWritable> values, Context context) throws IOException, InterruptedException 
	{
		Iterator<DoubleWritable> i=values.iterator();          // parcourt tous les 1 reçus pour ce mot
		double sum=0;                                       
		while(i.hasNext())                                
			sum+=i.next().get();                      

		// Formater le montant avec 2 décimales
        String formatted = String.format(
            Locale.US, "%.2f", sum
        );
		
		context.write(key, new Text(formatted));  // écrit « mot <tab> somme » dans part-r-00000
  }
}