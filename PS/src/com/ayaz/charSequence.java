package com.ayaz;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class charSequence {

    public static String[] matcher(String string,String sequence){

        Pattern pattern = Pattern.compile(string);

        Matcher matcher = pattern.matcher(sequence);

        if(matcher.find()){
            return new String[]{ };
        }
        return null;
    }

    public static void main(String[] args) {
        String string = "geeks";
        String sequence = "geeksforgeeks";
        System.out.println(matcher(string,sequence));

    }
}
