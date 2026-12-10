package com.cdi.com.Agroapoya2CDI.ServiceImplementacion;

import com.cdi.com.Agroapoya2CDI.Entity.Agro_ConsultarEmpaquesEntity;
import com.cdi.com.Agroapoya2CDI.Services.Agro_ConsultarEmpaquesService;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.StoredProcedureQuery;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

@Service
public class Agro_ConsultarEmpaquesServiceImplementacion implements Agro_ConsultarEmpaquesService {

    @PersistenceContext
    private EntityManager repositorio;

    @Override
    public List<Agro_ConsultarEmpaquesEntity> ConsultarEmpaques() {
        try {
            StoredProcedureQuery cons = repositorio.createNamedStoredProcedureQuery("Agro_ConsultarEmpaques");
            return cons.getResultList();
        } catch (Exception ex) {
            List list = new ArrayList();
            list.add(0, JSONObject.quote("ERROR LOG (Agro_ConsultarEmpaques)"
                    + " - ERROR JAVA = " + ex));
            return list;
        }
    }
}
