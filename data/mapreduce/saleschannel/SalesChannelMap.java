package org.mbds.hadoop.saleschannel;   

import org.apache.hadoop.mapreduce.Job;                     
import org.apache.hadoop.io.Text;                         
import org.apache.hadoop.io.DoubleWritable;                    
import java.util.StringTokenizer;

import javax.naming.Context;

import org.apache.hadoop.mapreduce.Mapper;

import org.mbds.hadoop.saleschannel.writable.SalesChannelValue;

import java.io.IOException;    

public class SalesChannelMap extends Mapper<Object, Text, Text, SalesChannelValue> 
{           
    @Override                                               
    protected void map(Object key, Text value, Context context) throws IOException, InterruptedException
    {
        String line = value.toString();

        if(line.startsWith("Region,Country,")) return ; // skip header line

        String[] fields = line.split(",");
        if(fields.length == 14)
        {
            String saleType = fields[2];
            double saleAmount = Double.parseDouble(fields[11].trim()); 
            int unitSold = Integer.parseInt(fields[8].trim()); 
            boolean isOnlineSale = fields[3].equalsIgnoreCase("Online");

            context.write(new Text(saleType), new SalesChannelValue(unitSold, saleAmount, isOnlineSale));
        }
    }
    
}
