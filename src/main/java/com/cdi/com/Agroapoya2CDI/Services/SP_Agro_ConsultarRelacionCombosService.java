package com.cdi.com.Agroapoya2CDI.Services;

import com.cdi.com.Agroapoya2CDI.Entity.SP_Agro_ConsultarRelacionCombosEntity;
import java.util.List;

public interface SP_Agro_ConsultarRelacionCombosService {

    public List<SP_Agro_ConsultarRelacionCombosEntity> ConsultaRelacionCombos(Integer idproducto);
}
