package org.Resources;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;


public class utils {
    public static RequestSpecification req;
    public static ResponseSpecification res;

    public RequestSpecification reqSpec() throws IOException {
        req = new RequestSpecBuilder().setBaseUri(globalData("baseURL")).setAccept(ContentType.JSON).build();
        return req;
    }

    public ResponseSpecification resSpec(){
        res = new ResponseSpecBuilder().expectContentType("application/json").build();
        return res;
    }

    public String globalData(String key) throws IOException {
        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "/src/test/java/org/GlobalProperties/globalData.properties");
        prop.load(fis);
        return prop.getProperty(key);
    }
}
