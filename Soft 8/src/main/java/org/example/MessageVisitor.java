package org.example;

public interface MessageVisitor {
    void visit(TextMessage message);
    void visit(ImageMessage message);
    void visit(VideoMessage message);
}