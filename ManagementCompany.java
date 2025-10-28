/*
 * Class: CMSC203
 * Instructor: Huseyin Aygun
 * Due: 10/27/2025
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: Hudson Jones
 */

import java.text.DecimalFormat;

public class ManagementCompany {

    // Constants
    public static final int MAX_PROPERTY = 5;
    public static final int MGMT_WIDTH = 10;
    public static final int MGMT_DEPTH = 10;

    // Attributes
    private String name;
    private String taxID;
    private double mgmFeePer; // percentage (0–100)
    private Property[] properties;
    private Plot plot;
    private int numberOfProperties;

    // Constructors
    public ManagementCompany() {
        this("", "", 0.0, 0, 0, MGMT_WIDTH, MGMT_DEPTH);
    }

    public ManagementCompany(String name, String taxID, double mgmFeePer) {
        this(name, taxID, mgmFeePer, 0, 0, MGMT_WIDTH, MGMT_DEPTH);
    }

    public ManagementCompany(String name, String taxID, double mgmFeePer,
                             int x, int y, int width, int depth) {
        this.name = name;
        this.taxID = taxID;
        this.mgmFeePer = mgmFeePer;
        this.properties = new Property[MAX_PROPERTY];
        this.plot = new Plot(x, y, width, depth);
        this.numberOfProperties = 0;
    }

    public ManagementCompany(ManagementCompany otherCompany) {
        if (otherCompany == null) {
            this.name = "";
            this.taxID = "";
            this.mgmFeePer = 0.0;
            this.plot = new Plot(0, 0, MGMT_WIDTH, MGMT_DEPTH);
            this.properties = new Property[MAX_PROPERTY];
            this.numberOfProperties = 0;
        } else {
            this.name = otherCompany.name;
            this.taxID = otherCompany.taxID;
            this.mgmFeePer = otherCompany.mgmFeePer;
            this.plot = new Plot(otherCompany.plot);
            this.properties = new Property[MAX_PROPERTY];
            for (int i = 0; i < otherCompany.numberOfProperties; i++) {
                this.properties[i] = new Property(otherCompany.properties[i]);
            }
            this.numberOfProperties = otherCompany.numberOfProperties;
        }
    }

    // Getters
    public String getName() { return name; }
    public String getTaxID() { return taxID; }
    public double getMgmFeePer() { return mgmFeePer; }
    public Plot getPlot() { return new Plot(plot); }
    public Property[] getProperties() { return properties.clone(); }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setTaxID(String taxID) { this.taxID = taxID; }
    public void setMgmFeePer(double mgmFeePer) { this.mgmFeePer = mgmFeePer; }

    // Core Methods
    public int addProperty(Property property) {
        if (property == null) return -2;
        if (isPropertiesFull()) return -1;
        if (!plot.encompasses(property.getPlot())) return -3;
        for (int i = 0; i < numberOfProperties; i++) {
            if (properties[i] != null &&
                properties[i].getPlot().overlaps(property.getPlot())) {
                return -4;
            }
        }
        properties[numberOfProperties] = new Property(property);
        numberOfProperties++;
        return numberOfProperties - 1;
    }

    public int addProperty(String name, String city, double rent, String owner) {
        return addProperty(new Property(name, city, rent, owner));
    }

    public int addProperty(String name, String city, double rent, String owner,
                           int x, int y, int width, int depth) {
        return addProperty(new Property(name, city, rent, owner, x, y, width, depth));
    }

     // Calculates the total rent for all properties.
    public double getTotalRent() {
        double total = 0.0;
        for (int i = 0; i < numberOfProperties; i++) {
            if (properties[i] != null) {
                total += properties[i].getRentAmount();
            }
        }
        return total;
    }

     // Returns the property with the highest rent.
    public Property getHighestRentPropperty() {
        if (numberOfProperties == 0) return null;
        int highestIndex = 0;
        for (int i = 1; i < numberOfProperties; i++) {
            if (properties[i].getRentAmount() >
                properties[highestIndex].getRentAmount()) {
                highestIndex = i;
            }
        }
        return new Property(properties[highestIndex]);
    }

     // Removes the last property in the array.
    public void removeLastProperty() {
        if (numberOfProperties > 0) {
            properties[numberOfProperties - 1] = null;
            numberOfProperties--;
        }
    }

     // Checks if property list is full.
    public boolean isPropertiesFull() {
        return numberOfProperties >= MAX_PROPERTY;
    }

     // Returns how many properties the company currently manages.
    public int getPropertiesCount() {
        return numberOfProperties;
    }

     // Validates the management fee percentage.
    public boolean isMangementFeeValid() {
        return mgmFeePer >= 0 && mgmFeePer <= 100;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("List of the properties for ").append(name)
          .append(", taxID: ").append(taxID).append("\n");
        sb.append("______________________________________________________\n");
        for (int i = 0; i < numberOfProperties; i++) {
            sb.append(properties[i].toString()).append("\n");
        }
        sb.append("______________________________________________________\n\n");
        double fee = getTotalRent() * (mgmFeePer / 100.0);
        DecimalFormat df = new DecimalFormat("#0.00");
        sb.append(" total management Fee: ").append(df.format(fee)).append("\n");
        return sb.toString();
    }
}
