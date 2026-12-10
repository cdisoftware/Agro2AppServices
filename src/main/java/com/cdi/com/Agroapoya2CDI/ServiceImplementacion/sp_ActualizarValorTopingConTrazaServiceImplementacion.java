package com.cdi.com.Agroapoya2CDI.ServiceImplementacion;

import com.cdi.com.Agroapoya2CDI.Entity.sp_ActualizarValorTopingConTrazaEntity;
import com.cdi.com.Agroapoya2CDI.Services.sp_ActualizarValorTopingConTrazaService;
import javax.persistence.EntityManager;
import javax.persistence.ParameterMode;
import javax.persistence.PersistenceContext;
import javax.persistence.StoredProcedureQuery;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

@Service
public class sp_ActualizarValorTopingConTrazaServiceImplementacion implements sp_ActualizarValorTopingConTrazaService {

    @PersistenceContext
    private EntityManager repositorio;

    @Override
    public String actualizaValorTopingConTraza(sp_ActualizarValorTopingConTrazaEntity entidad) {
        try {
            StoredProcedureQuery parametros = repositorio.createNamedStoredProcedureQuery("sp_ActualizarValorTopingConTraza");
            parametros.registerStoredProcedureParameter("cd_cnctivo", Integer.class, ParameterMode.IN);
            parametros.registerStoredProcedureParameter("IdProducto", Integer.class, ParameterMode.IN);
            parametros.registerStoredProcedureParameter("Presentacion", String.class, ParameterMode.IN);
            parametros.registerStoredProcedureParameter("NuevoValor", String.class, ParameterMode.IN);

            parametros.setParameter("cd_cnctivo", entidad.getCd_cnctivo());
            parametros.setParameter("IdProducto", entidad.getIdProducto());
            parametros.setParameter("Presentacion", entidad.getPresentacion());
            parametros.setParameter("NuevoValor", entidad.getNuevoValor());

            parametros.execute();
            return JSONObject.quote((String) parametros.getOutputParameterValue("Respuesta"));
        } catch (Exception ex) {
            return JSONObject.quote("ERROR LOG (sp_ActualizarValorTopingConTraza)"
                    + " - Parametros: " + entidad.getCd_cnctivo() + "/" + entidad.getIdProducto() + "/"
                    + entidad.getPresentacion() + "/" + entidad.getNuevoValor()
                    + " - ERROR JAVA = " + ex);
        }
    }
}

