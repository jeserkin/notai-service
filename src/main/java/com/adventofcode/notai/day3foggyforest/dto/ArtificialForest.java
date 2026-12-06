package com.adventofcode.notai.day3foggyforest.dto;

import java.util.AbstractMap.SimpleEntry;

public record ArtificialForest(
        SimpleEntry<Integer, Integer> treeTopLeft,
        SimpleEntry<Integer, Integer> treeTopRight,
        SimpleEntry<Integer, Integer> treeBottomRight,
        SimpleEntry<Integer, Integer> treeBottomLeft
) {
}
