package com.demo;

import java.util.Optional;

public class StringProcessor {

    public Optional<String> process(String input) {
        if (input.length() > 10) {
            input += " -> this had more than 10 chars";
        }

        if (input.startsWith("Why")) {
            input += ", and it was probably a question";
        }

        if (input.contains("<secret>")) {
            return Optional.empty();
        } else {
            return Optional.of(input);
        }
    }
}
