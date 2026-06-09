package blooddonorfinderapp;

public class Donor {

private String name;
private String bloodGroup;
private String phone;
private String city;

public Donor(String name, String bloodGroup,
             String phone, String city) {

    this.name = name;
    this.bloodGroup = bloodGroup;
    this.phone = phone;
    this.city = city;
}

public String getName() {
    return name;
}

public String getBloodGroup() {
    return bloodGroup;
}

public String getPhone() {
    return phone;
}

public String getCity() {
    return city;
}


}

