package com.adventofcode.notai.day2fulminatingfarmland.dto;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Waypoint {
    RED('r', 1),
    ORANGE('o', 2),
    YELLOW('y', 3),
    GREEN('g', 4),
    BLUE('b', 5),
    VIOLET('v', 6);

    private final char code;
    private final int weight;

    public static Waypoint fromCode(char code) {
        for (Waypoint waypoint : Waypoint.values()) {
            if (code == waypoint.getCode()) {
                return waypoint;
            }
        }
        return null;
    }
}
