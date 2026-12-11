package se.ecutbildning.leo.models;

public final class Contact {
    private String name;
    private String email;
    private String phone;

    public Contact(String name, String email, String phone) {
        setName(name);
        setEmail(email);
        setPhone(phone);
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public void setName(String name) {
        this.name = clean(name);
    }

    public void setEmail(String email) {
        this.email = clean(email).toLowerCase();
    }

    public void setPhone(String phone) {
        this.phone = clean(phone);
    }

    @Override
    public String toString() {
        return name + " | " + email + " | " + phone;
    }

    private static String clean(String value) {
        return value == null ? "" : value.trim();
    }
}
