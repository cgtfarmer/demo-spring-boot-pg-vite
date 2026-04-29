package com.cgtfarmer.demo.entity;

import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

  private UUID id;

  private String firstName;

  private String lastName;

  private int age;

  private float weight;

  private boolean smoker;
}
