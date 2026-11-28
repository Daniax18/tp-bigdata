package org.mbds.hadoop.salestype;                        

import org.apache.hadoop.mapreduce.Job;                     
import org.apache.hadoop.io.Text;                         
import org.apache.hadoop.io.DoubleWritable;                    
import java.util.StringTokenizer;

import javax.naming.Context;

import org.apache.hadoop.mapreduce.Mapper;                  
import java.io.IOException;                                 


public class SaleTypeMap extends Mapper<Object, Text, Text, DoubleWritable> 
{                                                          
	private static final DoubleWritable ONE=new DoubleWritable(1);

	protected void map(Object key, Text value, Context context) throws IOException, InterruptedException
	{
		String line = value.toString();

        if(line.startsWith("Region,Country,")) return ; // skip header line

        String[] fields = line.split(",");
        if(fields.length == 14)
        {
            String saleType = fields[2]; // Assuming Sale Type is the 3rd field (index 2)
            double saleAmount = Double.parseDouble(fields[11]); // Total Revenue is the 12th field (index 11)
            if(saleType != null && !saleType.isEmpty())
            {
                context.write(new Text(saleType),new DoubleWritable(saleAmount)); // Emit sale type and total revenue as DoubleWritable
            }
        }
	}
}
