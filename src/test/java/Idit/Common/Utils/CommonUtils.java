package Idit.Common.Utils;

import Exceptions.FrameworkException;

import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CommonUtils {

    public static boolean compareStringArrays(String [] array1, String [] array2) {
        if (array1.length != array2.length){
            return false;
        }
        String[] firstArray = array1.clone();
        String[] secondArray = array2.clone();
        Arrays.sort(firstArray);
        Arrays.sort(secondArray);
        return Arrays.equals(firstArray, secondArray);
    }

    public static String extractTestUsingRegex(String text, String regex){
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(text);
        if(matcher.find()){
            return matcher.group(1).trim();
        }else {
            throw new FrameworkException("Match "+regex+" not found in text "+text);
        }
    }
}
