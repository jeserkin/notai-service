package com.adventofcode.notai.day2fulminatingfarmland;

import com.adventofcode.notai.day2fulminatingfarmland.dto.Waypoint;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Service
public class Day2Service {

    private static final int MAX_WAYPOINT_TRAVEL_DISTANCE = Waypoint.VIOLET.getWeight();

    public String solveChallengePart1(MultipartFile multipartFile) {
        var position = Waypoint.RED;
        int pathLength = 0;

        try {
            int move;
            InputStream inputStream = multipartFile.getInputStream();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
            while ((move = bufferedReader.read()) != -1) {
                Waypoint moveTo = Waypoint.fromCode((char) move);

                int steps = calculateSteps(position, moveTo);
                pathLength += steps;

                position = moveTo;
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return String.format("Answer: %d", pathLength);
    }

    public String solveChallengePart2(MultipartFile multipartFile) {
        int pathLength = 0;

        try {
            InputStream inputStream = multipartFile.getInputStream();
            String input = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8)).readLine();

            Map<Waypoint, Integer> waypointStepCountMap = input.chars()
                    .distinct()
                    .mapToObj(c -> String.valueOf((char) c))
                    .collect(Collectors.toMap(
                            waypointRaw -> Waypoint.fromCode(waypointRaw.charAt(0)),
                            waypointRaw -> (int) input.chars().filter(c -> ((char) c) == waypointRaw.charAt(0)).count()
                    ));

            log.debug("Unique character frequency: {}", waypointStepCountMap);

            var position = Waypoint.RED;
            log.debug("Current position: {}", position);

            while (!waypointStepCountMap.isEmpty()) {
                var nextWaypoint = getNextWaypoint(waypointStepCountMap, position);
                log.debug("Next move: {}", nextWaypoint);

                pathLength += calculateSteps(position, nextWaypoint);
                log.debug("Path distance with addition of next waypoint: {}", pathLength);

                int stepsCount = waypointStepCountMap.remove(nextWaypoint) - 1;
                log.debug("Step count: {}", stepsCount);

                pathLength += stepsCount * MAX_WAYPOINT_TRAVEL_DISTANCE;
                log.debug("Path distance so far: {}", pathLength);

                position = nextWaypoint;
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return String.format("Answer: %d", pathLength);
    }

    private int calculateSteps(Waypoint start, Waypoint end) {
        if (start == end) {
            return MAX_WAYPOINT_TRAVEL_DISTANCE;
        }

        if (start.getWeight() > end.getWeight()) {
            return MAX_WAYPOINT_TRAVEL_DISTANCE - start.getWeight() + end.getWeight();
        }

        return end.getWeight() - start.getWeight();
    }

    private Waypoint getNextWaypoint(Map<Waypoint, Integer> waypointStepCountMap, Waypoint currentPosition) {
        Map<Waypoint, Integer> waypointMoveWeightMap = waypointStepCountMap.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> calculateSteps(currentPosition, entry.getKey())
                ));
        log.debug("Movement weights: {}", waypointMoveWeightMap);
        return Collections.max(waypointMoveWeightMap.entrySet(), Map.Entry.comparingByValue()).getKey();
    }
}
