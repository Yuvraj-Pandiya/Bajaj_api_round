package com.bfhl.service.impl;

import com.bfhl.dto.BfhlRequest;
import com.bfhl.dto.BfhlResponse;
import com.bfhl.service.BfhlService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    private static final String USER_ID = "yuvraj_pandiya_05022005";
    private static final String EMAIL = "yuvrajpandiya231280@acropolis.in";
    private static final String ROLL_NUMBER = "0827AL231155";

    @Override
    public BfhlResponse process(BfhlRequest request) {
        List<String> data = request.getData();

        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        int totalSum = 0;

        for (String item : data) {
            if (isNumeric(item)) {
                // Parse the number to determine odd/even and accumulate sum
                long number = Long.parseLong(item);
                totalSum += number;

                if (number % 2 == 0) {
                    evenNumbers.add(item);
                } else {
                    oddNumbers.add(item);
                }
            } else if (isAlphabetic(item)) {
                // Convert alphabetic strings to uppercase
                alphabets.add(item.toUpperCase());
            } else {
                // Anything that's not purely numeric or purely alphabetic
                specialCharacters.add(item);
            }
        }

        // Build the concat_string:
        // Step 1: Collect ALL individual alphabet characters from alphabetic strings
        //         (e.g. "ABCD" → A, B, C, D)
        // Step 2: Reverse the full list of characters
        // Step 3: Apply alternating caps starting from index 0 of the reversed list
        //         (index 0 = uppercase, index 1 = lowercase, index 2 = uppercase, ...)
        String concatString = buildConcatString(data);

        return BfhlResponse.builder()
                .isSuccess(true)
                .userId(USER_ID)
                .email(EMAIL)
                .rollNumber(ROLL_NUMBER)
                .oddNumbers(oddNumbers)
                .evenNumbers(evenNumbers)
                .alphabets(alphabets)
                .specialCharacters(specialCharacters)
                .sum(String.valueOf(totalSum))
                .concatString(concatString)
                .build();
    }

    /**
     * Builds the concat_string by:
     * 1. Collecting every individual alphabet character from all alphabetic strings in the input
     * 2. Reversing the collected list
     * 3. Applying alternating capitalisation (upper, lower, upper, lower, ...)
     */
    private String buildConcatString(List<String> data) {
        // Step 1: Collect individual alphabet characters from alphabetic strings
        List<Character> allChars = new ArrayList<>();
        for (String item : data) {
            if (isAlphabetic(item)) {
                for (char ch : item.toCharArray()) {
                    allChars.add(ch);
                }
            }
        }

        if (allChars.isEmpty()) {
            return "";
        }

        // Step 2: Reverse the list
        Collections.reverse(allChars);

        // Step 3: Apply alternating caps — index 0 is uppercase, index 1 is lowercase, etc.
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < allChars.size(); i++) {
            char ch = allChars.get(i);
            if (i % 2 == 0) {
                result.append(Character.toUpperCase(ch));
            } else {
                result.append(Character.toLowerCase(ch));
            }
        }

        return result.toString();
    }

    /**
     * Returns true if the string is purely numeric (digits only, possibly with a leading minus).
     * We treat only non-negative integers as "numeric" per the problem spec.
     */
    private boolean isNumeric(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        for (char ch : str.toCharArray()) {
            if (!Character.isDigit(ch)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Returns true if the string contains ONLY alphabetic letters (A-Z, a-z).
     */
    private boolean isAlphabetic(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        for (char ch : str.toCharArray()) {
            if (!Character.isLetter(ch)) {
                return false;
            }
        }
        return true;
    }
}
