package org.example.homework;

import java.lang.reflect.Array;
import java.util.*;

public class A {
    final static int MONTH = 12;


    static void main(String[] args) {
        // 1
        Random random = new Random();
        Map<Integer, int[]> rainfall = new HashMap<>();

        rainfall.put(1, new int[31]);
        rainfall.put(2, new int[28]);
        rainfall.put(3, new int[31]);
        rainfall.put(4, new int[30]);
        rainfall.put(5, new int[30]);
        rainfall.put(6, new int[30]);
        rainfall.put(7, new int[31]);
        rainfall.put(8, new int[29]);
        rainfall.put(9, new int[30]);
        rainfall.put(10, new int[31]);
        rainfall.put(11, new int[28]);
        rainfall.put(12, new int[31]);

        for (Map.Entry<Integer, int[]> entry : rainfall.entrySet()) {
            for (int i = 0; i < entry.getValue().length; i++) {
                entry.getValue()[i] = random.nextInt(-30, 31);
            }
        }

        //2
        int coldestTemp = Integer.MAX_VALUE;
        int hottestTemp = Integer.MIN_VALUE;

        for (Map.Entry<Integer, int[]> entry : rainfall.entrySet()) {
            for (int i = 0; i < entry.getValue().length; i++) {

                int currentTemp = entry.getValue()[i];

                if (currentTemp < coldestTemp) {
                    coldestTemp = currentTemp;
                } else if (currentTemp > hottestTemp) {
                    hottestTemp = currentTemp;
                }
            }
        }
        System.out.printf("Coldest day was %d C\n", coldestTemp);
        System.out.printf("Hottest day was %d C\n", hottestTemp);

        //3
        for (Map.Entry<Integer, int[]> entry : rainfall.entrySet()) {
            double sum = 0;
            int daysCount = entry.getValue().length;
            for (int j = 0; j < daysCount; j++) {
                sum += entry.getValue()[j];
            }
            System.out.printf("%d sariin dundaj = %.2f\n", entry.getKey(), sum / daysCount);
        }

        //4


        for (Map.Entry<Integer, int[]> entry : rainfall.entrySet()) {
            int hottestOfMonth = Integer.MIN_VALUE;
            int coldestOfMonth = Integer.MAX_VALUE;
            int daysCount = entry.getValue().length;

            for (int i = 0; i < daysCount; i++) {
                int currentDay = entry.getValue()[i];
                if (currentDay < coldestOfMonth) {
                    coldestOfMonth = currentDay;
                } else if (currentDay > hottestOfMonth) {
                    hottestOfMonth = currentDay;
                }
            }
            System.out.printf("%d sariin hamgiin haluun bolon huiten odriin zoruu : (%d) - (%d) = %d\n", entry.getKey(),
                    hottestOfMonth, coldestOfMonth,
                    hottestOfMonth - coldestOfMonth);
        }

        //5
        double sumAllDay = 0;
        double N = 0;
        for (Map.Entry<Integer, int[]> entry : rainfall.entrySet()) {
            int dayCountMonth = entry.getValue().length;
            N += dayCountMonth;
            for (int i = 0; i < entry.getValue().length; i++) {
                sumAllDay += entry.getValue()[i];
            }
        }
        double avgX = sumAllDay / N;

        double numerator = 0;
        for (Map.Entry<Integer, int[]> entry : rainfall.entrySet()) {
            for (int i = 0; i < entry.getValue().length; i++) {
                numerator += Math.pow(entry.getValue()[i] - avgX, 2);
            }
        }
        double mathStandard = Math.sqrt(numerator / N);
        System.out.println("MATH STANDARD = " + mathStandard);

        //6
        int[][] rainfall2 = new int[MONTH][];

        rainfall2[0] = new int[31];
        rainfall2[1] = new int[28];
        rainfall2[2] = new int[31];
        rainfall2[3] = new int[30];
        rainfall2[4] = new int[30];
        rainfall2[5] = new int[30];
        rainfall2[6] = new int[31];
        rainfall2[7] = new int[29];
        rainfall2[8] = new int[30];
        rainfall2[9] = new int[31];
        rainfall2[10] = new int[28];
        rainfall2[11] = new int[31];

        int monthIndex = 0;
        for (Map.Entry<Integer, int[]> entry : rainfall.entrySet()) {
            for (int i = 0; i < entry.getValue().length; i++) {
                rainfall2[monthIndex][i] = entry.getValue()[i];
            }
            monthIndex++;
        }

        //7
        Month[] rainfall3 = new Month[MONTH];
        for (int i = 0; i < rainfall3.length; i++) {
            rainfall3[i] = new Month(rainfall2[i].length);
            rainfall3[i].setDayTemp(rainfall2[i]);
        }

        for (int i = 0; i < MONTH; i++) {
            System.out.printf("%d SAR:\n", i + 1);
            System.out.println(rainfall3[i].toString());
        }
    }
}
