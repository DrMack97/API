package com.example;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Cat {
    private String id;
    private List<String> tags;
    @JsonProperty("createAt")
    private String url;
    private String mimeType;

    public Cat() {
    }

    public Cat(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<String> getTags() {
        return tags;
    }

    public void setTags(List<String> tags) {
        this.tags = tags;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getNineType() {
        return mimeType;
    }

    public void setNineType(String nineType) {
        this.mimeType = nineType;
    }

    @Override
    public String toString() {
        return "Cat [id=" + id + ", tags=" + tags + ", url=" + url + ", nineType=" + mimeType + "]";
    }

    

    
}
