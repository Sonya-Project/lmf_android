package com.urway.careership_android.HomeAuxiliries;

public class DModel_Categories {

    String id, name, image;

    public DModel_Categories(String _id, String _name, String _image){
        this.id = _id;
        this.name = _name;
        this.image = _image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getImage() {
        return image;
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
}
