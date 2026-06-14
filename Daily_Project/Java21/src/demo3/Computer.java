package demo3;

public class Computer {
    public void opend(){
        System.out.println("开机");
    }

    public void close(){
        System.out.println("关机");
    }

    public void useUsbDevice(USB usb){
        usb.openDevice();
        if (usb instanceof Mouse){
             ((Mouse) usb).click();
        }else if(usb instanceof KeyBoard){
            ((KeyBoard)usb).input();
        }
        usb.closeDevice();
    }
}
