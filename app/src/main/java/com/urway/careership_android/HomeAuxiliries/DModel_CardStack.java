package com.urway.careership_android.HomeAuxiliries;

import java.util.ArrayList;

public class DModel_CardStack {

    String name, location, job, id, tags, image;

    public void setImage(String image) {
        this.image = image;
    }

    public String getImage() {
        return image;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }

    public String getTags() {
        return tags;
    }

    ArrayList<String> intersetTags;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setIntersetTags(ArrayList<String> intersetTags) {
        this.intersetTags = intersetTags;
    }

    public ArrayList<String> getIntersetTags() {
        return intersetTags;
    }

    public void setJob(String job) {
        this.job = job;
    }

    public String getJob() {
        return job;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getLocation() {
        return location;
    }
}
