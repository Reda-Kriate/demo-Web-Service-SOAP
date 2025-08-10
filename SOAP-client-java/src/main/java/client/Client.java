package client;

import proxy.BanqueServiceService;
import proxy.BanqueWS;
import proxy.Compte;

import java.util.List;

//avant ca on doit prendre WSDL de web service et aller vers help->generate code java from WSDL -> donner le lien de WSDl puis il genere les fichiers principales
public class Client {
    public static void main(String[] args) {
        //BanqueWS c'est le nom de class qui contient le serveur
        //BanqueService c'est le nom de class qui contient les methodes
        BanqueWS proxy = new BanqueServiceService().getBanqueWSPort();
        Compte compte = proxy.getCompte(2);
        System.out.println(compte.getCode());
        System.out.println(compte.getSolde());
        System.out.println("------------------");
        List<Compte> listCompte = proxy.getAllComptes();
        listCompte.forEach(
                ct -> {
                    System.out.println(ct.getCode());
                    System.out.println(ct.getSolde());
                }
        );
    }
}
