package com.urway.careership_android.HomeAuxiliries;

public class DModel_Testimonials {

    String id, name, description, image;

    DModel_Testimonials(String _id, String _name, String _description, String _image){
        this.id = _id;
        this.name = _name;
        this.description= _description;
        this.image = _image;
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

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getImage() {
        return image;
    }
}
