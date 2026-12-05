package com.adventofcode.notai.day3foggyforest;

import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/day3")
@RequiredArgsConstructor
public class Day3Controller {

    private final Day3Service service;

    @PostMapping(value = "/part1", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> handleChallengePart1(@RequestParam("input") MultipartFile multipartFile) {
        String response = service.solveChallengePart1(multipartFile);
        return ResponseEntity.ok(response);
    }
}
