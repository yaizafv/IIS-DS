package es.uniovi.ds.lab.main;

import java.io.*;
import java.util.List;

import es.uniovi.ds.lab.nodes.Program;
import es.uniovi.ds.lab.nodes.expressions.*;
import es.uniovi.ds.lab.nodes.statements.*;
import es.uniovi.ds.lab.python.PythonVisitor;
import es.uniovi.ds.lab.uml.ObjectDiagramVisitor;
import es.uniovi.ds.lab.visitor.FormatterVisitor;

public class Main {

    public static void main(String[] args) throws FileNotFoundException {

        Program program = createAreaProgram();
        // Program program = createCubeProgram();

        System.out.println("Formatting program using FormatterVisitor -------------");
        var formatter = new FormatterVisitor();
        formatter.visitProgram(program);

        System.out.println("Translating program to Python using PythonVisitor ------------------------");
        var translator = new PythonVisitor();
        translator.visitProgram(program);

        System.out.println("Generating the object diagram using ObjectDiagramVisitor -------------");
        try (var writer = new PrintWriter("object_diagram.txt")) {
            var diagramGenerator = new ObjectDiagramVisitor(writer);
            diagramGenerator.visitProgram(program);
        }
        System.out.println("Done. Check the 'object_diagram.txt' file in 'https://editor.plantuml.com'");

    }

    private static Program createAreaProgram() {
        /*
        * input height;
        * input width;
        * print height * width;
        */

        // input height;
        var heightInput = new Input(new Variable("height"));

        // input width;
        var widthInput = new Input(new Variable("width"));

        // print height * width;
        var printResult = new Print(new Arithmetic(new Variable("height"), "*", new Variable("width")));

        // Create program
        return new Program(List.of(heightInput, widthInput, printResult));
    }

    private static Program createCubeProgram() {
        /*
        * input number;
        * print number * number * number;
        */

        // input number;
        var numberInput = new Input(new Variable("number"));

        // print (number * number) * number;
        Arithmetic leftExpression = new Arithmetic(new Variable("number"), "*", new Variable("number"));
        Variable rightExpression = new Variable("number");
        var printResult = new Print(new Arithmetic(leftExpression, "*", rightExpression));

        // Create program
        return new Program(List.of(numberInput, printResult));
    }

}
