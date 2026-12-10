package com.cdi.com.Agroapoya2CDI.ServiceImplementacion;

import com.cdi.com.Agroapoya2CDI.Entity.SP_Agro_GestionarRelacionCombosEntity;
import com.cdi.com.Agroapoya2CDI.Services.SP_Agro_GestionarRelacionCombosService;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.ParameterMode;
import javax.persistence.PersistenceContext;
import javax.persistence.StoredProcedureQuery;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

@Service
public class SP_Agro_GestionarRelacionCombosServiceImplementacion implements SP_Agro_GestionarRelacionCombosService {

    @PersistenceContext
    private EntityManager repositorio;

    @Override
    public List<SP_Agro_GestionarRelacionCombosEntity> GestionarRelacionCombos(SP_Agro_GestionarRelacionCombosEntity entidad) {
        try {
            StoredProcedureQuery cons = repositorio.createNamedStoredProcedureQuery("SP_Agro_GestionarRelacionCombos");
            cons.registerStoredProcedureParameter("Bandera", Integer.class, ParameterMode.IN);
            cons.registerStoredProcedureParameter("idproductoPrincipal", Integer.class, ParameterMode.IN);
            cons.registerStoredProcedureParameter("idproductorelacion", Integer.class, ParameterMode.IN);
            cons.registerStoredProcedureParameter("IdPrecentacion", Integer.class, ParameterMode.IN);
            cons.registerStoredProcedureParameter("id", Integer.class, ParameterMode.IN);

            cons.setParameter("Bandera", entidad.getBandera());
            cons.setParameter("idproductoPrincipal", entidad.getIdproductoPrincipal());
            cons.setParameter("idproductorelacion", entidad.getIdproductorelacion());
            cons.setParameter("IdPrecentacion", entidad.getIdPrecentacion());
            cons.setParameter("id", entidad.getId());

            return cons.getResultList();
        } catch (Exception ex) {
            List list = new ArrayList();
            list.add(0, JSONObject.quote("ERROR LOG (SP_Agro_GestionarRelacionCombos)"
                    + " - Parametros: " + (entidad != null ? (entidad.getBandera() + "/" + entidad.getIdproductoPrincipal() + "/" + entidad.getIdproductorelacion() + "/" + entidad.getIdPrecentacion() + "/" + entidad.getId()) : "null")
                    + " - ERROR JAVA = " + ex));
            return list;
        }
    }
}
