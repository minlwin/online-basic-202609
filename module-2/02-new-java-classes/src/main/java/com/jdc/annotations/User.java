package com.jdc.annotations;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    public enum Gender {
        Male, Female
    }

    private int id;

    @DefaultValue("No Name")
    private String name;
    private LocalDateTime dateOfBirth;
    private Gender gender;

}
