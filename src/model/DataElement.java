package model;

public interface DataElement {
    void accept(DataElementVisitor visitor);
}
