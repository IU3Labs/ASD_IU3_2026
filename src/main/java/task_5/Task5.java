package task_5;
import java.io.*; import java.util.*;
/** Задача 5. Сумма элементов с чётными индексами. */
public final class Task5 {
 private Task5() {}
 public static long sumEvenIndices(int[] a){Objects.requireNonNull(a);long s=0;for(int i=0;i<a.length;i+=2)s+=a[i];return s;}
 public static void solve(Scanner in,PrintWriter out){int n=in.nextInt();out.println(sumEvenIndices(task_1.Task1.read(in,n)));}
 public static void main(String[] args){solve(new Scanner(System.in),new PrintWriter(System.out,true));}
}
