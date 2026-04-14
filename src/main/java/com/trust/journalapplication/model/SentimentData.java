package com.trust.journalapplication.model;


import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class SentimentData {
    private String sentiment;
    private String email;


}
