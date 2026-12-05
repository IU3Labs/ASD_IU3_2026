package task_1;
import java.io.*; import java.util.*;
/** Задача 1. Максимум и минимум: вернуть {минимум, максимум}. */
public final class Task1 {
 private Task1() {}
 public static int[] minMax(int[] a) { Objects.requireNonNull(a); if(a.length==0) throw new IllegalArgumentException("Массив пуст"); int min=a[0], max=a[0]; for(int v:a){if(v<min)min=v;if(v>max)max=v;} return new int[]{min,max}; }
 public static void solve(Scanner in, PrintWriter out){int n=in.nextInt(); int[] a=read(in,n); int[] r=minMax(a); out.println(r[0]+" "+r[1]);}
 public static int[] read(Scanner in,int n){if(n<1)throw new IllegalArgumentException("n должно быть положительным");int[] a=new int[n];for(int i=0;i<n;i++)a[i]=in.nextInt();return a;}
 public static void main(String[] args){solve(new Scanner(System.in),new PrintWriter(System.out,true));}
}
