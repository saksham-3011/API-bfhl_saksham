package com.example.bfhl.model;

import java.util.List;

import lombok.Builder;
import lombok.Data;

@Data // Lombok annotation to generate getters, setters, equals, hashCode, and toString
@Builder // Lombok annotation to generate a builder pattern for easy object creation
public class BfhlResponse {
    private boolean is_success;
    private String user_id;
    private String email;
    private String roll_number;
    private List<String> odd_numbers;
    private List<String> even_numbers;
    private List<String> alphabets;
    private List<String> special_characters;
    private String sum; // Sum as a string
    private String concat_string;
    private String error; // For error messages
}