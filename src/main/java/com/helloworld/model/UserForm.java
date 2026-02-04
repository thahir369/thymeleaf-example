package com.helloworld.model;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserForm {

    private String name;

    private String email;

    private String password;

    private String gender;

    private String address;

    private boolean married;

    private String profession;

}
