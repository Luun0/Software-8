package org.example;

public class ImageMessage implements Message {
    private final String imageUrl;

    public ImageMessage(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    @Override
    public void accept(MessageVisitor visitor) {
        visitor.visit(this);
    }
}