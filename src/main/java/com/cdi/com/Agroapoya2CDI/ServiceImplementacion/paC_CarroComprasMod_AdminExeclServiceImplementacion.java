package com.cdi.com.Agroapoya2CDI.ServiceImplementacion;

import com.cdi.com.Agroapoya2CDI.Entity.paC_CarroComprasMod_AdminExeclEntity;
import com.cdi.com.Agroapoya2CDI.Services.paC_CarroComprasMod_AdminExeclService;
import javax.persistence.EntityManager;
import javax.persistence.ParameterMode;
import javax.persistence.PersistenceContext;
import javax.persistence.StoredProcedureQuery;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

@Service
public class paC_CarroComprasMod_AdminExeclServiceImplementacion implements paC_CarroComprasMod_AdminExeclService {

    @PersistenceContext
    private EntityManager repositorio;

    @Override
    public String modCCarroComprasAdminExecl(paC_CarroComprasMod_AdminExeclEntity entidad, Integer Bandera) {
        try {
            StoredProcedureQuery modCarro = repositorio.createNamedStoredProcedureQuery("paC_CarroComprasMod_AdminExecl");
            modCarro.registerStoredProcedureParameter("Bandera", Integer.class, ParameterMode.IN);
            modCarro.registerStoredProcedureParameter("Cd_cnsctivo", Integer.class, ParameterMode.IN);
            modCarro.registerStoredProcedureParameter("Unidades", Integer.class, ParameterMode.IN);
            modCarro.registerStoredProcedureParameter("Usucodig", Integer.class, ParameterMode.IN);
            modCarro.registerStoredProcedureParameter("Toppings", String.class, ParameterMode.IN);
            modCarro.registerStoredProcedureParameter("TopCarrro", String.class, ParameterMode.IN);

            modCarro.setParameter("Bandera", Bandera);
            modCarro.setParameter("Cd_cnsctivo", entidad.getCd_cnsctivo());
            modCarro.setParameter("Unidades", entidad.getUnidades());
            modCarro.setParameter("Usucodig", entidad.getUsucodig());
            modCarro.setParameter("Toppings", entidad.getToppings());
            modCarro.setParameter("TopCarrro", entidad.getTopCarrro());

            modCarro.execute();
            return JSONObject.quote((String) modCarro.getOutputParameterValue("Respuesta"));
        } catch (Exception ex) {
            return JSONObject.quote("ERROR LOG (paC_CarroComprasMod_AdminExecl)"
                    + " - Parametros: " + Bandera + "/" + entidad.getCd_cnsctivo() + "/" + entidad.getUnidades()
                    + "/" + entidad.getUsucodig() + "/" + entidad.getToppings() + "/" + entidad.getTopCarrro()
                    + " - ERROR JAVA = " + ex);
        }
    }
}
