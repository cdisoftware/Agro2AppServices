package com.cdi.com.Agroapoya2CDI.ServiceImplementacion;

import com.cdi.com.Agroapoya2CDI.Entity.Agro_CreacionEmpaqueEntity;
import com.cdi.com.Agroapoya2CDI.Services.Agro_CreacionEmpaqueService;
import java.math.BigDecimal;
import javax.persistence.EntityManager;
import javax.persistence.ParameterMode;
import javax.persistence.PersistenceContext;
import javax.persistence.StoredProcedureQuery;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

@Service
public class Agro_CreacionEmpaqueServiceImplementacion implements Agro_CreacionEmpaqueService {

    @PersistenceContext
    private EntityManager repositorio;

    @Override
    public String crearEmpaque(Agro_CreacionEmpaqueEntity entidad, Integer Bandera) {
        try {
            StoredProcedureQuery mod = repositorio.createNamedStoredProcedureQuery("Agro_CreacionEmpaque");
            mod.registerStoredProcedureParameter("Bandera", Integer.class, ParameterMode.IN);
            mod.registerStoredProcedureParameter("IdEmpaque", Integer.class, ParameterMode.IN);
            mod.registerStoredProcedureParameter("descripcion", String.class, ParameterMode.IN);
            mod.registerStoredProcedureParameter("PESO", BigDecimal.class, ParameterMode.IN);
            mod.registerStoredProcedureParameter("unidades", Integer.class, ParameterMode.IN);
            mod.registerStoredProcedureParameter("Defecto", Integer.class, ParameterMode.IN);

            mod.setParameter("Bandera", Bandera);
            mod.setParameter("IdEmpaque", entidad.getIdEmpaque());
            mod.setParameter("descripcion", entidad.getDescripcion());
            mod.setParameter("PESO", entidad.getPESO());
            mod.setParameter("unidades", entidad.getUnidades());
            mod.setParameter("Defecto", entidad.getDefecto());

            mod.execute();
            return JSONObject.quote((String) mod.getOutputParameterValue("Respuesta"));
        } catch (Exception ex) {
            return JSONObject.quote("ERROR LOG (Agro_CreacionEmpaque)"
                    + " - Parametros: " + Bandera + "/" + entidad.getIdEmpaque() + "/" + entidad.getDescripcion()
                    + "/" + entidad.getPESO() + "/" + entidad.getUnidades() + "/" + entidad.getDefecto()
                    + " - ERROR JAVA = " + ex);
        }
    }
}
