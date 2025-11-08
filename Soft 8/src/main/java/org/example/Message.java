package org.example;

public interface Message {
    void accept(MessageVisitor visitor);
}