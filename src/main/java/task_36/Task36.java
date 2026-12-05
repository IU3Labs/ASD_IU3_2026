package task_36;
import java.io.*; import java.util.*;
/** Задача 36. Массив префиксных (бегущих) сумм. */
public final class Task36 {
 private Task36() {}
 public static long[] runningSum(int[] a){Objects.requireNonNull(a);long[] r=new long[a.length];long sum=0;for(int i=0;i<a.length;i++){sum+=a[i];r[i]=sum;}return r;}
 public static void solve(Scanner in,PrintWriter out){int n=in.nextInt();long[] r=runningSum(task_1.Task1.read(in,n));for(int i=0;i<r.length;i++){if(i>0)out.print(" ");out.print(r[i]);}out.println();}
 public static void main(String[] args){solve(new Scanner(System.in),new PrintWriter(System.out,true));}
}
