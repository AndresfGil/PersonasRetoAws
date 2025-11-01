package co.com.bancolombia.model.persona;
import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Persona {

    private Long id;
    private String documento;
    private String nombre;
    private String correo;
}
