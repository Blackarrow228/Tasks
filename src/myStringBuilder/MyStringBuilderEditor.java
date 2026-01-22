package myStringBuilder;

public class MyStringBuilderEditor {
    private String text;

    public MyStringBuilderEditor(String text) {
        this.text = text != null ? text : "";
    }

    public void append(String text) {
        if (text != null) {
            this.text += text;
        }
    }

    public void setText(String text) {
        this.text = text != null ? text : "";
    }

    public String getText() {
        return text;
    }

    public MyStringBuilderSnapshot createSnapshot() {
        return MyStringBuilderSnapshot.of(text);
    }

    public void restoreFromSnapshot(MyStringBuilderSnapshot snapshot) {
        if (snapshot != null) {
            this.text = snapshot.text();
        }
    }

    public void printText() {
        System.out.println(text);
    }
}
