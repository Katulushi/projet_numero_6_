import java.time.LocalDate;

public class Main {
     public static void main(String[] args) {
       Pommade pommade = new Pommade();
       pommade.setNom_commercial("Canfre");
       pommade.setCode(345);
       pommade.setLaboratoire("Europe");
       pommade.setPrix((5000));
       pommade.setStock(50);
      pommade.setDate_expiration(LocalDate.of(2025,12,31));


       System.out.println("la pommade s'appelle :"+ pommade.getNom_commercial());
       System.out.println("code :" + pommade.getCode());
       System.out.println("le nom du labo est:" +pommade.getLaboratoire());
       System.out.println("le prix de la pommade est de:" +pommade.getPrix());
       System.out.println("le stock est de :"+pommade.getStock() );
       System.out.println("cette pommade expire :"+pommade.getDate_expiration());



     }

    }

