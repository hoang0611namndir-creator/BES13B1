public class Person {
    private String name;
    private String phone;
    private String mail;

    public Person() {
    }

    public Person(String name, String phone, String mail) {
        this.name = name;
        this.phone = phone;
        this.mail = mail;
    }

    public String getName() {
        return name;
    }

    public String getMail() {
        return mail;
    }

    public String getPhone() {
        return phone;
    }
}
