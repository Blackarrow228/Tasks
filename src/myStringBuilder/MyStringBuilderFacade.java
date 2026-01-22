package myStringBuilder;

public class MyStringBuilderFacade {
    private final MyStringBuilderEditor editor;
    private final MyStringBuilderHistory history;

    public MyStringBuilderFacade(String text) {
        this.editor = new MyStringBuilderEditor(text);
        this.history = new MyStringBuilderHistory(editor);
    }

    public void append(String text) {
        editor.append(text);
        history.save();
    }

    public void setText(String text) {
        editor.setText(text);
        history.save();
    }

    public void undo() {
        history.undo();
    }

    public String getText() {
        return editor.getText();
    }

    public void printText() {
        editor.printText();
    }

    public void showHistory() {
        history.showHistory();
    }
}
