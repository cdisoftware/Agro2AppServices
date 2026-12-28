package com.cdi.com.Agroapoya2CDI.ServiceImplementacion;

import com.cdi.com.Agroapoya2CDI.Entity.Ikon_RegistrarEmbajadorEntity;
import com.cdi.com.Agroapoya2CDI.Services.Ikon_RegistrarEmbajadorService;
import java.net.URLEncoder;
import javax.persistence.EntityManager;
import javax.persistence.ParameterMode;
import javax.persistence.PersistenceContext;
import javax.persistence.StoredProcedureQuery;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class Ikon_RegistrarEmbajadorServiceImplementacion implements Ikon_RegistrarEmbajadorService {

    private static final String COORDENADAS_BOGOTA_CENTRO = "4.60971, -74.08175";

    @Value("${google.maps.api.key:}")
    private String apiKey;

    @PersistenceContext
    private EntityManager repositorio;

    @Override
    public String registrarEmbajador(Ikon_RegistrarEmbajadorEntity entidad) {
        String coordenadas = calcularCoordenadas(entidad != null ? entidad.getDireccion() : null);
        try {
            StoredProcedureQuery sp = repositorio.createNamedStoredProcedureQuery("Ikon_RegistrarEmbajador");
            sp.registerStoredProcedureParameter("nombres", String.class, ParameterMode.IN);
            sp.registerStoredProcedureParameter("telefono", String.class, ParameterMode.IN);
            sp.registerStoredProcedureParameter("correo", String.class, ParameterMode.IN);
            sp.registerStoredProcedureParameter("direccion", String.class, ParameterMode.IN);
            sp.registerStoredProcedureParameter("CMNTRIO", String.class, ParameterMode.IN);
            sp.registerStoredProcedureParameter("Complemento_direccion", String.class, ParameterMode.IN);
            sp.registerStoredProcedureParameter("COORDENADAS", String.class, ParameterMode.IN);

            sp.setParameter("nombres", entidad.getNombres());
            sp.setParameter("telefono", entidad.getTelefono());
            sp.setParameter("correo", entidad.getCorreo());
            sp.setParameter("direccion", entidad.getDireccion());
            sp.setParameter("CMNTRIO", entidad.getCMNTRIO());
            sp.setParameter("Complemento_direccion", entidad.getComplemento_direccion());
            sp.setParameter("COORDENADAS", coordenadas);

            sp.execute();
            return JSONObject.quote((String) sp.getOutputParameterValue("respuesta"));
        } catch (Exception ex) {
            return JSONObject.quote("ERROR LOG (Ikon_RegistrarEmbajador)"
                    + " - Parametros: " + (entidad != null ? (entidad.getNombres() + "/" + entidad.getTelefono() + "/" + entidad.getCorreo() + "/" + entidad.getDireccion()) : "null")
                    + " - ERROR JAVA = " + ex);
        }
    }

    /**
     * Calcula las coordenadas (lat, lng) a partir de la dirección usando Google Maps Geocoding API.
     * Si la dirección es inválida o no se encuentran coordenadas, retorna coordenadas genéricas del centro de Bogotá.
     */
    private String calcularCoordenadas(String direccion) {
        if (direccion == null || direccion.trim().isEmpty()) {
            return COORDENADAS_BOGOTA_CENTRO;
        }
        if (apiKey == null || apiKey.trim().isEmpty() || "TU_API_KEY_AQUI".equals(apiKey)) {
            return COORDENADAS_BOGOTA_CENTRO;
        }
        try {
            RestTemplate restTemplate = new RestTemplate();
            String encodedAddress = URLEncoder.encode(direccion.trim(), "UTF-8");
            String url = "https://maps.googleapis.com/maps/api/geocode/json?address=" + encodedAddress + "&key=" + apiKey;

            String responseStr = restTemplate.getForObject(url, String.class);
            if (responseStr != null) {
                JSONObject responseJson = new JSONObject(responseStr);
                if ("OK".equals(responseJson.optString("status"))) {
                    JSONArray results = responseJson.optJSONArray("results");
                    if (results != null && results.length() > 0) {
                        JSONObject location = results.getJSONObject(0)
                                .getJSONObject("geometry")
                                .getJSONObject("location");
                        double lat = location.getDouble("lat");
                        double lng = location.getDouble("lng");
                        String coords = lat + ", " + lng;
                        return coords.length() <= 50 ? coords : coords.substring(0, 50);
                    }
                }
            }
        } catch (Exception ex) {
            System.out.println("Error al geocodificar direccion en Ikon_RegistrarEmbajador: " + ex.getMessage());
        }
        return COORDENADAS_BOGOTA_CENTRO;
    }
}
