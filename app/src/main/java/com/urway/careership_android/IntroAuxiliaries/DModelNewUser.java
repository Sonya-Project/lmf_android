package com.urway.careership_android.IntroAuxiliaries;
import java.io.File;
import java.util.ArrayList;

/**
 * Created by bilalahmed on 04/05/2018.
 * bilalahmed.cs@live.com
 */

public class DModelNewUser {

    public String Name;
    public String Email;
    public String Phone;
    public String Password;
    public String VerfctnCode;
    public String Image;
    public String FirstName;
    public String MiddleName;
    public String LastName;
    public String FullName;
    public String DOB;
    public String Address;
    public String Gender;
    public File fileProfile , fileIdFront, fileIdBack, filePassport, fileUtilityBill, fileBankStatement, fileSocialSecurityNumber,
    fileRegisterMobileMoneyNumber, fileNewPropertyDevelopContract;
    public ArrayList<File> listFilesBankStatement;

    public DModelNewUser() {
        this.Name = "";
        this.Email = "";
        this.Phone = "";
        this.Password = "";
        this.VerfctnCode = "";
        this.FirstName = "";
        this.MiddleName = "";
        this.LastName = "";
        this.FullName = "";
        this.Address = "";
        this.Image = "";
        this.DOB = "";
        this.Gender = "";
        this.listFilesBankStatement = new ArrayList<>();
    }

    public DModelNewUser(String name, String email, String phone, String password, String verfctnCode) {
        Name = name;
        Email = email;
        Phone = phone;
        Password = password;
        VerfctnCode = verfctnCode;
    }
}
