// Casey Martin
// 11720762

class Appliance{
    
    protected boolean isOn;

    public Appliance(boolean status){
        this.isOn = status;
    }

    public void Switch(boolean state) {
        this.isOn = state;
    }

    public void Operate() {
        if (this.isOn) {
            System.out.println("The appliance is running");
        }
        else{
                System.out.println("The appliance is off");
        }
    }
}

class Fan extends Appliance{

    protected int speedLevel;

    public Fan(boolean status, int speedlevel) {
        super(status);
        this.speedLevel = speedlevel;
    }

    @Override
    public void Operate() {
        if (isOn == false) {
            System.out.println("The Fan is off");
        }
        else {
            System.out.println("The fan is running at " + speedLevel);
        }
    }
}

class WashingMachine extends Appliance {
    private String mode;

    public WashingMachine(boolean status, String mode) {
        super(status);
        this.mode = mode;
    }

    @Override
    public void Operate() {
        if (isOn == false) {
            System.out.println("The Washing Machine is off");
        }
        else {
            System.out.println("The washing machine is on mode: " + mode);
        }
    }
}

public class Final {
    public static void main(String[] args) {
        //tests go here
        Appliance app = new Appliance(true);
        app.Operate();
        app.Switch(false);
        app.Operate();

        Fan fan = new Fan(true, 3);
        fan.Operate();
        fan.Switch(false);
        fan.Operate();

        WashingMachine wm = new WashingMachine(true, "Rinse");
        wm.Operate();
        wm.Switch(false);
        wm.Operate();
    }
}

