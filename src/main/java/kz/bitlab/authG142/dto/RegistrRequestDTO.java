package kz.bitlab.authG142.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RegistrRequestDTO {
//    @JsonProperty("user_email")
    private String userEmail;

//    @JsonProperty("user_password")
    private String userPassword;

//    @JsonProperty("user_repeat_password")
    private String userRepeatPassword;

//    @JsonProperty("user_full_name")
    private String userFullName;

}
