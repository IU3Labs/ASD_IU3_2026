package task_7;
import java.io.*; import java.util.*;
/** Задача 7. Второй по величине элемент; по условию все элементы различны. */
public final class Task7 {
 private Task7() {}
 public static int secondMaximum(int[] a){Objects.requireNonNull(a);if(a.length<2)throw new IllegalArgumentException("Нужно не менее двух элементов");int max=Integer.MIN_VALUE,second=Integer.MIN_VALUE;for(int v:a){if(v>max){second=max;max=v;}else if(v>second){second=v;}}return second;}
 public static void solve(Scanner in,PrintWriter out){int n=in.nextInt();out.println(secondMaximum(task_1.Task1.read(in,n)));}
 public static void main(String[] args){solve(new Scanner(System.in),new PrintWriter(System.out,true));}
}
