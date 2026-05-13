package models;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EntityRequest {
    private AdditionRequest addition;
    @JsonProperty("important_numbers")
    private List<Integer> importantNumbers;
    private String title;
    private boolean verified;
}

