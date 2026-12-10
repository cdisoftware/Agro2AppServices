package com.cdi.com.Agroapoya2CDI.Entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;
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
            name = "Agro_CreacionEmpaque",
            procedureName = "Agro_CreacionEmpaque",
            parameters = {
                @StoredProcedureParameter(name = "Respuesta",
                        mode = ParameterMode.OUT,
                        type = String.class)
            })
})
public class Agro_CreacionEmpaqueEntity {

    @Id
    @JsonProperty("IdEmpaque")
    public Integer IdEmpaque;

    @JsonProperty("descripcion")
    public String descripcion;

    @JsonProperty("PESO")
    public BigDecimal PESO;

    @JsonProperty("unidades")
    public Integer unidades;

    @JsonProperty("Defecto")
    public Integer Defecto;
}
