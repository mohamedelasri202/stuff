package com.streaming.videoservice.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class VideoDTO {
    private Long id;
    private String title;
    private String description;
    private String url;
    private String categoryName;
}