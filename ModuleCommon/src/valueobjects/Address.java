package valueobjects;

public class Address {
    //Attributes
    private String street;
    private int houseNumber;
    private String city;
    private int postalCode;
    private String country;
    public Address(String street, int houseNumber,String city,int postalCode,String country){
        this.street = street;
        this.houseNumber = houseNumber;
        this.city = city;
        this.postalCode = postalCode;
        this.country = country;
    }
    //Getter
    public String getStreet() {
        return street;
    }
    public int getHouseNumber(){
        return houseNumber;
    }
    public String getCity(){
        return city;
    }
    public int getPostalCode(){
        return postalCode;

    }
    public String getCountry() {
        return country;
    }

    public String toString(){
        return "Street:" + street + "\n" + "House number:" + houseNumber + "\n" +
                "City:" + city + "\n" + "Postal code:" + postalCode + "\n" +
                "Country:" + country;
    }
}
