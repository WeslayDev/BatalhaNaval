package br.com.batalhanaval.navio;


public class NavioFactory {
    private final NavioPrototype portaAvioes;
    private final NavioPrototype navioBatalha;
    private final NavioPrototype cruzador;
    private final NavioPrototype submarino;
    private final NavioPrototype destroyer;

    public NavioFactory() {
        this.portaAvioes = new NavioPrototype(new Navio("Porta-aviões", 5));
        this.navioBatalha = new NavioPrototype(new Navio("Navio de Batalha", 4));
        this.cruzador = new NavioPrototype(new Navio("Cruzador", 3));
        this.submarino = new NavioPrototype(new Navio("Submarino", 3));
        this.destroyer = new NavioPrototype(new Navio("Destroyer", 2));
    }

    public Navio createPortaAvioes() { return portaAvioes.createCopy(); }
    public Navio createNavioBatalha() { return navioBatalha.createCopy(); }
    public Navio createCruzador() { return cruzador.createCopy(); }
    public Navio createSubmarino() { return submarino.createCopy(); }
    public Navio createDestroyer() { return destroyer.createCopy(); }
}
