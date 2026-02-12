package Idit.Common.Utils;

public class StringUtils {

    /**
     * Replaces numbered placeholders in a template string with the given values.
     * @param text
     * @param values
     * @return
     */
    public static String formatString(String text, Object... values){
        if (text == null) return null;
        StringBuilder builder = new StringBuilder(text);
        for (int i = 0; i<values.length; i++) {
            String placeHolder = "{"+i+"}";
            int index;
            if ((index = builder.indexOf(placeHolder)) != -1) {
                builder.replace(index, index+placeHolder.length(), String.valueOf(values[i]));
            }
        }
        return builder.toString();
    }
}
