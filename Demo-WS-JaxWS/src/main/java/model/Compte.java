package model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

import java.util.Date;
//pour que l'attribut currentDate soit no READ depuis les consommateurs de web service
@XmlRootElement(name = "compte")
@XmlAccessorType(value = XmlAccessType.FIELD) //cette annotation sert à dire que @XmlTransient peut
// etre utiliser sur les attributs car c'est par defaut
// cette annotation se fonctionne avec les methodes
public class Compte {
    int code;
    double solde;

    @XmlTransient //cet attribut ne s'affiche pas depuis les consommateurs de WS
    Date currentDate;

    public Compte() {

    }

    public Compte(int code, double solde, Date currentDate) {
        this.code = code;
        this.solde = solde;
        this.currentDate = currentDate;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public Date getCurrentDate() {
        return currentDate;
    }

    public void setCurrentDate(Date currentDate) {
        this.currentDate = currentDate;
    }

    public double getSolde() {
        return solde;
    }

    public void setSolde(double solde) {
        this.solde = solde;
    }
}
