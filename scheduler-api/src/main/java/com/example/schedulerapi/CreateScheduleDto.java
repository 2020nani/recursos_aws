package com.example.schedulerapi;

import java.util.Map;

public class CreateScheduleDto {

    private String name;
    private String scheduleExpression;
    private String queueArn;
    private String roleArn;
    private Map<String, Object> inputJson;
    public String getName(){return name;} public void setName(String n){this.name=n;}
    public String getScheduleExpression(){return scheduleExpression;} public void setScheduleExpression(String s){this.scheduleExpression=s;}
    public String getQueueArn(){return queueArn;} public void setQueueArn(String a){this.queueArn=a;}
    public String getRoleArn(){return roleArn;} public void setRoleArn(String r){this.roleArn=r;}
    public Map<String, Object> getInputJson(){return inputJson;}
    public void setInputJson(Map<String, Object> i){this.inputJson=i;}
}
