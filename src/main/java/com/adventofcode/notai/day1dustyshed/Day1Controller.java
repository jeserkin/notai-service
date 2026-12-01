package com.adventofcode.notai.day1dustyshed;

import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/day1")
@RequiredArgsConstructor
public class Day1Controller {

    private final Day1Service day1Service;

    @PostMapping(value = "/part1", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> handleDay1ChallengePart1(@RequestParam("input") MultipartFile multipartFile) {
        String response = day1Service.solveDay1ChallengePart1(multipartFile);
        return ResponseEntity.ok(response);
    }

    @PostMapping(value = "/part2", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> handleDay1ChallengePart2(@RequestParam("input") MultipartFile multipartFile) {
        String response = day1Service.solveDay1ChallengePart2(multipartFile);
        return ResponseEntity.ok(response);
    }
}
