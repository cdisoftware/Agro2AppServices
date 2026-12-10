package com.cdi.com.Agroapoya2CDI.ServiceImplementacion;

import com.cdi.com.Agroapoya2CDI.Entity.SP_Agro_CrearRelacionEmpaqueEntity;
import com.cdi.com.Agroapoya2CDI.Services.SP_Agro_CrearRelacionEmpaqueService;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.ParameterMode;
import javax.persistence.PersistenceContext;
import javax.persistence.StoredProcedureQuery;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

@Service
public class SP_Agro_CrearRelacionEmpaqueServiceImplementacion implements SP_Agro_CrearRelacionEmpaqueService {

    @PersistenceContext
    private EntityManager repositorio;

    @Override
    public String crearRelacionEmpaque(SP_Agro_CrearRelacionEmpaqueEntity entidad, Integer Bandera) {
        try {
            StoredProcedureQuery mod = repositorio.createStoredProcedureQuery("SP_Agro_CrearRelacionEmpaque");
            mod.registerStoredProcedureParameter("Bandera", Integer.class, ParameterMode.IN);
            mod.registerStoredProcedureParameter("CD_PRDCTO", Integer.class, ParameterMode.IN);
            mod.registerStoredProcedureParameter("ID_EMPAQUE", Integer.class, ParameterMode.IN);

            mod.setParameter("Bandera", Bandera);
            mod.setParameter("CD_PRDCTO", entidad.getCD_PRDCTO());
            mod.setParameter("ID_EMPAQUE", entidad.getID_EMPAQUE());

            List<?> resultados = mod.getResultList();
            if (resultados != null && !resultados.isEmpty() && resultados.get(0) != null) {
                return JSONObject.quote(resultados.get(0).toString());
            }
            return JSONObject.quote("Exitoso");
        } catch (Exception ex) {
            return JSONObject.quote("ERROR LOG (SP_Agro_CrearRelacionEmpaque)"
                    + " - Parametros: " + Bandera + "/" + entidad.getCD_PRDCTO() + "/" + entidad.getID_EMPAQUE()
                    + " - ERROR JAVA = " + ex);
        }
    }
}
