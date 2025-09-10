package com.es.surfbi.documents;

import javax.json.JsonObject;

import com.es.surfbi.util.DocumentFactory;


/*
 * Created by dsharma on 11/18/14.
 */
public class DateTemplate {
  public Integer year;
  public Integer month;
  public Integer day;

  public DateTemplate() {
  }
  public JsonObject toJson() {
   return DocumentFactory.createJsonFromClassObject(this, "0");
  }

  public String toString() {
    return toJson().toString();
  }
}

