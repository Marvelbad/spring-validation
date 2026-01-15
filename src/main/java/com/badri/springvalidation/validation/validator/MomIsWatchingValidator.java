package com.badri.springvalidation.validation.validator;

import com.badri.springvalidation.validation.constraint.MomIsWatching;
import com.badri.springvalidation.validation.service.ProfanityDictionary;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.text.Normalizer;
import java.util.regex.Pattern;

public class MomIsWatchingValidator implements ConstraintValidator<MomIsWatching, String> {

    private static final Pattern NON_LETTER = Pattern.compile("[^\\p{L}\\p{Nd}]+");

    private final ProfanityDictionary dictionary;

    public MomIsWatchingValidator(ProfanityDictionary dictionary) {
        this.dictionary = dictionary;
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.isBlank()) return true;

        String normalized = normalize(value);
        String[] tokens = NON_LETTER.split(normalized);

        for (String token : tokens) {
            if (!token.isBlank() && dictionary.containsBadWord(token)) {
                return false;
            }
        }

        return true;
    }

    private String normalize(String s) {
        String lower = s.toLowerCase();
        String n = Normalizer.normalize(lower, Normalizer.Form.NFKC);
        return n.replace('ё', 'е');
    }
}
