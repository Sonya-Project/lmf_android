package com.urway.careership_android.ActivitesAuxiliries;

public class DModel_ActivityCourses {

    String id, image, name, description, progress;
    int percentage;

    public DModel_ActivityCourses(String _id, String _image, String _name, String _description, String _progress,
                                  int _percentage){

        this.id =_id;
        this.image =_image;
        this.name =_name;
        this.description =_description;
        this.progress =_progress;
        this.percentage =_percentage;

    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getImage() {
        return image;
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

    public String getProgress() {
        return progress;
    }

    public void setProgress(String progress) {
        this.progress = progress;
    }

    public void setPercentage(int percentage) {
        this.percentage = percentage;
    }

    public int getPercentage() {
        return percentage;
    }
}
