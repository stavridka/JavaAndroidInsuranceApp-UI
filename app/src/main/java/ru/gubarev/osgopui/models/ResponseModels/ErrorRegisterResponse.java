package ru.gubarev.osgopui.models.ResponseModels;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.Map;

public class ErrorRegisterResponse {

    @Expose
    @SerializedName("errorMap")
    private Map<String,Object> errorMap;

    @Expose
    @SerializedName("timestamp")
    private long timestamp;

    public ErrorRegisterResponse() {
    }

    public ErrorRegisterResponse(Map<String, Object> errorMap, long timestamp) {
        this.errorMap = errorMap;
        this.timestamp = timestamp;
    }

    public Map<String, Object> getErrorMap() {
        return errorMap;
    }

    public void setErrorMap(Map<String, Object> errorMap) {
        this.errorMap = errorMap;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
}
