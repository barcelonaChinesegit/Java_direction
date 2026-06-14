package demo3;

public class Test {
    public static void main(String[] args) {
        Computer computer = new Computer();
        Mouse mouse =new Mouse();
        KeyBoard keyBoard = new KeyBoard();

        computer.opend();
        computer.useUsbDevice(mouse);
        computer.useUsbDevice(keyBoard);
        computer.close();
    }
}
