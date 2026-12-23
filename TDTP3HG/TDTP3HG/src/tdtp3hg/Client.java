
package tdtp3hg;

public class Client {
    private String nom;
    private String tel;
    private String email;

    public Client(String nom, String tel) {
        this.nom = nom;
        this.tel = tel;
    }

    public Client(String nom, String tel, String email) {
        this(nom, tel);
        this.email = email;
    }

    @Override
    public String toString() {
        String s = nom + " (" + tel + ")";
        if (email != null) {
            s += " - " + email;
        }
        return s;
    }
    public String versfichier(){
        if (email==null){return nom+":"+tel;}
        else{return nom+":"+tel+":"+email;}
        
    }
 public String getNom() { 
     return nom; 
 }
public String getTel() { 
    return tel; 
}

public boolean placerApres(Client autre) {
    int c = nom.compareTo(autre.nom);
    if (c != 0) {
        return c > 0;
    }
    return tel.compareTo(autre.tel) > 0;
}
//TD
public String versFichier() {
    if (email == null) {
        return nom + " : " + tel;
    }
    return nom + " : " + tel + " : " + email;
}
}