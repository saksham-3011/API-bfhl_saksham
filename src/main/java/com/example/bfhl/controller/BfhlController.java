package com.example.bfhl.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.bfhl.model.BfhlRequest;
import com.example.bfhl.model.BfhlResponse;

@RestController
public class BfhlController {

    private static final String YOUR_FULL_NAME = "john_doe"; 
    private static final String YOUR_EMAIL = "john@xyz.com";
    private static final String YOUR_ROLL_NUMBER = "ABCD123";
    private static final String YOUR_DOB = "17091999"; 

    @PostMapping("/bfhl")
    public ResponseEntity<BfhlResponse> processData(@RequestBody BfhlRequest request) {
        String userId = String.format("%s_%s", YOUR_FULL_NAME.toLowerCase(), YOUR_DOB);

        if (request == null || request.getData() == null) {
            return new ResponseEntity<>(
                    BfhlResponse.builder()
                            .is_success(false)
                            .user_id(userId)
                            .error("Input 'data' array is missing or null.")
                            .build(),
                    HttpStatus.BAD_REQUEST
            );
        }

        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        List<Character> allAlphabeticalCharsForConcatenation = new ArrayList<>(); 
        int numbersSum = 0;

        Pattern alphabetPattern = Pattern.compile("[a-zA-Z]+");
        Pattern numberPattern = Pattern.compile("\\d+"); 

        for (String item : request.getData()) {
            if (item == null || item.isEmpty()) {
                continue; 
            }

            Matcher numberMatcher = numberPattern.matcher(item);
            Matcher alphabetMatcher = alphabetPattern.matcher(item);

            if (numberMatcher.matches()) {
                try {
                    int num = Integer.parseInt(item);
                    numbersSum += num;
                    if (num % 2 == 0) {
                        evenNumbers.add(item);
                    } else {
                        oddNumbers.add(item);
                    }
                } catch (NumberFormatException e) {
                    specialCharacters.add(item); 
                }
            } else if (alphabetMatcher.matches()) {
                alphabets.add(item.toUpperCase());
                for (char c : item.toCharArray()) {
                    if (Character.isLetter(c)) {
                        allAlphabeticalCharsForConcatenation.add(Character.toUpperCase(c));
                    }
                }
            } else {
                specialCharacters.add(item);
                for (char c : item.toCharArray()) {
                    if (Character.isLetter(c)) {
                        allAlphabeticalCharsForConcatenation.add(Character.toUpperCase(c));
                    }
                }
            }
        }

        StringBuilder concatStringBuilder = new StringBuilder();
        for (int i = allAlphabeticalCharsForConcatenation.size() - 1; i >= 0; i--) {
            char currentChar = allAlphabeticalCharsForConcatenation.get(i);
            if ((allAlphabeticalCharsForConcatenation.size() - 1 - i) % 2 == 0) { 
                concatStringBuilder.append(Character.toUpperCase(currentChar));
            } else {
                concatStringBuilder.append(Character.toLowerCase(currentChar));
            }
        }
        String concatString = concatStringBuilder.toString();


        BfhlResponse response = BfhlResponse.builder()
                .is_success(true)
                .user_id(userId)
                .email(YOUR_EMAIL)
                .roll_number(YOUR_ROLL_NUMBER)
                .odd_numbers(oddNumbers)
                .even_numbers(evenNumbers)
                .alphabets(alphabets)
                .special_characters(specialCharacters)
                .sum(String.valueOf(numbersSum))
                .concat_string(concatString)
                .build();

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}