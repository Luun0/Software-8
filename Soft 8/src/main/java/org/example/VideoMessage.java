package org.example;

public class VideoMessage implements Message {
    private final String videoUrl;

    public VideoMessage(String videoUrl) {
        this.videoUrl = videoUrl;
    }

    public String getVideoUrl() {
        return videoUrl;
    }

    @Override
    public void accept(MessageVisitor visitor) {
        visitor.visit(this);
    }
}