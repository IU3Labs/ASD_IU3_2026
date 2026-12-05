package task_2;
import java.io.*; import java.util.*;
/** Задача 2. Индекс первого вхождения элемента или -1. */
public final class Task2 {
 private Task2() {}
 public static int firstIndex(int[] a,int x){Objects.requireNonNull(a);for(int i=0;i<a.length;i++)if(a[i]==x)return i;return -1;}
 public static void solve(Scanner in,PrintWriter out){int n=in.nextInt();int[] a=task_1.Task1.read(in,n);int x=in.nextInt();out.println(firstIndex(a,x));}
 public static void main(String[] args){solve(new Scanner(System.in),new PrintWriter(System.out,true));}
}
