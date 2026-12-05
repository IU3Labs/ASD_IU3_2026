package task_10;
import java.io.*; import java.util.*;
/** Задача 10. Индекс последнего элемента, кратного k (k != 0). */
public final class Task10 {
 private Task10() {}
 public static int lastDivisibleIndex(int[] a,int k){Objects.requireNonNull(a);if(k==0)throw new IllegalArgumentException("k не может быть равен 0");for(int i=a.length-1;i>=0;i--)if(a[i]%k==0)return i;return -1;}
 public static void solve(Scanner in,PrintWriter out){int n=in.nextInt();int[] a=task_1.Task1.read(in,n);out.println(lastDivisibleIndex(a,in.nextInt()));}
 public static void main(String[] args){solve(new Scanner(System.in),new PrintWriter(System.out,true));}
}
