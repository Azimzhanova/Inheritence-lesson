package homeworkLMS;

public class Dancer extends Person{
    private String groupName;

    public Dancer(String name, String designation, String groupName) {
        super(name,designation);
        this.groupName = groupName;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    //method
    public void dancing(){
        System.out.println(getName() + " is dacing in group " + groupName);
    }

    @Override
    public String toString() {
        return super.toString() + "Group name: " + groupName;
    }
}
