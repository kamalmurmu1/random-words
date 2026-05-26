package com.example.randomwords.service;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
public class RandomWordService {

    private static final List<String> WORD_LIST = List.of(
            "apple", "banana", "cherry", "dragon", "elephant", "forest", "garden",
            "house", "island", "jacket", "keyboard", "landscape", "mountain", "notebook",
            "ocean", "palace", "quantum", "rainbow", "sunset", "thunder", "umbrella",
            "volcano", "whisper", "xylophone", "yellow", "zephyr", "algorithm", "butterfly",
            "crystal", "diamond", "eclipse", "fantastic", "gravity", "horizon", "incredible"
    );

    private final Random random = new Random();

    public List<String> generateRandomWords(int count) {
        if (count <= 0) {
            throw new IllegalArgumentException("Count must be greater than 0");
        }
        if (count > 1000) {
            throw new IllegalArgumentException("Count cannot exceed 1000");
        }

        List<String> randomWords = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            randomWords.add(WORD_LIST.get(random.nextInt(WORD_LIST.size())));
        }
        return randomWords;
    }

    public List<String> getAllWords() {
        return new ArrayList<>(WORD_LIST);
    }
}

