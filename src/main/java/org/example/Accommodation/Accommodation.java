package org.example.Accommodation;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Accommodation {
  private long id;
  private String type;
  private String bedType;
  private int maxGuests;
  private String description;
  private double value;
  private String season;

}
