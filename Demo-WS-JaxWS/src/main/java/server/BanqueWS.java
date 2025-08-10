package server;


import jakarta.xml.ws.Endpoint;
import ws.BanqueService;

public class BanqueWS {
    public static void main(String[] args) {
        String url = "http://0.0.0.0:8084/";
        Endpoint.publish(url,new BanqueService());
        System.out.println("le Web Service est bien démarrer sur "+ url);
    }
}
