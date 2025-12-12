package com.example.dto;

import lombok.Data;
import java.util.List;

@Data
public class GeoCodingResponse {
    private List<Result> results;

    public static class Result {
        private String name;
        private double latitude;
        private double longitude;
        private String country;
        private String timezone;
    }
}
