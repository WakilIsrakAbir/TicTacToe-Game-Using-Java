public class Player {

    public String name;
    public int age;
    public char gender;
    public String contact;
    protected String secret;
    ///  Create Constructors
    /// Empty Constructor

    Player() {}
    ///  Parameterized Constructor
    Player(String name, int age, char gender, String contact) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.contact = contact;
        this.secret = "Has lost 10 consecutive games";
    }
    public void display() {
        System.out.println("Printing Player Information");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Contact: " + contact);
        ///System.out.println("Secret: " + secret);
    }


}

