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
            name = "sp_ActualizarValorTopingConTraza",
            procedureName = "sp_ActualizarValorTopingConTraza",
            parameters = {
                @StoredProcedureParameter(name = "Respuesta",
                        mode = ParameterMode.OUT,
                        type = String.class)
            })
})
public class sp_ActualizarValorTopingConTrazaEntity {

    @Id
    @JsonProperty("cd_cnctivo")
    public Integer cd_cnctivo;

    @JsonProperty("IdProducto")
    public Integer IdProducto;

    @JsonProperty("Presentacion")
    public String Presentacion;

    @JsonProperty("NuevoValor")
    public String NuevoValor;
}

