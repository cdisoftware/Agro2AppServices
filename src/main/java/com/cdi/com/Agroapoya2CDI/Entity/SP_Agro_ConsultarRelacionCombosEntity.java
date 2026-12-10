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
            name = "SP_Agro_ConsultarRelacionCombos",
            procedureName = "SP_Agro_ConsultarRelacionCombos",
            resultClasses = SP_Agro_ConsultarRelacionCombosEntity.class)
})
public class SP_Agro_ConsultarRelacionCombosEntity {

    @Id
    @JsonProperty("id")
    public Integer id;

    @JsonProperty("idproductoPrincipal")
    public Integer idproductoPrincipal;

    @JsonProperty("idproductorelacion")
    public Integer idproductorelacion;

    @JsonProperty("IdPrecentacion")
    public Integer IdPrecentacion;
}
