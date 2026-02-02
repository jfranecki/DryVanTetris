package com.justin;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Trailer trailer = new Trailer();

        try (Scanner scanner = new Scanner(System.in)) {
            if (scanner.hasNextLine()) {
                String input = scanner.nextLine();
                if (input != null && !input.trim().isEmpty()) {
                    parseInput(input.trim(), trailer);
                    System.out.println(trailer.getMaxHeight());
                } else {
                    System.out.println(0);
                }
            }
        } catch (Exception e) {
            System.err.println("Error reading input: " + e.getMessage());
        }
    }

    public static void parseInput(String input, Trailer trailer) {

        int column;
        char shape;

        String[] inputSequence = input.split(",");

        for (String sequence : inputSequence) {
            column = Character.getNumericValue(sequence.charAt(0));
            shape = sequence.charAt(1);
            trailer.dropShape(shape, column);
        }

    }

}