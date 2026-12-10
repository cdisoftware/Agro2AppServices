package com.cdi.com.Agroapoya2CDI.ServiceImplementacion;

import com.cdi.com.Agroapoya2CDI.Entity.Agro_Empaque_MODEntity;
import com.cdi.com.Agroapoya2CDI.Services.Agro_Empaque_MODService;
import java.math.BigDecimal;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.ParameterMode;
import javax.persistence.PersistenceContext;
import javax.persistence.StoredProcedureQuery;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

@Service
public class Agro_Empaque_MODServiceImplementacion implements Agro_Empaque_MODService {

    @PersistenceContext
    private EntityManager repositorio;

    @Override
    public String modAgroEmpaque(Agro_Empaque_MODEntity entidad, Integer Bandera) {
        try {
            StoredProcedureQuery mod = repositorio.createStoredProcedureQuery("Agro_Empaque_MOD");
            mod.registerStoredProcedureParameter("DESCRIPCION", String.class, ParameterMode.IN);
            mod.registerStoredProcedureParameter("CD_ESTADO", Integer.class, ParameterMode.IN);
            mod.registerStoredProcedureParameter("PESO", BigDecimal.class, ParameterMode.IN);
            mod.registerStoredProcedureParameter("Unidades", Integer.class, ParameterMode.IN);
            mod.registerStoredProcedureParameter("Defecto", Integer.class, ParameterMode.IN);
            mod.registerStoredProcedureParameter("Id", Integer.class, ParameterMode.IN);
            mod.registerStoredProcedureParameter("Bandera", Integer.class, ParameterMode.IN);

            mod.setParameter("DESCRIPCION", entidad.getDESCRIPCION());
            mod.setParameter("CD_ESTADO", entidad.getCD_ESTADO());
            mod.setParameter("PESO", entidad.getPESO());
            mod.setParameter("Unidades", entidad.getUnidades());
            mod.setParameter("Defecto", entidad.getDefecto());
            mod.setParameter("Id", entidad.getId());
            mod.setParameter("Bandera", Bandera);

            List<?> resultados = mod.getResultList();
            if (resultados != null && !resultados.isEmpty() && resultados.get(0) != null) {
                return JSONObject.quote(resultados.get(0).toString());
            }
            return JSONObject.quote("Exitoso");
        } catch (Exception ex) {
            return JSONObject.quote("ERROR LOG (Agro_Empaque_MOD)"
                    + " - Parametros: " + Bandera + "/" + entidad.getId() + "/" + entidad.getDESCRIPCION()
                    + "/" + entidad.getCD_ESTADO() + "/" + entidad.getPESO() + "/" + entidad.getUnidades() + "/" + entidad.getDefecto()
                    + " - ERROR JAVA = " + ex);
        }
    }
}
