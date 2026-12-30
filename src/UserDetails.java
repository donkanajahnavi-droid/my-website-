public class UserDetails {
    private final int userId;
    private final String name;
    private final String phone;

    public UserDetails(int userId, String name, String phone) {
        this.userId = userId;
        this.name = name;
        this.phone = phone;
    }

    public int getUserId() { return userId; }
    public String getName() { return name; }
    public String getPhone() { return phone; }

    @Override
    public String toString() {
        return userId + " | " + name + " | " + phone;
    }
}
