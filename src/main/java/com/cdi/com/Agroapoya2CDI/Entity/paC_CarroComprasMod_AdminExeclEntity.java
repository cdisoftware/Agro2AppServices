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
            name = "paC_CarroComprasMod_AdminExecl",
            procedureName = "paC_CarroComprasMod_AdminExecl",
            parameters = {
                @StoredProcedureParameter(name = "Respuesta",
                        mode = ParameterMode.OUT,
                        type = String.class)
            })
})
public class paC_CarroComprasMod_AdminExeclEntity {

    @Id
    @JsonProperty("Cd_cnsctivo")
    public Integer Cd_cnsctivo;

    @JsonProperty("Unidades")
    public Integer Unidades;

    @JsonProperty("Usucodig")
    public Integer Usucodig;

    @JsonProperty("Toppings")
    public String Toppings;

    @JsonProperty("TopCarrro")
    public String TopCarrro;
}
