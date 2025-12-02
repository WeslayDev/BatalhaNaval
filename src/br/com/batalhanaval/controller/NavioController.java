package br.com.batalhanaval.controller;

import br.com.batalhanaval.navio.NavioFactory;
import br.com.batalhanaval.navio.Navio;

public class NavioController {
    private final NavioFactory factory = new NavioFactory();

    public Navio createPortaAvioes() { return factory.createPortaAvioes(); }
    public Navio createNavioBatalha() { return factory.createNavioBatalha(); }
    public Navio createCruzador() { return factory.createCruzador(); }
    public Navio createSubmarino() { return factory.createSubmarino(); }
    public Navio createDestroyer() { return factory.createDestroyer(); }
}
