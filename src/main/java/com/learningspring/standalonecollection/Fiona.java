package com.learningspring.standalonecollection;

import java.util.List;
import java.util.Map;
import java.util.Properties;

public class Fiona {
    private List<String> friends;
    private Map<String,Integer> contacts;
    private Properties dataBaseConfig;

    public void setFriends(List<String> friends) {
        this.friends = friends;
    }

    public void setContacts(Map<String, Integer> contacts) {
        this.contacts = contacts;
    }

    public void setDataBaseConfig(Properties dataBaseConfig) {
        this.dataBaseConfig = dataBaseConfig;
    }

    @Override
    public String toString() {
        return "Fiona{" 
                + "\n\n\tfriends=" + friends 
                + "\n\n\tcontacts=" + contacts 
                + "\n\n\tdataBaseConfig=" + dataBaseConfig 
                + "\n\n\tListCLass: " + friends.getClass().getName()
                + "\n\n\tMapCLass: " + contacts.getClass().getName()
                + "\n\n\tPropertiesCLass: " + dataBaseConfig.getClass().getName()
                + "\n}";
    }
        
}
