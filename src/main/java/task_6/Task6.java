package task_6;
import java.io.*; import java.util.*;
/** Задача 6. Количество элементов строго больше среднего арифметического. */
public final class Task6 {
 private Task6() {}
 public static int countAboveAverage(int[] a){Objects.requireNonNull(a);if(a.length==0)throw new IllegalArgumentException("Массив пуст");long sum=0;for(int v:a)sum+=v;int c=0;for(int v:a)if((long)v*a.length>sum)c++;return c;}
 public static void solve(Scanner in,PrintWriter out){int n=in.nextInt();out.println(countAboveAverage(task_1.Task1.read(in,n)));}
 public static void main(String[] args){solve(new Scanner(System.in),new PrintWriter(System.out,true));}
}
