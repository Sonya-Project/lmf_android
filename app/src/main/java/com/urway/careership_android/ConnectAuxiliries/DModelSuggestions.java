package com.urway.careership_android.ConnectAuxiliries;

public class DModelSuggestions {
    String id, image, name, descriptions, role, school;

    DModelSuggestions(String _id,String _image, String _name, String _descriptions, String _role, String _school){
        this.id = _id;
        this.image = _image;
        this.name = _name;
        this.descriptions = _descriptions;
        this.role = _role;
        this.school = _school;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getImage() {
        return image;
    }

    public void setDescriptions(String descriptions) {
        this.descriptions = descriptions;
    }

    public String getDescriptions() {
        return descriptions;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getRole() {
        return role;
    }

    public void setSchool(String school) {
        this.school = school;
    }

    public String getSchool() {
        return school;
    }
}
