package dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
//@NoArgsConstructor
@AllArgsConstructor
public class AuthLoginRequest {
  private String login;
  private String password;
}
