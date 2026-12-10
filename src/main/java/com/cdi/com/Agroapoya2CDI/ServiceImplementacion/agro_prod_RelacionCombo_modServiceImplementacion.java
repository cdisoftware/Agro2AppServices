package com.cdi.com.Agroapoya2CDI.ServiceImplementacion;

import com.cdi.com.Agroapoya2CDI.Entity.agro_prod_RelacionCombo_modEntity;
import com.cdi.com.Agroapoya2CDI.Services.agro_prod_RelacionCombo_modService;
import javax.persistence.EntityManager;
import javax.persistence.ParameterMode;
import javax.persistence.PersistenceContext;
import javax.persistence.StoredProcedureQuery;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

@Service
public class agro_prod_RelacionCombo_modServiceImplementacion implements agro_prod_RelacionCombo_modService {

    @PersistenceContext
    private EntityManager repositorio;

    @Override
    public String modAgroProdRelacionCombo(agro_prod_RelacionCombo_modEntity entidad, Integer Bandera) {
        try {
            StoredProcedureQuery mod = repositorio.createNamedStoredProcedureQuery("agro_prod_RelacionCombo_mod");
            mod.registerStoredProcedureParameter("Bandera", Integer.class, ParameterMode.IN);
            mod.registerStoredProcedureParameter("IdProducto", Integer.class, ParameterMode.IN);
            mod.registerStoredProcedureParameter("Estado", Integer.class, ParameterMode.IN);

            mod.setParameter("Bandera", Bandera);
            mod.setParameter("IdProducto", entidad.getIdProducto());
            mod.setParameter("Estado", entidad.getEstado());

            mod.execute();
            return JSONObject.quote((String) mod.getOutputParameterValue("respuesta"));
        } catch (Exception ex) {
            return JSONObject.quote("ERROR LOG (agro_prod_RelacionCombo_mod)"
                    + " - Parametros: " + Bandera + "/" + entidad.getIdProducto() + "/" + entidad.getEstado()
                    + " - ERROR JAVA = " + ex);
        }
    }
}
