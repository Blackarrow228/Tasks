import myStringBuilder.MyStringBuilderFacade;

public class Main {
    public static void main(String[] args) {
        MyStringBuilderFacade stringBuilder = new MyStringBuilderFacade("Привет");
        stringBuilder.append("!");
        stringBuilder.append(" задачу");
        stringBuilder.append(" вроде");
        stringBuilder.append(" решил");
        stringBuilder.printText();
        stringBuilder.setText("или нет");
        stringBuilder.printText();
        stringBuilder.showHistory();
        stringBuilder.undo();
        stringBuilder.printText();
        stringBuilder.showHistory();
    }
}