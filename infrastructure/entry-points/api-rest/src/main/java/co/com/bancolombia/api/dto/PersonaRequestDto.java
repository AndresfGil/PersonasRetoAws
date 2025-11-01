package co.com.bancolombia.api.dto;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PersonaRequestDto {

    @JsonIgnore
    private Long id;

    @NotBlank(message = "El documento es obligatorio")
    @Size(max = 12, message = "El documento no puede exceder 12 caracteres")
    private String documento;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 120, message = "El nombre no puede exceder 120 caracteres")
    private String nombre;

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El formato del email no es válido")
    @Size(max = 180, message = "El email no puede exceder 180 caracteres")
    private String correo;
}
