/**
 * Represents one person receiving Deferred Action for Childhood Arrivals (DACA).
 *
 * @author Travis Becker
 *
 * @version 1.0
 **/

// UML CLASS DIAGRAM:
/*
-----------------------------------------
DACArecipient
-----------------------------------------
- surname : String
- givenName : String
- uscisNumber : String
- countryOfOrigin : String
- birthday : int
- validFromDate : int
- expirationDate : int
- sex : char
-----------------------------------------
+ getSurname() : String
+ getGivenName() : String
+ getUscisNumber() : String
+ getCountryOfOrigin() : String
+ getBirthday() : int
+ getValidFromDate() : int
+ getExpirationDate() : int
+ getSex() : char
+ setSurname(String) : void
+ setGivenName(String) : void
+ setUscisNumber(String) : void
+ setCountryOfOrigin(String) : void
+ setBirthday(int) : void
+ setValidFromDate(int) : void
+ setExpirationDate(int) : void
+ setSex(char) : void
+ setAll(String, String, String, String, int, int, int, char) : void
-----------------------------------------
*/

public class DACArecipient
{
    /***** INSTANCE VARIABLES *****/

    private String surname;
    private String givenName;
    private String uscisNumber;
    private String countryOfOrigin;
    private int birthday;
    private int validFromDate;
    private int expirationDate;
    private char sex;


    /***** ACCESSORS *****/

    public String getSurname()
    {
        return surname;
    }

    public String getGivenName()
    {
        return givenName;
    }

    public String getUscisNumber()
    {
        return uscisNumber;
    }

    public String getCountryOfOrigin()
    {
        return countryOfOrigin;
    }

    public int getBirthday()
    {
        return birthday;
    }

    public int getValidFromDate()
    {
        return validFromDate;
    }

    public int getExpirationDate()
    {
        return expirationDate;
    }

    public char getSex()
    {
        return sex;
    }


    /***** MUTATORS *****/

    public void setSurname(String surname)
    {
        this.surname = surname;
    }

    public void setGivenName(String givenName)
    {
        this.givenName = givenName;
    }

    public void setUscisNumber(String uscisNumber)
    {
        this.uscisNumber = uscisNumber;
    }

    public void setCountryOfOrigin(String countryOfOrigin)
    {
        this.countryOfOrigin = countryOfOrigin;
    }

    public void setBirthday(int birthday)
    {
        this.birthday = birthday;
    }

    public void setValidFromDate(int validFromDate)
    {
        this.validFromDate = validFromDate;
    }

    public void setExpirationDate(int expirationDate)
    {
        this.expirationDate = expirationDate;
    }

    public void setSex(char sex)
    {
        this.sex = sex;
    }


    /**
     * Sets all instance variables for a DACA recipient.
     */
    public void setAll(String surname, String givenName, String uscisNumber,
                       String countryOfOrigin, int birthday,
                       int validFromDate, int expirationDate, char sex)
    {
        this.surname = surname;
        this.givenName = givenName;
        this.uscisNumber = uscisNumber;
        this.countryOfOrigin = countryOfOrigin;
        this.birthday = birthday;
        this.validFromDate = validFromDate;
        this.expirationDate = expirationDate;
        this.sex = sex;
    }
}