package task_9;
import java.io.*; import java.util.*;
/** Задача 9. Проверка неубывания массива. */
public final class Task9 {
 private Task9() {}
 public static boolean isNonDecreasing(int[] a){Objects.requireNonNull(a);for(int i=1;i<a.length;i++)if(a[i]<a[i-1])return false;return true;}
 public static void solve(Scanner in,PrintWriter out){int n=in.nextInt();out.println(isNonDecreasing(task_1.Task1.read(in,n))?"YES":"NO");}
 public static void main(String[] args){solve(new Scanner(System.in),new PrintWriter(System.out,true));}
}
