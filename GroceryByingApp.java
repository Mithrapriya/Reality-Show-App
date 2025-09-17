import java.util.ArrayList;

class User_details {
    int user_ID;
    String name ,password, email ;

    public User_details(int user_ID , String name, String password ,String email){
        this.user_ID= user_ID;
        this.name=name;
        this.password=password;
        this.email=email;

    }
}

class admin_details {
    int admin_ID;
    String name ,password, email ;

    public admin_details(int admin_ID , String name, String password ,String email){
        this.admin_ID= admin_ID;
        this.name=name;
        this.password=password;
        this.email=email;

    }
}

class validate_user{
    String name ;
    String password ;

    public validate_user(String name , String password){
        this.name=name;
        this.password=password;
    }

    public User_details user_validation(List<User_details> user){
               
    } 
}



class GroceryByingApp{
    public static void main (String[] args){
        List<User_details> user=new ArrayList<>();
        List<admin_details> admin=new ArrayList<>();
        List<cart_details> cart=new ArrayList<>();


    }
}