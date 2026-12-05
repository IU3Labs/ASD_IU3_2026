package task_25;
import java.io.*; import java.util.*;
/** Задача 25. Сумма всех элементов массива. */
public final class Task25 {
 private Task25() {}
 public static long sum(int[] a){Objects.requireNonNull(a);long s=0;for(int v:a)s+=v;return s;}
 public static void solve(Scanner in,PrintWriter out){int n=in.nextInt();out.println(sum(task_1.Task1.read(in,n)));}
 public static void main(String[] args){solve(new Scanner(System.in),new PrintWriter(System.out,true));}
}
