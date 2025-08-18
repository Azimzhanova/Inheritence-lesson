package homeworkLMS;

public class Main {
    public static void main(String[] args) {

        Programmer programmer = new Programmer("Kuban","backend developer","google");
        Dancer dancer = new Dancer("Gulnaz","professional dancer","DanceStars");
        Singer singer = new Singer("Mirbek","lead vocalist","RockWaves");

        System.out.println(programmer);
        System.out.println(dancer);
        System.out.println(singer);

        programmer.learn();
        programmer.walk();
        programmer.eat();
        programmer.coding();

        dancer.learn();
        dancer.walk();
        dancer.eat();
        dancer.dancing();

        singer.learn();
        singer.walk();
        singer.eat();
        singer.singing();
        singer.playGuitar();

    }
}
