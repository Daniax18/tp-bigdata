package org.mbds.hadoop.saleschannel.writable;  

import org.apache.hadoop.io.Writable;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

public class SalesChannelValue implements Writable {
    
    private int unitSoldOffline;
    private double totalRevenueOffline;
    private int unitSoldOnline;
    private double totalRevenueOnline;

    public SalesChannelValue() {
        // Default constructor for deserialization
    }

    public SalesChannelValue(int unitSold, double totalRevenue, boolean isOnlineSale) {
        if (isOnlineSale) {
            this.setUnitSoldOnline(unitSold);
            this.setTotalRevenueOnline(totalRevenue);
            this.setUnitSoldOffline(0);
            this.setTotalRevenueOffline(0.0);
        } else {
            this.setUnitSoldOffline(unitSold);
            this.setTotalRevenueOffline(totalRevenue);
            this.setUnitSoldOnline(0);
            this.setTotalRevenueOnline(0.0);
        }
    }

    @Override
    public void write(DataOutput out) throws IOException {
        out.writeInt(this.getUnitSoldOffline());
        out.writeDouble(this.getTotalRevenueOffline());
        out.writeInt(this.getUnitSoldOnline());
        out.writeDouble(this.getTotalRevenueOnline());
    }

    @Override
    public void readFields(DataInput in) throws IOException {
        this.setUnitSoldOffline(in.readInt());
        this.setTotalRevenueOffline(in.readDouble());
        this.setUnitSoldOnline(in.readInt());
        this.setTotalRevenueOnline(in.readDouble());
    }

    public void setUnitSoldOffline(int unitSoldOffline) {
        this.unitSoldOffline = unitSoldOffline;
    }

    public void setTotalRevenueOffline(double totalRevenueOffline) {
        this.totalRevenueOffline = totalRevenueOffline;
    }

    public void setUnitSoldOnline(int unitSoldOnline) {
        this.unitSoldOnline = unitSoldOnline;
    }

    public void setTotalRevenueOnline(double totalRevenueOnline) {
        this.totalRevenueOnline = totalRevenueOnline;
    }

    public int getUnitSoldOffline() {
        return unitSoldOffline;
    }

    public double getTotalRevenueOffline() {
        return totalRevenueOffline;
    }

    public int getUnitSoldOnline() {
        return unitSoldOnline;
    }

    public double getTotalRevenueOnline() {
        return totalRevenueOnline;
    }
}
