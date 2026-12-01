package com.adventofcode.notai.day1dustyshed;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.*;

@Service
public class Day1Service {

    public String solveDay1ChallengePart1(MultipartFile multipartFile) {
        List<Map.Entry<Integer, Integer>> frequencyMapAsList = getFrequencyMapAsList(multipartFile);
        frequencyMapAsList.sort(Collections.reverseOrder(Map.Entry.comparingByValue()));

        List<Map.Entry<Integer, Integer>> top3 = frequencyMapAsList.subList(0, 3);
        return String.format("Answer: %d", top3.stream().map(Map.Entry::getKey).reduce(1, (a, b) -> a * b));
    }

    public String solveDay1ChallengePart2(MultipartFile multipartFile) {
        List<Map.Entry<Integer, Integer>> frequencyMapAsList = getFrequencyMapAsList(multipartFile);
        frequencyMapAsList.sort(Map.Entry.comparingByValue());

        List<Map.Entry<Integer, Integer>> top3 = frequencyMapAsList.subList(0, 3);
        return String.format("Answer: %d", top3.stream().map(Map.Entry::getKey).reduce(1, (a, b) -> a * b));
    }

    private List<Map.Entry<Integer, Integer>> getFrequencyMapAsList(MultipartFile multipartFile) {
        Map<Integer, Integer> frequencyMap = new HashMap<>();

        try {
            InputStream inputStream = multipartFile.getInputStream();
            new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8)).lines()
                    .forEach(line -> {
                        var containerId = Integer.parseInt(line);
                        if (frequencyMap.containsKey(containerId)) {
                            frequencyMap.put(containerId, frequencyMap.get(containerId) + 1);
                        } else {
                            frequencyMap.put(containerId, 1);
                        }
                    });
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return new ArrayList<>(frequencyMap.entrySet());
    }
}
