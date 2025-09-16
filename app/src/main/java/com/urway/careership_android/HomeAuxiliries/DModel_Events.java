package com.urway.careership_android.HomeAuxiliries;

public class DModel_Events {

    String id, name,description, image, date, time, count;

    public DModel_Events(String _id, String _name, String _description, String _image,
                         String _date, String _time, String _count){
        this.id = _id;
        this.name = _name;
        this.description = _description;
        this.image = _image;
        this.date = _date;
        this.time = _time;
        this.count = _count;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getTime() {
        return time;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getDate() {
        return date;
    }

    public void setCount(String count) {
        this.count = count;
    }

    public String getCount() {
        return count;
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
}
