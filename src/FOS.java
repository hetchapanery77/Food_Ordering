
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Scanner;

public class FOS {
    static Restaurants r;
    static Users usr;

    public static void main(String[] args) throws Exception {
        System.out.println("WELCOME TO THE FOOD ORDERING SYSTEM !! :)");
        Scanner sc = new Scanner(System.in);
        usr = new Users();
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/food_ordering_system", "root", "");
        // usr.register();
        // System.out.println();
        // System.out.println("Please Enter your Register email and Password for
        // login>>..");
        // System.out.print("Enter email: like this (namexx@gmail.com) : ");
        // String email = sc.next();
        // System.out.print("Enter password: {namexxxx} ");
        // String password = sc.next();
        // usr.login(email, password);

        r = new Restaurants();
        r.addRestro();

    }
}

class MenuItems {
    int menu_item_id;
    int restaurant_id;
    String name;
    String description;
    double price;

    public int getMenu_item_id() {
        return menu_item_id;
    }

    public void setMenu_item_id(int menu_item_id) {
        this.menu_item_id = menu_item_id;
    }

    public int getRestaurant_id() {
        return restaurant_id;
    }

    public void setRestaurant_id(int restaurant_id) {
        this.restaurant_id = restaurant_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

}

class Orders {
    int order_id;
    int user_id;
    int restaurant_id;
    String order_date;
    String order_status;
    double total_amount;
    String payment_method;

    public int getOrder_id() {
        return order_id;
    }

    public void setOrder_id(int order_id) {
        this.order_id = order_id;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public int getRestaurant_id() {
        return restaurant_id;
    }

    public void setRestaurant_id(int restaurant_id) {
        this.restaurant_id = restaurant_id;
    }

    public String getOrder_date() {
        return order_date;
    }

    public void setOrder_date(String order_date) {
        this.order_date = order_date;
    }

    public double getTotal_amount() {
        return total_amount;
    }

    public void setTotal_amount(double total_amount) {
        this.total_amount = total_amount;
    }

    public String getorder_status() {
        return order_status;
    }

    public void setorder_status(String order_status) {
        this.order_status = order_status;
    }

    public String getPayment_method() {
        return payment_method;
    }

    public void setPayment_method(String payment_method) {
        this.payment_method = payment_method;
    }

}

class OrderItems {
    int order_item_id;
    int order_id;
    int menu_item_id;
    int quantity;
    double price;

    public int getOrder_item_id() {
        return order_item_id;
    }

    public void setOrder_item_id(int order_item_id) {
        this.order_item_id = order_item_id;
    }

    public int getOrder_id() {
        return order_id;
    }

    public void setOrder_id(int order_id) {
        this.order_id = order_id;
    }

    public int getMenu_item_id() {
        return menu_item_id;
    }

    public void setMenu_item_id(int menu_item_id) {
        this.menu_item_id = menu_item_id;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

}

class Ratings {
    int user_id;

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public int getRestaurant_id() {
        return restaurant_id;
    }

    public void setRestaurant_id(int restaurant_id) {
        this.restaurant_id = restaurant_id;
    }

    public String getRatings() {
        return ratings;
    }

    public void setRatings(String ratings) {
        this.ratings = ratings;
    }

    int restaurant_id;
    String ratings;

}

class Restaurants {
    int restaurant_id;
    String name;
    String cuisine; // type of food
    String location;
    int maxorders;
    static int count = 1;
    static Scanner sc = new Scanner(System.in);
    static Connection conn;
    ArrayList<Restaurants> restro = new ArrayList<>();

    public int getRestaurant_id() {
        return restaurant_id;
    }

