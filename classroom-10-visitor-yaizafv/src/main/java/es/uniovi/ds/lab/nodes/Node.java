package es.uniovi.ds.lab.nodes;

import es.uniovi.ds.lab.visitor.Visitor;

public interface Node {
    void accept(Visitor visitor);
}
