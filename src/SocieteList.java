import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SocieteList implements Igestion<Employe>{
    List<Employe> list=new ArrayList<>();

    @Override
    public void ajouterEmploye(Employe employe) {
        list.add(employe);
    }

    @Override
    public void supprimerEmploye(Employe employe) {
        list.remove(employe);
    }

    @Override
    public boolean rechercheEmploye(Employe employe) {
        for(Employe e:list){
            if(e.getId()==employe.getId()){
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean rechercheEmployer(String nom) {
        for(Employe e:list){
            if(e.getNom().equals(nom)){
                return true;
            }
        }
        return false;
    }

    @Override
    public void displayEmploye() {
        for(Employe e:list){
            System.out.println(e);
        }

    }

    @Override
    public void trierEmployerParID() {
        Collections.sort(list);
    }

    @Override
    public void trierEmployerParNomDepartementetGrade() {


    }
}
