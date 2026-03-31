package org.example.homework;

public class Month {
    private int[] dayTemp;

    public Month(int dayCount) {
        dayTemp = new int[dayCount];
    }

    public int getSize() {
        return dayTemp.length;
    }

    public int[] getDayTemp() {
        return dayTemp;
    }

    public void setDayTemp(int[] dayTemp) {
        this.dayTemp = dayTemp;
    }

    public String toString() {
        int counter = -1;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < dayTemp.length; i++) {
            counter++;
            if (counter == 7) {
                sb.append("\n");
                counter = 0;
            }
            sb.append(String.format("\t\t%d. (%d)", i + 1, dayTemp[i]));
        }
        return sb.toString();
    }
}
