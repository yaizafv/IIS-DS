# Software Design Laboratory Class

**⚠️ IMPORTANT NOTE:** This repository will be **deleted** at the end of the course. Make sure to save any code you want to keep elsewhere.

## 🔬 Self-Review Checklist

**Compare** how this solution and your own handle the following points. Make sure you handled each one correctly:
- Did you have to change any existing class or interface to implement `ObjectDiagramVisitor`?
- If you wanted to remove `ObjectDiagramVisitor` and/or `PythonVisitor`, would you have to change any node?

## 🎨 Design Patterns Used

This solution uses the _Visitor_ design pattern.

## 🧠 Points for Reflection

### Bypassing accept method

The Visitor pattern specifies that a child node should be traversed by invoking its `accept` method. However, the
`visitInput` method in the `FormatterVisitor` class calls `visitVariable` directly instead of invoking `accept`.

```java
public Object visitInput(Input input) {
    out.print("input ");
    visitVariable(input.variable);
    out.println(";");
    return null;
}
```

Is this wrong? Should `accept` be used instead of calling `visitVariable` directly?

## ✏️ Proposed Exercise

The current `Visitor` interface is a basic version that does not allow parameters to be passed to child nodes during traversal, nor does it allow those nodes to return values. This may limit the implementation of certain visitors that require this functionality, which can be fairly common.

How could the current basic implementation be extended to support any type of visitor (whether or not it needs parameters and/or return values)? What changes would need to be made to the `Visitor` interface and to the nodes?
