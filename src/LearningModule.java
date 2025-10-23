public class LearningModule {
    private String topic;
    private String content;

    public LearningModule(String topic, String content) {
        this.topic = topic;
        this.content = content;
    }

    public String getTopic() {
        return topic;
    }

    public String getContent() {
        return content;
    }
}
