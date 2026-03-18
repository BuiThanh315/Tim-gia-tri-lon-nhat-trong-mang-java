import java.util.HashSet;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

public class FindMaxElement {
    public static void main(){
        int size;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập độ dài của mảng: ");
        size = scanner.nextInt();

        Set<Integer> set = new HashSet<>();
        Random num = new Random();
        while (set.size() < size){
            int randomNum = num.nextInt(100);
            set.add(randomNum);
        }
        int index = 0;
        int numberArray[] = new int[size];
        for (Integer x : set){
            numberArray[index] = x;
            index++;
        }
        System.out.println("Mảng số nguyên");
        for (int i = 0; i < numberArray.length; i++){
            System.out.print(numberArray[i] + " ");
        }
        System.out.println();

        int max = numberArray[0];
        int j = 0;
        for (int i = 1; i < numberArray.length; i++){
            if (max < numberArray[i]){
                max = numberArray[i];
                j = i+1;
            }
        }
        System.out.print("Giá trị lớn nhất là " + max + ", tìm thấy tại vị trí thứ " + j);
    }
}
