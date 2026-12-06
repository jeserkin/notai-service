package com.adventofcode.notai.day3foggyforest;

import com.adventofcode.notai.day3foggyforest.dto.ArtificialForest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.AbstractMap.SimpleEntry;

@Slf4j
@Service
public class Day3Service {

    private int forestWidth = 0;
    private int forestHeight = 0;

    public String solveChallengePart1(MultipartFile multipartFile) {
        Map<String, SimpleEntry<Integer, Integer>> allTrees = findAllTrees(multipartFile);

        Set<ArtificialForest> allTreeSquares = findAllTreeSquares(allTrees);
        return String.format("Answer: %d", allTreeSquares.size());
    }

    private Map<String, SimpleEntry<Integer, Integer>> findAllTrees(MultipartFile multipartFile) {
        HashMap<String, SimpleEntry<Integer, Integer>> treePositions = new HashMap<>();
        char TREE = '#';

        try {
            InputStream inputStream = multipartFile.getInputStream();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));

            int x = 0;
            int y = 0;
            for (String line : bufferedReader.lines().toArray(String[]::new)) {
                x = 0;
                for (int cell : line.chars().toArray()) {
                    log.debug("x: {}, y: {}, cell: {}", x, y, (char) cell);

                    if (cell == TREE) {
                        treePositions.put(String.format("%s:%s", x, y), new SimpleEntry<>(x, y));
                    }

                    x++;
                }
                y++;
            }

            forestWidth = x + 1;
            log.debug("Forest width: {}", forestWidth);

            forestHeight = y + 1;
            log.debug("Forest height: {}", forestHeight);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        log.debug("Tree positions: {}", treePositions);
        return treePositions;
    }

    private Set<ArtificialForest> findAllTreeSquares(Map<String, SimpleEntry<Integer, Integer>> trees) {
        Set<ArtificialForest> forestSquares = new HashSet<>();

        for (Map.Entry<String, SimpleEntry<Integer, Integer>> treeItem : trees.entrySet()) {
            SimpleEntry<Integer, Integer> tree = treeItem.getValue();
            Set<ArtificialForest> allTreeRelatedSquares = findAllTreeRelatedSquares(tree, trees);
            forestSquares.addAll(allTreeRelatedSquares);
        }

        return forestSquares;
    }

    private Set<ArtificialForest> findAllTreeRelatedSquares(SimpleEntry<Integer, Integer> tree, Map<String, SimpleEntry<Integer, Integer>> trees) {
        Set<ArtificialForest> treeSquares = new HashSet<>();

        int increment = 1;
        while (tree.getKey() + increment < forestWidth && tree.getValue() + increment < forestHeight) {
            var rightTree = new SimpleEntry<>(tree.getKey() + increment, tree.getValue());
            var downTree = new SimpleEntry<>(tree.getKey(), tree.getValue() + increment);
            var diagonalTree = new SimpleEntry<>(tree.getKey() + increment, tree.getValue() + increment);

            if (treeExists(rightTree, trees) && treeExists(downTree, trees) && treeExists(diagonalTree, trees)) {
                var foundForest = new ArtificialForest(
                        tree,
                        rightTree,
                        diagonalTree,
                        downTree
                );
                treeSquares.add(foundForest);
            }

            increment++;
        }

        return treeSquares;
    }

    private boolean treeExists(SimpleEntry<Integer, Integer> tree, Map<String, SimpleEntry<Integer, Integer>> trees) {
        return trees.containsKey(String.format("%s:%s", tree.getKey(), tree.getValue()));
    }
}
