package com.cdi.com.Agroapoya2CDI.Entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedStoredProcedureQueries;
import javax.persistence.NamedStoredProcedureQuery;
import javax.persistence.ParameterMode;
import javax.persistence.StoredProcedureParameter;
import lombok.Data;

@Entity
@Data
@NamedStoredProcedureQueries({
    @NamedStoredProcedureQuery(
            name = "Ikon_RegistrarEmbajador",
            procedureName = "Ikon_RegistrarEmbajador",
            parameters = {
                @StoredProcedureParameter(name = "respuesta",
                        mode = ParameterMode.OUT,
                        type = String.class)
            })
})
public class Ikon_RegistrarEmbajadorEntity {

    @Id
    @JsonProperty("nombres")
    public String nombres;

    @JsonProperty("telefono")
    public String telefono;

    @JsonProperty("correo")
    public String correo;

    @JsonProperty("direccion")
    public String direccion;

    @JsonProperty("CMNTRIO")
    public String CMNTRIO;

    @JsonProperty("Complemento_direccion")
    public String Complemento_direccion;
}
