/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package farmacia;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONArray;
import org.json.JSONObject;

public class ApiClient {
    // Url base para conectarnos a la api
    private static final String BASE_URL = "http://192.168.1.57:8080/farmacia-api-rest/api";

    //Método get que obtiene datos desde la api y los parsea como JSONArray
    public static JSONArray getArray(String endpoint) {
        try {
            //Aca inicializamos el obj url asigandole lo que hay en la Url base + el endpoint que puede ser: proveedores, categorias o producto
            URL url = new URL(BASE_URL + "/" + endpoint);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Accept", "application/json");
            int code = conn.getResponseCode();
            if (code != 200) return new JSONArray();
            BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), "UTF-8"));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) sb.append(line);
            br.close();
            String resp = sb.toString().trim();
            // manejar si la API devuelve un objeto JSON en lugar de array
            if (resp.startsWith("[")) return new JSONArray(resp);
            if (resp.startsWith("{")) {
                JSONArray a = new JSONArray();
                a.put(new JSONObject(resp));
                return a;
            }
            return new JSONArray();
        } catch (Exception e) {
            e.printStackTrace();
            return new JSONArray();
        }
    }
    
    // Método get que obtiene datos desde la api y lo parsea como JSONObject, pero no lo llegamos a utilizar
     public static JSONObject getJson(String endpoint) {
        try {
            URL url = new URL(BASE_URL + "/" + endpoint);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Accept", "application/json");
            int code = conn.getResponseCode();
            if (code != 200) return null;
            
            BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), "UTF-8"));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) sb.append(line);
            br.close();
            
            String resp = sb.toString().trim();
            if (resp.startsWith("{")) {
                return new JSONObject(resp);
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    // Metodo post, que es para mandar data y guardarla
     public static boolean postJson(String endpoint, JSONObject data) {
        try {
            URL url = new URL(BASE_URL + "/" + endpoint);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Accept", "application/json");
            conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            byte[] out = data.toString().getBytes("UTF-8");
            conn.setRequestProperty("Content-Length", String.valueOf(out.length));
            conn.setDoOutput(true);
            conn.setDoInput(true);
            conn.setFixedLengthStreamingMode(out.length);

            try (OutputStream os = conn.getOutputStream()) {
                os.write(out);
            }

            int code = conn.getResponseCode();

            // leer cuerpo de respuesta (success o error) para depuración
            InputStream is = (code >= 200 && code < 300) ? conn.getInputStream() : conn.getErrorStream();
            if (is != null) {
                BufferedReader br = new BufferedReader(new InputStreamReader(is, "UTF-8"));
                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = br.readLine()) != null) sb.append(line);
                br.close();
                System.err.println("POST " + endpoint + " -> HTTP " + code + " : " + sb.toString());
            } else {
                System.err.println("POST " + endpoint + " -> HTTP " + code + " (sin cuerpo)");
            }

            conn.disconnect();
            return code >= 200 && code < 300;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
     
    // Metodo Put, que es para editar la data
    public static boolean putJson(String endpoint, JSONObject data) {
        String[] endpoints = {"categorias/", "proveedores/", "producto/"};

        for (String ep : endpoints) 
        {
            if (endpoint.startsWith(ep) && !endpoint.contains("index.php")) 
            {
                endpoint = endpoint.replace(ep, ep + "index.php/");
                break;
            }
        }

        try {
            URL url = new URL(BASE_URL + "/" + endpoint);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("POST");
            conn.setRequestProperty("X-HTTP-Method-Override", "PUT");
            conn.setRequestProperty("Accept", "application/json");
            conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");     
            conn.setDoOutput(true);
            conn.setDoInput(true);

            byte[] out = data.toString().getBytes("UTF-8");
            conn.setRequestProperty("Content-Length", String.valueOf(out.length));

            try (OutputStream os = conn.getOutputStream()) {
                os.write(out);
                os.flush();
            }

            int code = conn.getResponseCode();
            conn.disconnect();

            return code >= 200 && code < 300;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Método para login que devuelve un JSONObject con la respuesta
    public static JSONObject login(String usuario, String contrasena) {
        try {
            String urlString = BASE_URL + "/usuario/index.php/login";

            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Accept", "application/json");
            conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            conn.setDoOutput(true);
            conn.setDoInput(true);

            // Crear JSON con credenciales
            JSONObject credentials = new JSONObject();
            credentials.put("usuario", usuario);
            credentials.put("contrasena", contrasena);

            String jsonString = credentials.toString();

            byte[] out = jsonString.getBytes("UTF-8");
            conn.setRequestProperty("Content-Length", String.valueOf(out.length));

            try (OutputStream os = conn.getOutputStream()) {
                os.write(out);
                os.flush();
            }

            int code = conn.getResponseCode();

            // Leer respuesta
            InputStream is = (code >= 200 && code < 300) ? conn.getInputStream() : conn.getErrorStream();

            if (is == null) {
                System.err.println("ERROR: InputStream es null");
                return null;
            }

            BufferedReader br = new BufferedReader(new InputStreamReader(is, "UTF-8"));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }
            br.close();

            String resp = sb.toString().trim();

            conn.disconnect();

            if (resp.startsWith("{")) {
                JSONObject jsonResp = new JSONObject(resp);
                return jsonResp;
            } else {
                return null;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // Método para restablecer contraseña
    public static JSONObject restablecerContrasena(String usuario, String contrasenaNueva) {
        try {
            URL url = new URL(BASE_URL + "/usuario/index.php/restablecer");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Accept", "application/json");
            conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            conn.setDoOutput(true);
            conn.setDoInput(true);

            // Crear JSON con datos
            JSONObject data = new JSONObject();
            data.put("usuario", usuario);
            data.put("contrasena_nueva", contrasenaNueva);

            byte[] out = data.toString().getBytes("UTF-8");
            conn.setRequestProperty("Content-Length", String.valueOf(out.length));

            try (OutputStream os = conn.getOutputStream()) {
                os.write(out);
            }

            int code = conn.getResponseCode();

            // Leer respuesta
            InputStream is = (code >= 200 && code < 300) ? conn.getInputStream() : conn.getErrorStream();
            BufferedReader br = new BufferedReader(new InputStreamReader(is, "UTF-8"));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) sb.append(line);
            br.close();

            String resp = sb.toString().trim();
            conn.disconnect();

            if (resp.startsWith("{")) {
                return new JSONObject(resp);
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static JSONObject verificarUsuario(String usuario) {
    try {
        URL url = new URL(BASE_URL + "/usuario/index.php/verificar");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Accept", "application/json");
        conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
        conn.setDoOutput(true);
        conn.setDoInput(true);

        // Crear JSON con usuario
        JSONObject data = new JSONObject();
        data.put("usuario", usuario);

        byte[] out = data.toString().getBytes("UTF-8");
        conn.setRequestProperty("Content-Length", String.valueOf(out.length));

        try (OutputStream os = conn.getOutputStream()) {
            os.write(out);
        }

        int code = conn.getResponseCode();

        // Leer respuesta
        InputStream is = (code >= 200 && code < 300) ? conn.getInputStream() : conn.getErrorStream();
        BufferedReader br = new BufferedReader(new InputStreamReader(is, "UTF-8"));
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) sb.append(line);
        br.close();

        String resp = sb.toString().trim();
        conn.disconnect();

        if (resp.startsWith("{")) {
            return new JSONObject(resp);
        }
        return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static JSONArray getProductosPorEstado(int estado) {
        try {
            URL url = new URL(BASE_URL + "/producto?estado=" + estado);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Accept", "application/json");

            int code = conn.getResponseCode();
            if (code != 200) return new JSONArray();

            BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), "UTF-8"));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) sb.append(line);
            br.close();

            String resp = sb.toString().trim();

            if (resp.startsWith("[")) {
                return new JSONArray(resp);
            }
            if (resp.startsWith("{")) {
                JSONArray a = new JSONArray();
                a.put(new JSONObject(resp));
                return a;
            }
            return new JSONArray();
        } catch (Exception e) {
            e.printStackTrace();
            return new JSONArray();
        }
    }
}