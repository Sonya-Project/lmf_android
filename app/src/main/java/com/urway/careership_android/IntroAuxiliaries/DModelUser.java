package com.urway.careership_android.IntroAuxiliaries;


import com.urway.careership_android.Utils.AppConstt;

/**
 * Created by bilalahmed on 04/05/2018.
 * bilalahmed.cs@live.com
 */

public class DModelUser {

    public int User_Id;
    public String bankId;
    public String FirstName;
    public String MiddleName;
    public String LastName;
    public String FullName;
    public String Email;
    public String interestTags;
    public String Gender;
    public String Phone;
    public String Address;
    public String Image;
    public String isAdmin;
    public String DOB;
    public String bankDetails;
    public String verificationStatus;
    public int Type;
    public boolean isPushOn;
    public boolean isLoggedIn;
    public String Authorization;

    public DModelUser() {
        this.User_Id = 0;
        this.FirstName = "";
        this.MiddleName = "";
        this.LastName = "";
        this.FullName = "";
        this.bankDetails = "";
        this.Email = "";
        this.interestTags = "";
        this.Gender = "";
        this.Address = "";
        this.Phone = "";
        this.Image = "";
        this.Type = AppConstt.UserType.DRIVER;
        this.isPushOn = true;
        this.isLoggedIn = false;
        this.Authorization = "";
        this.DOB = "";
        this.bankId = "";
        this.verificationStatus = "";
        this.isAdmin = "";
    }
}
