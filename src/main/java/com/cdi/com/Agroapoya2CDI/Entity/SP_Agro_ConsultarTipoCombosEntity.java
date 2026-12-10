package com.cdi.com.Agroapoya2CDI.Entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedStoredProcedureQueries;
import javax.persistence.NamedStoredProcedureQuery;
import lombok.Data;

@Entity
@Data
@NamedStoredProcedureQueries({
    @NamedStoredProcedureQuery(
            name = "SP_Agro_ConsultarTipoCombos",
            procedureName = "SP_Agro_ConsultarTipoCombos",
            resultClasses = SP_Agro_ConsultarTipoCombosEntity.class)
})
public class SP_Agro_ConsultarTipoCombosEntity {

    @Id
    @JsonProperty("id")
    public Integer id;

    @JsonProperty("descripcion")
    public String descripcion;
}
