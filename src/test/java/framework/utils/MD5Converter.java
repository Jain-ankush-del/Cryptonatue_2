package framework.utils;

import org.apache.commons.codec.digest.DigestUtils;

import static framework.Logger.info;

public class MD5Converter {

    public static String transformToMD5(String stringToConvert){
        String transformedString = DigestUtils.md5Hex(stringToConvert);
        info("String: " + stringToConvert + " was converted to: " + transformedString);
        return transformedString;
    }
}
