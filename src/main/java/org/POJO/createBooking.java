package org.POJO;

public class createBooking {

    private String firstname;
    private String lastname;
    private int totalprice;
    private Boolean depositpaid;
    private bookingdates bookingdates;
    private String additionalneeds;

    public String getadditionalneeds() {
        return additionalneeds;
    }

    public void setadditionalneeds(String additionalneeds) {
        this.additionalneeds = additionalneeds;
    }

    public org.POJO.bookingdates getbookingdates() {
        return bookingdates;
    }

    public void setbookingdates(org.POJO.bookingdates bookingdates) {
        this.bookingdates = bookingdates;
    }

    public String getfirstname() {
        return firstname;
    }

    public void setfirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getlastname() {
        return lastname;
    }

    public void setlastname(String lastname) {
        this.lastname = lastname;
    }

    public int gettotalprice() {
        return totalprice;
    }

    public void settotalprice(int totalprice) {
        this.totalprice = totalprice;
    }

    public Boolean getdepositpaid() {
        return depositpaid;
    }

    public void setdepositpaid(Boolean depositpaid) {
        this.depositpaid = depositpaid;
    }
}
