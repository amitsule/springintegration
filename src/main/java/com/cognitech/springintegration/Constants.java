package com.cognitech.springintegration;

public class Constants
{
    private Constants() { }

    public static final String GATEWAY_CHANNEL = "integration.gateway.channel";

    public static final String STUDENT_CHANNEL = "integration.student.gateway.channel";
    public static final String STUDENT_OBJECT_JSON_CHANNEL = "integration.student.objectToJson.channel";
    public static final String STUDENT_JSON_OBJECT_CHANNEL = "integration.student.jsonToObject.channel";
    public static final String STUDENT_JSON_OBJECT_FROM_TRANSFORMER_CHANNEL = "integration.student.jsonToObject.fromTransformer.channel";

    public static final String ROUTER_CHANNEL = "router.channel";
    public static final String STUDENT_ROUTER_CHANNEL = "student.router.channel";
    public static final String ADDRESS_ROUTER_CHANNEL = "address.router.channel";
}
