package ContactFormCoreJava;

import fi.iki.elonen.NanoHTTPD;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Map;

public class APIServer extends NanoHTTPD {

    public APIServer() throws IOException {
        super(5000);  // Runs on port 5000
        start(NanoHTTPD.SOCKET_READ_TIMEOUT, false);
        System.out.println("Server started at http://localhost:5000");
    }

    @Override
    public Response serve(IHTTPSession session) {
        if (session.getMethod() == Method.POST && session.getUri().equals("/saveContact")) {
            try {
                session.parseBody(null);
                Map<String, String> params = session.getParms();
                String name = params.get("name");
                String email = params.get("email");
                String project = params.get("project");

                Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement("INSERT INTO contacts (name, email, project) VALUES (?, ?, ?)");
                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, project);
                int result = ps.executeUpdate();
                ps.close();
                conn.close();

                if (result > 0) {
                    return newFixedLengthResponse(Response.Status.OK, "application/json", "{\"status\":\"success\",\"message\":\"Contact saved successfully\"}");
                } else {
                    return newFixedLengthResponse(Response.Status.OK, "application/json", "{\"status\":\"error\",\"message\":\"Failed to save contact\"}");
                }
            } catch (Exception e) {
                e.printStackTrace();
                return newFixedLengthResponse(Response.Status.INTERNAL_ERROR, "application/json", "{\"status\":\"error\",\"message\":\"" + e.getMessage() + "\"}");
            }
        } else {
            return newFixedLengthResponse(Response.Status.NOT_FOUND, "application/json", "{\"status\":\"error\",\"message\":\"Not Found\"}");
        }
    }

    public static void main(String[] args) {
        try {
            new APIServer();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
