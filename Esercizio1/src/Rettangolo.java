public class Rettangolo {
    private double altezza;
    private double larghezza;

    public Rettangolo(double altezza, double larghezza){
        this.altezza=altezza;
        this.larghezza=larghezza;
    }

    public double getAltezza(){
        return altezza;
    }

    public void setLarghezza(double larghezza){
        this.larghezza=larghezza;
    }

    public double calcolaArea(){
        return altezza*larghezza;
    }

    public double calcolaPerimetro(){
        return 2*(altezza*larghezza);
    }

    public void stampaRettangolo(){
        System.out.println("Area: "+calcolaArea());
        System.out.println("Perimetro: "+calcolaPerimetro());
    }

    public static void stampaDueRettagoli(Rettangolo r1, Rettangolo r2){
        System.out.println("Primo rettangolo: ");
        r1.stampaRettangolo();
        System.out.println("Secondo rettangolo: ");
        r2.stampaRettangolo();

        double sommaAree=r1.calcolaArea()+r2.calcolaArea();
        double sommaPerimetro=r1.calcolaPerimetro()+r2.calcolaPerimetro();

        System.out.println("\nSomma delle aree: "+sommaAree);
        System.out.println("\nSomma dei perimetri: "+sommaPerimetro);
    }
}
