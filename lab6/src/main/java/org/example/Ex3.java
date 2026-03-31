package org.example;

import java.util.HashMap;
import java.util.Map;

public class Ex3 {
    static void main() {
        Map<String, String> dictEngMon = new HashMap<>();
        dictEngMon.put("object", "обьект");
        dictEngMon.put("class", "класс");
        dictEngMon.put("oriented", "хандлагат");
        System.out.println(dictEngMon);
        for (Map.Entry<String, String> ent : dictEngMon.entrySet()) {
            System.out.println(ent.getKey() + " - " + ent.getValue());
        }
        String search = "object";
        if (dictEngMon.containsKey("object")) {
            System.out.println(dictEngMon.get(search));
        }

        System.out.println(dictEngMon.remove(search) + " removed");
        System.out.println("size is " + dictEngMon.size());
    }
}
