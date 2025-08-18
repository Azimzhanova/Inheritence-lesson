package homeworkLMS;

public class Programmer extends Person{
    private String companyName;

    public Programmer(String name, String designation, String companyName) {
        super(name, designation);
        this.companyName = companyName;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    //method
    public void coding(){
        System.out.println(getName() + " is coding at " + companyName);
    }

    @Override
    public String toString() {
        return super.toString() + "Company name: " + companyName;
    }
}


