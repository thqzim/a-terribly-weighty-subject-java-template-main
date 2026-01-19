package org.example;

import java.text.DecimalFormat;

public class Converter {

  // converting ounces to pounds
  public String toPounds (int ounces) {
    double pounds = ounces / 16.0;
    DecimalFormat df = new DecimalFormat("0.0000");

    String formatted = df.format(pounds);
    String unit = (pounds == 1.0) ? "lb" : "lbs";

    return formatted + " " + unit;
  }

  // converting ounces to lbs and oz
  public String toPoundsAndOunces(int ounces) {
    int lbs = ounces / 16;
    int oz = ounces % 16;
    
    String unit = (lbs == 1) ? "lb" : "lbs";

    return lbs + " " + unit + " " + oz + " oz";
  }

  // converting pounds + ounces values to total ounces
  public String toOunces(int pounds, int ounces) {
    int total = pounds * 16 + ounces;
    return total + " oz";
  }
}
