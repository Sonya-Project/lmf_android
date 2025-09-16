package com.urway.careership_android.HomeAuxiliries;

public class DModel_Courses {

    String id, name,description, image;
    String time = null;
    String video;

    public DModel_Courses(String _id, String _name, String _description, String _image, String _time){
        this.id = _id;
        this.name = _name;
        this.description = _description;
        this.image = _image;
        this.time = _time;
    }

    public DModel_Courses(String _id, String _name, String _description, String _image, String _time, String _video){
        this.id = _id;
        this.name = _name;
        this.description = _description;
        this.image = _image;
        this.time = _time;
        this.video = _video;
    }


    public void setVideo(String video) {
        this.video = video;
    }

    public String getVideo() {
        return video;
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

    public void setTime(String time) {
        this.time = time;
    }

    public String getTime() {
        return time;
    }

}
