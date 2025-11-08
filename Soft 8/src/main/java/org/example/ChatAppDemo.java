package org.example;

import java.util.*;

public class ChatAppDemo {
    public static void main(String[] args) {
        List<Message> messages = new ArrayList<>();
        messages.add(new TextMessage("Hello"));
        messages.add(new ImageMessage("https://img.com/pic.jpg"));
        messages.add(new VideoMessage("https://vid.com/video.mp4"));

        MessageVisitor display = new DisplayVisitor();
        MessageVisitor export = new ExportVisitor();

        for (Message m : messages) {
            m.accept(display);
        }

        System.out.println("---");

        for (Message m : messages) {
            m.accept(export);
        }
    }
}