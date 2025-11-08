package org.example;

public class ExportVisitor implements MessageVisitor {
    @Override
    public void visit(TextMessage message) {
        System.out.println("[EXPORT] Text -> " + message.getText());
    }

    @Override
    public void visit(ImageMessage message) {
        System.out.println("[EXPORT] Image -> " + message.getImageUrl());
    }

    @Override
    public void visit(VideoMessage message) {
        System.out.println("[EXPORT] Video -> " + message.getVideoUrl());
    }
}