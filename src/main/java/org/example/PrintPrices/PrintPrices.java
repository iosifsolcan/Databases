package org.example.PrintPrices;

import org.example.Accommodation.Accommodation;

import java.util.List;

public class PrintPrices {

  public void printPrices(List<Accommodation> list) {
    System.out.println();
    System.out.println("Type || Price || Season");
    list.stream()
        .forEach(
            accommodation ->
                System.out.println(
                    accommodation.getType()
                        + " "
                        + accommodation.getValue()
                        + " "
                        + accommodation.getSeason()));
  }
}
