package org.example;

import java.util.Map;
import java.util.TreeMap;

public class Nevkezelo {
    private String vezeteknev;
    private String keresztnev;

    public Nevkezelo(String teljesnev){
        String[] reszek = teljesnev.split(" ");
        this.vezeteknev = reszek[0];
        this.keresztnev = reszek[1];

    }

     public String getMonogram(){
        return vezeteknev.substring(0,1) + "." +keresztnev.substring(0,1);

     }


     public Map<Character,Integer> getBetuStatisztika(){
        Map<Character,Integer> stat = new TreeMap<>();
        String tisztanev = (vezeteknev + keresztnev).toLowerCase();

        for (char c:tisztanev.toCharArray()){
            stat.put(c, stat.getOrDefault(c,0)+1);
        }
        return stat;
     }


     public String getCsereltnev(){
        String vezeteknevEleje = vezeteknev.substring(0,2);
        String keresztnevEleje = keresztnev.substring(0,2);


        String ujvezeteknev = keresztnevEleje + vezeteknev.substring(2);
        String ujkeresztnev = vezeteknevEleje + keresztnev.substring(2);

        return ujvezeteknev + " " + ujkeresztnev;
     }

}