    public void setRestaurant_id(int restaurant_id) {
        this.restaurant_id = restaurant_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCuisine() {
        return cuisine;
    }

    public void setCuisine(String cuisine) {
        this.cuisine = cuisine;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void displayRestroList() {

    }

    public void addRestro() throws Exception {
        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/food_ordering_system", "root", "");
        this.restaurant_id = count++;
        System.out.print("Enter Restaurant name :");
        this.name = sc.nextLine();
        System.out.print("Enter cuisine: ");
        this.cuisine = sc.nextLine();
        System.out.print("Enter location: ");
        this.location = sc.nextLine();
        System.out.print("Enter maximum order handled by restaurant: ");
        // sc.nextLine();
        this.maxorders = sc.nextInt();

        this.restro.add(this); // adds restaurant object to ArrayList

        String query3 = "INSERT INTO restaurants(restaurant_id,name,cuisine,location,maxorders) VALUES (?,?,?,?,?)";
        PreparedStatement pst1 = conn.prepareStatement(query3);
        pst1.setInt(1, this.restaurant_id);
        pst1.setString(2, this.name);
        pst1.setString(3, this.cuisine);
        pst1.setString(4, this.location);
        pst1.setInt(5, this.maxorders);
        int r = pst1.executeUpdate();
        System.out.println((r > 0) ? "Insertion Success" : "Insertion Failed");
    }

    public void updateRestro() {

    }

    public void DeleteRestro() {

    }

}

class Users {
    int user_id;
    String name;
    String email;
    String password;
    String phone_number;
    String address;
    static Scanner sc = new Scanner(System.in);
    static Connection con;

    void register() throws SQLException {
        con = DriverManager.getConnection("jdbc:mysql://localhost:3306/food_ordering_system", "root", "");
        System.out.println("PLEASE REGISTER YOUR DETAILS FOR PROCESSING...");
        try {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter user_id: like {4-digits : xxxx} ");
            user_id = sc.nextInt();
            System.out.print("Enter name :");
            name = sc.next();
            System.out.print("Enter password : {like this namexxxx}: ");
            password = sc.next();
            System.out.print("Enter email like this --> {abc07@gmail.com}: ");
            email = sc.next();
            String q = "{call checkPresence(?,?)}";
            CallableStatement cst = con.prepareCall(q);
            cst.setString(1, email);
            cst.executeQuery();
            int r = cst.getInt(2);
            // System.out.println(r);
            if (r > 0) {
                System.out.println("---User Already Exists with that email address----");
                register();
            }
            boolean b = false;
            while (b == false) {
                System.out.print("Enter phone number {10digits : xxxxxxxxxx}: ");
                try {
                    phone_number = sc.next();
                    if (phone_number.matches("[0-9]+") && phone_number.length() == 10) {
                        b = true;
                    } else {
                        b = false;
                        System.out.println("phoone_number must contain  10 digits ONLY!..");
                    }
                } catch (Exception e) {
                    System.out.println("PLEASE ENTER your PHONE_number AGAIN!..");
                    System.out.println(e);
                    b = false;
                }
            }
            System.out.print("Enter address: {(only 15letters...)}");
            address = sc.next();
            String query1 = "INSERT INTO Users(user_id,name,email,password,phone_number,address) VALUES(?,?,?,?,?,?)";
            PreparedStatement prt = con.prepareStatement(query1);
            prt.setInt(1, user_id);
            prt.setString(2, name);
            prt.setString(3, email);
            prt.setString(4, password);
            prt.setString(5, phone_number);
            prt.setString(6, address);
            int r2 = prt.executeUpdate();
            System.out.println((r2 > 0) ? "insertion success" : "insertion failed");

        } catch (Exception e) {
            System.out.println("Something Went Wrong..");
            // System.out.println(e);
            e.printStackTrace();
        }
    }

    void login(String email, String password) throws Exception {
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/food_ordering_system", "root", "");
        String query2 = "SELECT password FROM Users WHERE email =email";
        Statement st2 = con.prepareStatement(query2);
        ResultSet rs2 = st2.executeQuery(query2);
        while (rs2.next()) {
            String originalpassword = rs2.getString("password");
            if (password.equals(originalpassword)) {
                System.out.println("LOGIN SUCCESSFULLY ");
                System.out.println("PROCEED TO SEE WHAT you want to order FROM the MENUITEMS AND RATINGS :)");
                System.out.println("Here are some best results you may like...>>");
            } else {
                System.out.println("LOGIN FAILED");
                System.out.println("If you want to login do this process agin in a correct way");
                int logincount = 0;
                if (logincount == 5) {
                    System.out.println("you tried more than 4 times login with another emailid!..");
                } else {
                    while (logincount != 5) {
                        System.out.println("Please Enter your Register email and Password for login>>..");
                        System.out.print("Enter email: ");
                        String newemail = sc.next();
                        System.out.print("Enter password: {namexxxx} ");
                        String newpassword = sc.next();
                        logincount++;
                        login(newemail, newpassword);
                    }
                }
            }
        }
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhone_number() {
        return phone_number;
    }

    public void setPhone_number(String phone_number) {
        this.phone_number = phone_number;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
