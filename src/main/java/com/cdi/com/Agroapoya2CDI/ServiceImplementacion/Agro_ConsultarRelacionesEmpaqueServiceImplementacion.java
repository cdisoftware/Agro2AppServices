package com.cdi.com.Agroapoya2CDI.ServiceImplementacion;

import com.cdi.com.Agroapoya2CDI.Entity.Agro_ConsultarRelacionesEmpaqueEntity;
import com.cdi.com.Agroapoya2CDI.Services.Agro_ConsultarRelacionesEmpaqueService;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.StoredProcedureQuery;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

@Service
public class Agro_ConsultarRelacionesEmpaqueServiceImplementacion implements Agro_ConsultarRelacionesEmpaqueService {

    @PersistenceContext
    private EntityManager repositorio;

    @Override
    public List<Agro_ConsultarRelacionesEmpaqueEntity> ConsultarRelacionesEmpaque() {
        try {
            StoredProcedureQuery cons = repositorio.createStoredProcedureQuery("Agro_ConsultarRelacionesEmpaque");
            List<Object[]> rows = cons.getResultList();
            List<Agro_ConsultarRelacionesEmpaqueEntity> lista = new ArrayList<>();
            for (Object[] row : rows) {
                Agro_ConsultarRelacionesEmpaqueEntity item = new Agro_ConsultarRelacionesEmpaqueEntity();
                item.setCD_PRDCTO(row[0] != null ? Integer.valueOf(row[0].toString()) : null);
                item.setID_EMPAQUE(row[1] != null ? Integer.valueOf(row[1].toString()) : null);
                lista.add(item);
            }
            return lista;
        } catch (Exception ex) {
            List list = new ArrayList();
            list.add(0, JSONObject.quote("ERROR LOG (Agro_ConsultarRelacionesEmpaque)"
                    + " - ERROR JAVA = " + ex));
            return list;
        }
    }
}
