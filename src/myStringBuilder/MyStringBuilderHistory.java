package myStringBuilder;

import java.util.Stack;

public class MyStringBuilderHistory {

    private final Stack<MyStringBuilderSnapshot> history = new Stack<>();
    private final MyStringBuilderEditor editor;

    public MyStringBuilderHistory(MyStringBuilderEditor editor) {
        this.editor = editor;
        save();
    }

    public void save() {
        MyStringBuilderSnapshot snapshot = editor.createSnapshot();
        history.push(snapshot);
    }

    public void undo() {
        if (history.size() > 1) {
            history.pop();

            MyStringBuilderSnapshot previous = history.peek();
            editor.restoreFromSnapshot(previous);
            System.out.println("Восстановлено предидущее состояние: " + previous);
        } else {
            System.out.println("Невозможно восстановить - это начальное состояние");
        }
    }

    public void showHistory() {
        System.out.println("\nВ истории (" + history.size() + " состояний):");
        for (int i = 0; i < history.size(); i++) {
            System.out.println((i + 1) + ". " + history.get(i));
        }
    }
}
