

public class Main {
    public static void main(String[] args){
        Rettangolo rett1=new Rettangolo(5,10);
        Rettangolo rett2=new Rettangolo(3,7);

        System.out.println("Primo rettangolo:\n");
        rett1.stampaRettangolo();

        System.out.println("\nSecondo rettangolo:\n");
        rett2.stampaRettangolo();

        System.out.println("\nConfrontodi due rettangoli:\n");
        Rettangolo.stampaDueRettagoli(rett1,rett2);

    }
}
