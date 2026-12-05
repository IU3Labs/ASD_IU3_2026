package task_4;
import java.io.*; import java.util.*;
/** Задача 4. Все индексы элемента x в порядке возрастания. */
public final class Task4 {
 private Task4() {}
 public static int[] allIndices(int[] a,int x){Objects.requireNonNull(a);int count=0;for(int v:a)if(v==x)count++;int[] r=new int[count];for(int i=0,j=0;i<a.length;i++)if(a[i]==x)r[j++]=i;return r;}
 public static void solve(Scanner in,PrintWriter out){int n=in.nextInt();int[] a=task_1.Task1.read(in,n);int[] r=allIndices(a,in.nextInt());for(int i=0;i<r.length;i++){if(i>0)out.print(" ");out.print(r[i]);}out.println();}
 public static void main(String[] args){solve(new Scanner(System.in),new PrintWriter(System.out,true));}
}
