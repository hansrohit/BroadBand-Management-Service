package resources;

public class User {
    private int user_id;
    private String name;
    private String phone;
    private String email;
    private String password;
    private String role;

    public User(int user_id,String name,String phone,String email,String password,String role){
        this.user_id=user_id;
        this.name=name;
        this.phone=phone;
        this.email=email;
        this.password=password;
        this.role=role;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getRole(){
        return role;
    }

    public int getUser_id(){
        return user_id;
    }

    public String getName(){
        return name;
    }

    public String getPassword(){
        return  password;
    }

    public String getEmail(){
        return email;
    }

    public String getPhone(){
        return phone;
    }

    @Override
    public String toString(){
        return "User ID: "+user_id+" | Role: "+role+" | Name: "+name+" | Phone: "+phone+" | Email: "+email+" | password: "+password;
    }
}
