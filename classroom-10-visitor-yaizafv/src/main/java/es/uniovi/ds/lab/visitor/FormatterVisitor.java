package es.uniovi.ds.lab.visitor;

import static java.lang.System.*;

import es.uniovi.ds.lab.nodes.Program;
import es.uniovi.ds.lab.nodes.expressions.*;
import es.uniovi.ds.lab.nodes.statements.*;

public class FormatterVisitor implements Visitor {

    @Override
    public void visitProgram(Program program) {
        for (Statement statement : program.statements)
            statement.accept(this);
    }

    @Override
    public void visitInput(Input input) {
        out.print("input ");
        visitVariable(input.variable);
        out.println(";");
    }

    @Override
    public void visitPrint(Print print) {
        out.print("print ");
        print.expression.accept(this);
        out.println(";");
    }

    @Override
    public void visitArithmetic(Arithmetic arithmetic) {
        arithmetic.left.accept(this);
        out.print(" " + arithmetic.operator + " ");
        arithmetic.right.accept(this);
    }

    @Override
    public void visitVariable(Variable variable) {
        out.print(variable.name);
    }

}
