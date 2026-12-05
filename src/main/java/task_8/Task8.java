package task_8;
import java.io.*; import java.util.*;
/** Задача 8. Разделение массива на положительные и отрицательные элементы; нули пропускаются. */
public final class Task8 {
 private Task8() {}
 public static int[][] filterBySign(int[] a){Objects.requireNonNull(a);int p=0,m=0;for(int v:a){if(v>0)p++;else if(v<0)m++;}int[] pos=new int[p],neg=new int[m];int pi=0,ni=0;for(int v:a){if(v>0)pos[pi++]=v;else if(v<0)neg[ni++]=v;}return new int[][]{pos,neg};}
 public static void solve(Scanner in,PrintWriter out){int n=in.nextInt();int[][] r=filterBySign(task_1.Task1.read(in,n));for(int k=0;k<2;k++){for(int i=0;i<r[k].length;i++){if(i>0)out.print(" ");out.print(r[k][i]);}out.println();}}
 public static void main(String[] args){solve(new Scanner(System.in),new PrintWriter(System.out,true));}
}
