package com.urway.careership_android.HomeAuxiliries;

public class DModel_youWillLearn {

    String id, name;

    public DModel_youWillLearn(String _id, String _name){
        this.id = _id;
        this.name = _name;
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
