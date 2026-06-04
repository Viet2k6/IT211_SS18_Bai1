package org.example.session18.model.dto.response;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class JwtResponseDTO {
    private String accessToken;
    private String refreshToken;
}
