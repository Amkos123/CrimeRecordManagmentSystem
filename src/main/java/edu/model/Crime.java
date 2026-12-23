package edu.model;

import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.types.ObjectId;

public class Crime
{ @BsonId
    private ObjectId id;
    private String crimeId;
    private String Title;
    private CrimeType type;
    private String location;
    private String date;
    private String status;
    private Integer XCordinate;
    private Integer YCordinate;

    //prazan konstruktor
    public Crime() {

    }
    //konstruktor sa parametrima
    public Crime(String crimeId, String title, CrimeType type, String location, String date, String status,Integer XCordinate,Integer YCordinate) {
        this.crimeId = crimeId;
        this.Title = title;
        this.type = type;
        this.location = location;
        this.date = date;
        this.status = status;
        this.XCordinate = XCordinate;
        this.YCordinate = YCordinate;
    }
    //setteri i getteri
    public String getCrimeId() {
        return crimeId;
    }
    public String getTitle() {
        return Title;
    }
    public CrimeType getType() {
        return type;
    }
    public String getLocation() {
        return location;
    }
    public String getDate() {
        return date;
    }
    public String getStatus() {
        return status;
    }
    public void setCrimeId(String crimeId) {
        this.crimeId = crimeId;
    }
    public void setTitle(String title) {
        this.Title = title;
    }
    public void setType(CrimeType type) {
        this.type = type;
    }
    public void setLocation(String location) {
        this.location = location;
    }
    public void setDate(String date) {
        this.date = date;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public ObjectId getId() {
        return id;
    }
    public void setId(ObjectId id) {
        this.id = id;
    }
    public Integer getXCordinate() {
        return XCordinate;
    }
    public void setXCordinate(Integer XCordinate) {
        this.XCordinate = XCordinate;
    }
    public Integer getYCordinate() {
        return YCordinate;
    }
    public void setYCordinate(Integer YCordinate) {
        this.YCordinate = YCordinate;
    }
    @Override
    public String toString() {
        return "Crime{" +
                "id=" + id +
                ", crimeId='" + crimeId + '\'' +
                ", Title='" + Title + '\'' +
                ", type=" + type +
                ", location='" + location + '\'' +
                ", date='" + date + '\'' +
                ", status='" + status + '\'' +
                ", XCordinate=" + XCordinate +
                ", YCordinate=" + YCordinate +
                '}';
    }
}
