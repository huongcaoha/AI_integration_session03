package org.example.session03.model.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.util.List;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class BookingDetail {
    @JsonProperty(required = true)
    String customerName;
    @JsonProperty(required = true)
    String checkInDate;
    @JsonProperty(required = true)
    Integer numberOfNights;
    @JsonProperty(required = true)
    String roomType;
    @JsonProperty(required = true)
    List<String> specialRequests ;
}
