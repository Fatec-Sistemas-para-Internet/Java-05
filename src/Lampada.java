public class Lampada {
    private boolean ligada = false;

    public Lampada(boolean ligada) { this.ligada = ligada; }
    public boolean isLigada() { return ligada; }
    public void setLigada(boolean ligada) { this.ligada = ligada; }

    public void ligar(){
        setLigada(true);
        System.out.println("ELA TA LIGADINHA PRA FCARALHOOOOOOOOOOO SEU FDP");
    }
    public void desligar(){
        setLigada(false);
        System.out.println("porque. voce. desligou seu IDIOTA DO CARLAHO????");
    }

}
