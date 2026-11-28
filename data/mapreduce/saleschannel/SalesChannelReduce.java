package org.mbds.hadoop.saleschannel;       
import org.apache.hadoop.io.Text;                        
import org.apache.hadoop.io.DoubleWritable;                  
import org.apache.hadoop.mapreduce.Reducer;               
import java.util.Iterator;                                
import java.util.Locale;

import javax.naming.Context;

import java.io.IOException;   

import org.mbds.hadoop.saleschannel.writable.SalesChannelValue;

public class SalesChannelReduce extends Reducer<Text, SalesChannelValue, Text, Text> {
    
    @Override
    public void reduce(Text key, Iterable<SalesChannelValue> values, Context context) throws IOException, InterruptedException 
	{
		Iterator<SalesChannelValue> i=values.iterator();          // parcourt tous les 1 reçus pour ce mot
		
        int unitSoldOfflineSum = 0;
        double totalRevenueOfflineSum = 0.0;
        int unitSoldOnlineSum = 0;
        double totalRevenueOnlineSum = 0.0;

		while(i.hasNext()) 
        {
            SalesChannelValue value = i.next();
            unitSoldOfflineSum += value.getUnitSoldOffline();
            totalRevenueOfflineSum += value.getTotalRevenueOffline();
            unitSoldOnlineSum += value.getUnitSoldOnline();
            totalRevenueOnlineSum += value.getTotalRevenueOnline();
        }

        // Formater les montants avec 2 décimales
        String outputValue = String.format(
            Locale.US, "%d\t%.2f\t%d\t%.2f", 
            unitSoldOfflineSum, totalRevenueOfflineSum, 
            unitSoldOnlineSum, totalRevenueOnlineSum
        );

        context.write(key, new Text(outputValue));  // écrit « mot <tab> somme » dans part-r-00000
    }
}
