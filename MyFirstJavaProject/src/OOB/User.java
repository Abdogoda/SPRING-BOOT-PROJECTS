package OOB;

public class User {
   String name, email, password;

    User(String name, String email, String password){
        this.name = name;
        this.email = email;
        this.password = password;
    }

    void login(String e, String p){
        if(email.equals(e) && password.equals(p)){
            System.out.println("You are logged in");
        }else{
            System.out.println("Invalid Credentials!");
        }
    }

    void print(){
        System.out.println(this.name + ": " + this.email);
    }

    void whoAmI(){
        System.out.println("You are " + this.name);
    }

    @Override
    public String toString(){
        return this.name + " is having email: " + this.email;
    }
}
