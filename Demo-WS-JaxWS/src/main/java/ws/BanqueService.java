package ws;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import model.Compte;

import java.util.Date;
import java.util.List;
// c'est notre web Service

@WebService(name = "BanqueWS")
public class BanqueService {
    //chaque methode doit être noté avec @WebMethod et chaque paramètre avec @WebParam

    @WebMethod(operationName = "conversionDhToEuro")
    public double conversion (@WebParam double mt){
        return mt*9.4;
    }

    @WebMethod
    public Compte getCompte(@WebParam int code){
        return new Compte(code,Math.random()*10023,new Date());
    }

    @WebMethod
    public List<Compte> getAllComptes(){
        return List.of(
                new Compte(1,Math.random()*19099,new Date()),
                new Compte(2,Math.random()*9876,new Date()),
                new Compte(3,Math.random()*12300,new Date())
        );
    }
}
