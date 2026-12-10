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
            name = "Agro_ConsultarRelacionesEmpaque",
            procedureName = "Agro_ConsultarRelacionesEmpaque",
            resultClasses = Agro_ConsultarRelacionesEmpaqueEntity.class)
})
public class Agro_ConsultarRelacionesEmpaqueEntity {

    @Id
    @JsonProperty("CD_PRDCTO")
    public Integer CD_PRDCTO;

    @JsonProperty("ID_EMPAQUE")
    public Integer ID_EMPAQUE;
}
