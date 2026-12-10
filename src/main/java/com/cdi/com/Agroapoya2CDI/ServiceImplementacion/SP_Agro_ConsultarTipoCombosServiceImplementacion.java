package com.cdi.com.Agroapoya2CDI.ServiceImplementacion;

import com.cdi.com.Agroapoya2CDI.Entity.SP_Agro_ConsultarTipoCombosEntity;
import com.cdi.com.Agroapoya2CDI.Services.SP_Agro_ConsultarTipoCombosService;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.StoredProcedureQuery;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

@Service
public class SP_Agro_ConsultarTipoCombosServiceImplementacion implements SP_Agro_ConsultarTipoCombosService {

    @PersistenceContext
    private EntityManager repositorio;

    @Override
    public List<SP_Agro_ConsultarTipoCombosEntity> ConsultaTipoCombos() {
        try {
            StoredProcedureQuery cons = repositorio.createNamedStoredProcedureQuery("SP_Agro_ConsultarTipoCombos");
            return cons.getResultList();
        } catch (Exception ex) {
            List list = new ArrayList();
            list.add(0, JSONObject.quote("ERROR LOG (SP_Agro_ConsultarTipoCombos)"
                    + " - ERROR JAVA = " + ex));
            return list;
        }
    }
}
