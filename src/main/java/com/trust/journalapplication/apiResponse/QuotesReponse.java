package com.trust.journalapplication.apiResponse;


import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QuotesReponse {

    @JsonProperty("q")
    private String quote;

    @JsonProperty("a")
    private String author;
}
