package com.badri.springvalidation.validation.service;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class ProfanityDictionary {

    private final Set<String> badWords;

    public ProfanityDictionary() {
        this.badWords = load("profanity/badWordsList.txt");
    }

    public boolean containsBadWord(String token) {
        return badWords.contains(token);
    }

    private Set<String> load(String path) {
        try (var is = new ClassPathResource(path).getInputStream();
             var reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {

            return reader.lines()
                    .map(String::trim)
                    .filter(line -> !line.isBlank())
                    .map(String::toLowerCase)
                    .collect(Collectors.toUnmodifiableSet());
        } catch (Exception e) {
            throw new IllegalArgumentException("Cannot load bad words from: " + path, e);
        }
    }
}
