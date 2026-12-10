package com.cdi.com.Agroapoya2CDI.Entity;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedStoredProcedureQueries;
import javax.persistence.NamedStoredProcedureQuery;
import lombok.Data;

@Entity
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@NamedStoredProcedureQueries({
    @NamedStoredProcedureQuery(
            name = "SP_Agro_GestionarRelacionCombos",
            procedureName = "SP_Agro_GestionarRelacionCombos",
            resultClasses = SP_Agro_GestionarRelacionCombosEntity.class)
})
public class SP_Agro_GestionarRelacionCombosEntity {

    @Id
    @JsonProperty("Resultado")
    public Integer Resultado;

    @JsonProperty("Mensaje")
    public String Mensaje;

    @JsonProperty("Bandera")
    public Integer Bandera;

    @JsonProperty("idproductoPrincipal")
    public Integer idproductoPrincipal;

    @JsonProperty("idproductorelacion")
    public Integer idproductorelacion;

    @JsonProperty("IdPrecentacion")
    public Integer IdPrecentacion;

    @JsonProperty("id")
    public Integer id;
}
