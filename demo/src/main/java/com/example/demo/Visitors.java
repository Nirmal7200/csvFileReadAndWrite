package com.example.demo;

import com.opencsv.bean.CsvBindByPosition;
import lombok.Data;

@Data
public class Visitors {

    @CsvBindByPosition(position = 0)
    private String index;

    @CsvBindByPosition(position = 1)
    private String userId;

    @CsvBindByPosition(position = 2)
    private String firstName;

    @CsvBindByPosition(position = 3)
    private String lastName;

    @CsvBindByPosition(position = 4)
    private String sex;

    @CsvBindByPosition(position = 5)
    private String email;

    @CsvBindByPosition(position = 6)
    private String phone;

    @CsvBindByPosition(position = 7)
    private String dateOfBirth;

    @CsvBindByPosition(position = 8)
    private String jobTitle;
}
