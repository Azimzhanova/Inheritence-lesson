package homeworkLMS;

public class Singer extends Person{
    private String bandName;

    public Singer(String name, String designation, String bandName) {
        super(name, designation);
        this.bandName = bandName;
    }

    public String getBandName() {
        return bandName;
    }

    public void setBandName(String bandName) {
        this.bandName = bandName;
    }

    //methods
    public void singing(){
        System.out.println(getName() + " is singing in band " + bandName);
    }
    public void playGuitar(){
        System.out.println(getName() + " is playing guitar in band " + bandName);
    }

    @Override
    public String toString() {
        return super.toString() + "Band name: " + bandName;
    }
}
