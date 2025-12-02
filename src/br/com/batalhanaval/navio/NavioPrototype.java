package br.com.batalhanaval.navio;


public class NavioPrototype {
    private final Navio prototype;

    public NavioPrototype(Navio prototype) {
        this.prototype = prototype;
    }

    public Navio createCopy() {
        return prototype.clone();
    }
}
