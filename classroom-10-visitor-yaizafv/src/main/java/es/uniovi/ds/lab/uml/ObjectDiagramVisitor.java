package es.uniovi.ds.lab.uml;

import java.io.PrintWriter;
import java.util.*;

import es.uniovi.ds.lab.nodes.*;
import es.uniovi.ds.lab.nodes.expressions.*;
import es.uniovi.ds.lab.nodes.statements.*;
import es.uniovi.ds.lab.visitor.Visitor;

// IMPORTANT: Read the "✏️ Additional Instructions" section in 'README.md'

public class ObjectDiagramVisitor implements Visitor {

    private final PrintWriter writer;
    private final Map<Node, String> objectIds = new IdentityHashMap<>();

    public ObjectDiagramVisitor(PrintWriter writer) {
        this.writer = writer;
    }

    @Override
    public void visitProgram(Program program) {

        writer.println("@startuml");

        defineObject(program);
        for (Node child : program.statements) {
            child.accept(this);
            writeRelation(program, child);
        }

        writer.println("@enduml");
    }

    @Override
    public void visitInput(Input input) {
        defineObject(input);
        visitVariable(input.variable);
        writeRelation(input, input.variable);
    }

    @Override
    public void visitPrint(Print print) {
        defineObject(print);
        print.expression.accept(this);
        writeRelation(print, print.expression);
    }

    @Override
    public void visitArithmetic(Arithmetic arithmetic) {
        defineObject(arithmetic, new Field("operator", arithmetic.operator));
        arithmetic.left.accept(this);
        arithmetic.right.accept(this);
        writeRelation(arithmetic, arithmetic.left, "left");
        writeRelation(arithmetic, arithmetic.right, "right");
    }

    @Override
    public void visitVariable(Variable variable) {
        defineObject(variable, new Field("name", variable.name));
    }

    //# Auxiliary methods -----------------------------------

    // Define an object without fields
    //      object "Print" as obj5
    private void defineObject(Node node) {
        String nodeClassName = node.getClass().getSimpleName();
        writer.printf("object \"%s\" as %s%n", nodeClassName, getObjectId(node));
    }

    // Define an object with fields.
    //      object "Arithmetic" as obj6 {
    //          operator = "*"
    //      }
    private void defineObject(Node node, Field... fields) {
        String nodeClassName = node.getClass().getSimpleName();
        writer.printf("object \"%s\" as %s {%n", nodeClassName, getObjectId(node));
        for (Field field : fields)
            writer.printf("    %s = \"%s\"%n", field.name(), field.value());
        writer.printf("}%n");
    }

    // Write a relation without a label:
    //      obj5 *-- obj6
    private void writeRelation(Node parent, Node child) {
        writer.printf("%s *-- %s%n", getObjectId(parent), getObjectId(child));
    }

    // Write a relation with a label:
    //      obj6 *-- obj7 : left
    private void writeRelation(Node parent, Node child, String label) {
        writer.printf("%s *-- %s : %s%n", getObjectId(parent), getObjectId(child), label);
    }

    // Get the object id for a node, creating it if it does not exist yet
    private String getObjectId(Node node) {
        return objectIds.computeIfAbsent(node, n -> "obj" + objectIds.size());
    }

}

record Field(String name, String value) {
}
