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
public class EntityResponse {
    private AdditionResponse addition;
    @JsonProperty("important_numbers")
    private List<Integer> importantNumbers;
    private Integer id;
    private String title;
    private Boolean verified;
}
