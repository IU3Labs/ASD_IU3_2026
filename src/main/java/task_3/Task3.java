package task_3;
import java.io.*; import java.util.*;
/** Задача 3. Подсчёт количества вхождений x. */
public final class Task3 {
 private Task3() {}
 public static int countOccurrences(int[] a,int x){Objects.requireNonNull(a);int c=0;for(int v:a)if(v==x)c++;return c;}
 public static void solve(Scanner in,PrintWriter out){int n=in.nextInt();int[] a=task_1.Task1.read(in,n);out.println(countOccurrences(a,in.nextInt()));}
 public static void main(String[] args){solve(new Scanner(System.in),new PrintWriter(System.out,true));}
}
