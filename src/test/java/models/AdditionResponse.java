package models;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AdditionResponse {
    @JsonProperty("additional_info")
    private String additionalInfo;
    @JsonProperty("additional_number")
    private Integer additionalNumber;
    private Integer id;
}
