package org.example;

public class Main {
    static void main() {
        LessonGrade[] lessons = {
                new LessonGrade("M.101", "Математик I", 'A', 85),
                new LessonGrade("P.101", "Физик I", 'A', 72),
                new LessonGrade("CS.101", "Програмчлалын үндэс", 'B', 95),
                new LessonGrade("E.101", "Англи хэл I", 'A', 88),
                new LessonGrade("H.101", "Түүх", 'B', 65),
                new LessonGrade("A.101", "Дүрслэх урлаг", 'A', 92),
                new LessonGrade("CS.102", "ОХП", 'B', 78),
                new LessonGrade("M.102", "Математик шинжилгээ", 'B', 81),
                new LessonGrade("P.102", "Физик II", 'B', 69),
                new LessonGrade("S.1", "Биеийн тамир", 'A', 100)
        };
        //1
        bubbleSortByGradeReverse(lessons);
        printArray(lessons);
        //2
        insertionSortBySemester(lessons);
        printArray(lessons);
        //3
        String searchCode = "CS.102";
        boolean linearResult = linearSearch(lessons, searchCode);
        if (linearResult) System.out.println("Олдсон");
        else System.out.println("Олдоогүй");
        //4
        bubbleSortByGrade(lessons);
        int index = binarySearch(lessons, 85);
        if (index != -1) {
            System.out.println(lessons[index]);
        } else
            System.out.println("Олдоогүй");
    }

    public static void bubbleSortByGradeReverse(LessonGrade[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].getGrade() < arr[j + 1].getGrade()) {
                    LessonGrade temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void bubbleSortByGrade(LessonGrade[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].getGrade() > arr[j + 1].getGrade()) {
                    LessonGrade temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void insertionSortBySemester(LessonGrade[] arr) {
        for (int i = 1; i < arr.length; i++) {
            LessonGrade key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j].getSemester() > key.getSemester()) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    public static boolean linearSearch(LessonGrade[] arr, String code) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].getLessonCode().equals(code)) return true;
        }
        return false;
    }

    public static int binarySearch(LessonGrade[] arr, int targetGrade) {
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid].getGrade() == targetGrade) return mid;
            if (arr[mid].getGrade() < targetGrade) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    public static void printArray(LessonGrade[] arr) {
        for (LessonGrade l : arr) System.out.println(l);
    }
}
