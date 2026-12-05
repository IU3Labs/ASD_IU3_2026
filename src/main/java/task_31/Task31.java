package task_31;
import java.io.*; import java.math.BigInteger; import java.util.*;
/** Задача 31. Точное скалярное произведение двух массивов одинаковой длины. */
public final class Task31 {
 private Task31() {}
 public static BigInteger dotProduct(int[] a,int[] b){Objects.requireNonNull(a);Objects.requireNonNull(b);if(a.length!=b.length)throw new IllegalArgumentException("Длины массивов должны совпадать");BigInteger s=BigInteger.ZERO;for(int i=0;i<a.length;i++)s=s.add(BigInteger.valueOf(a[i]).multiply(BigInteger.valueOf(b[i])));return s;}
 public static void solve(Scanner in,PrintWriter out){int n=in.nextInt();int[] a=task_1.Task1.read(in,n),b=task_1.Task1.read(in,n);out.println(dotProduct(a,b));}
 public static void main(String[] args){solve(new Scanner(System.in),new PrintWriter(System.out,true));}
}
