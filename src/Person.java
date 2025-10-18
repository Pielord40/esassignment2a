public class Person {
    private String name;
    private String address;
    private int age;
    private String phoneNum; //phone numbers are too large for integer

    Person(){
        name = "";
    }

    Person(String name, String address, int age, String phoneNum){
        this.name = name;
        this.address = address;
        this.age = age;
        this.phoneNum = phoneNum;
    }

    public void setName(String name){
        this.name = name;
    }
    public void setAddress(String address){
        this.address = address;
    }
    public void setAge(int age){
        this.age = age;
    }
    public void setPhoneNum(String phoneNum){
        this.phoneNum = phoneNum;
    }

    public String getName(){
        return name;
    }
    public String getAddress(){
        return address;
    }
    public int getAge(){
        return age;
    }
    public String getPhoneNum(){
        return phoneNum;
    }
    public void print(){
        System.out.printf("Name: %s\n" , name);
        System.out.printf("Address: %s\n", address);
        System.out.printf("Age: %d\n", age);
        System.out.printf("Phone Number: %s\n", phoneNum);
    }
}
