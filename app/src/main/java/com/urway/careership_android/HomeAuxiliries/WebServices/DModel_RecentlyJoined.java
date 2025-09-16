package com.urway.careership_android.HomeAuxiliries.WebServices;

public class DModel_RecentlyJoined {

    String id, name, image, description;

    public  DModel_RecentlyJoined(String _id, String _name, String _image){
        this.id =_id;
        this.name =_name;
        this.image =_image;
    }

    public  DModel_RecentlyJoined(String _id, String _name, String _image, String _description){
        this.id =_id;
        this.name =_name;
        this.image =_image;
        this.description = _description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getImage() {
        return image;
    }
}
