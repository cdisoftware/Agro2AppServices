package com.cdi.com.Agroapoya2CDI.ServiceImplementacion;

import com.cdi.com.Agroapoya2CDI.Entity.SP_Agro_ConsultarRelacionCombosEntity;
import com.cdi.com.Agroapoya2CDI.Services.SP_Agro_ConsultarRelacionCombosService;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.ParameterMode;
import javax.persistence.PersistenceContext;
import javax.persistence.StoredProcedureQuery;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

@Service
public class SP_Agro_ConsultarRelacionCombosServiceImplementacion implements SP_Agro_ConsultarRelacionCombosService {

    @PersistenceContext
    private EntityManager repositorio;

    @Override
    public List<SP_Agro_ConsultarRelacionCombosEntity> ConsultaRelacionCombos(Integer idproducto) {
        try {
            StoredProcedureQuery cons = repositorio.createNamedStoredProcedureQuery("SP_Agro_ConsultarRelacionCombos");
            cons.registerStoredProcedureParameter("idproducto", Integer.class, ParameterMode.IN);

            cons.setParameter("idproducto", idproducto);

            return cons.getResultList();
        } catch (Exception ex) {
            List list = new ArrayList();
            list.add(0, JSONObject.quote("ERROR LOG (SP_Agro_ConsultarRelacionCombos)"
                    + " - Parametros: " + idproducto
                    + " - ERROR JAVA = " + ex));
            return list;
        }
    }
}
