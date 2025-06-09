package ru.gubarev.osgopui.models.ResponseModels;


import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class LoginMireaResponse {

    @Expose
    @SerializedName("title")
    private String title;

    @Expose
    @SerializedName("task")
    private String task;

    @Expose
    @SerializedName("result_code")
    private Integer resultCode;

    @Expose
    @SerializedName("variant")
    private Integer variant;

    public LoginMireaResponse() {
    }


    public LoginMireaResponse(String title, String task, Integer resultCode, Integer variant) {
        this.title = title;
        this.task = task;
        this.resultCode = resultCode;
        this.variant = variant;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTask() {
        return task;
    }

    public void setTask(String task) {
        this.task = task;
    }

    public Integer getResultCode() {
        return resultCode;
    }

    public void setResultCode(Integer resultCode) {
        this.resultCode = resultCode;
    }

    public Integer getVariant() {
        return variant;
    }

    public void setVariant(Integer variant) {
        this.variant = variant;
    }

    @Override
    public String toString() {
        return "Задание: " + title + '\n'
                + task + '\n'
                + "Вариант: " + variant;
    }
}
