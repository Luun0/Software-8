package org.example;

public class  DisplayVisitor implements MessageVisitor {
    @Override
    public void visit(TextMessage message) {
        System.out.println("Text: " + message.getText());
    }

    @Override
    public void visit(ImageMessage message) {
        System.out.println("Image: " + message.getImageUrl());
    }

    @Override
    public void visit(VideoMessage message) {
        System.out.println("Video: " + message.getVideoUrl());
    }
}