package com.adventofcode.notai.day2fulminatingfarmland;

import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/day2")
@RequiredArgsConstructor
public class Day2Controller {

    private final Day2Service service;

    @PostMapping(value = "/part1", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> handleChallengePart1(@RequestParam("input") MultipartFile multipartFile) {
        String response = service.solveChallengePart1(multipartFile);
        return ResponseEntity.ok(response);
    }

    @PostMapping(value = "/part2", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> handleChallengePart2(@RequestParam("input") MultipartFile multipartFile) {
        String response = service.solveChallengePart2(multipartFile);
        return ResponseEntity.ok(response);
    }
}
