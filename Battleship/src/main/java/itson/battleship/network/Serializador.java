package itson.battleship.network;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Convierte un Mensaje a JSON (bytes UTF-8) y de regreso.
 * Formato: {"tipo":"...","contenido":"..."}
 *
 * @author Luis Francisco Salido Varela - 187523
 */
public class Serializador implements ISerializador, IDeserializador {

    @Override
    public byte[] serializar(Mensaje mensaje) {
        String json = "{\"tipo\":\"" + escapar(mensaje.getTipo())
                + "\",\"contenido\":\"" + escapar(mensaje.getContenido()) + "\"}";
        return json.getBytes(StandardCharsets.UTF_8);
    }

    @Override
    public Mensaje deserializar(byte[] datos) {
        String json = new String(datos, StandardCharsets.UTF_8);
        List<String> textos = new ArrayList<>();
        int i = 0;
        while (i < json.length()) {
            if (json.charAt(i) == '"') {
                StringBuilder sb = new StringBuilder();
                i++;
                while (json.charAt(i) != '"') {
                    char c = json.charAt(i);
                    if (c == '\\') {
                        i++;
                        char e = json.charAt(i);
                        switch (e) {
                            case 'n':
                                sb.append('\n');
                                break;
                            case 'r':
                                sb.append('\r');
                                break;
                            case 't':
                                sb.append('\t');
                                break;
                            default:
                                sb.append(e);
                        }
                    } else {
                        sb.append(c);
                    }
                    i++;
                }
                textos.add(sb.toString());
            }
            i++;
        }
        String tipo = null;
        String contenido = null;
        for (int k = 0; k + 1 < textos.size(); k += 2) {
            if (textos.get(k).equals("tipo")) {
                tipo = textos.get(k + 1);
            } else if (textos.get(k).equals("contenido")) {
                contenido = textos.get(k + 1);
            }
        }
        return new Mensaje(tipo, contenido);
    }

    private String escapar(String texto) {
        if (texto == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (char c : texto.toCharArray()) {
            switch (c) {
                case '"':
                    sb.append("\\\"");
                    break;
                case '\\':
                    sb.append("\\\\");
                    break;
                case '\n':
                    sb.append("\\n");
                    break;
                case '\r':
                    sb.append("\\r");
                    break;
                case '\t':
                    sb.append("\\t");
                    break;
                default:
                    sb.append(c);
            }
        }
        return sb.toString();
    }
}
