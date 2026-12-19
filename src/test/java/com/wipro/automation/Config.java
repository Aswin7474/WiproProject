package com.wipro.automation;
import java.util.Properties;
public final class Config {
 private static final Properties P = new Properties();
 static { try(var in=Config.class.getResourceAsStream("/config.properties")) { P.load(in); } catch(Exception e){throw new ExceptionInInitializerError(e);} }
 public static String get(String key) {
 return System.getProperty(key, System.getenv().getOrDefault(key.toUpperCase().replace('.','_'),P.getProperty(key,"")));
 }
 private Config(){}
}
