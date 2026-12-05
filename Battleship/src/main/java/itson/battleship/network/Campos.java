package itson.battleship.network;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Utileria para armar y leer el contenido de un Mensaje con el formato
 * clave=valor;clave=valor (valores codificados para que puedan llevar cualquier caracter).
 *
 * @author Luis Francisco Salido Varela - 187523
 */
public final class Campos {

    private Campos() {
    }

    public static String codificar(Map<String, String> campos) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> e : campos.entrySet()) {
            if (sb.length() > 0) {
                sb.append(';');
            }
            sb.append(e.getKey()).append('=').append(escapar(e.getValue()));
        }
        return sb.toString();
    }

    public static Map<String, String> decodificar(String contenido) {
        Map<String, String> campos = new LinkedHashMap<>();
        if (contenido == null || contenido.isEmpty()) {
            return campos;
        }
        for (String par : contenido.split(";")) {
            int i = par.indexOf('=');
            if (i > 0) {
                campos.put(par.substring(0, i), desescapar(par.substring(i + 1)));
            }
        }
        return campos;
    }

    private static String escapar(String valor) {
        try {
            return URLEncoder.encode(valor == null ? "" : valor, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new IllegalStateException(e);
        }
    }

    private static String desescapar(String valor) {
        try {
            return URLDecoder.decode(valor, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new IllegalStateException(e);
        }
    }
}
