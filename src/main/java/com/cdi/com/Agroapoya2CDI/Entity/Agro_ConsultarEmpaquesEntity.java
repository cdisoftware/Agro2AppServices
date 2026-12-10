package com.cdi.com.Agroapoya2CDI.Entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedStoredProcedureQueries;
import javax.persistence.NamedStoredProcedureQuery;
import lombok.Data;

@Entity
@Data
@NamedStoredProcedureQueries({
    @NamedStoredProcedureQuery(
            name = "Agro_ConsultarEmpaques",
            procedureName = "Agro_ConsultarEmpaques",
            resultClasses = Agro_ConsultarEmpaquesEntity.class)
})
public class Agro_ConsultarEmpaquesEntity {

    @Id
    @JsonProperty("ID_EMPAQUE")
    public Integer ID_EMPAQUE;

    @JsonProperty("DESCRIPCION")
    public String DESCRIPCION;

    @JsonProperty("CD_ESTADO")
    public Integer CD_ESTADO;

    @JsonProperty("PESO")
    public BigDecimal PESO;

    @JsonProperty("Unidades")
    public Integer Unidades;

    @JsonProperty("Defecto")
    public Integer Defecto;
}
