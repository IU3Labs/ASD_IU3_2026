package task_26;
import java.io.*; import java.util.*;
/** Задача 26. Произведение элементов по модулю 1_000_000_007. */
public final class Task26 {
 public static final long MOD=1_000_000_007L; private Task26() {}
 public static long productModulo(int[] a){Objects.requireNonNull(a);long p=1;for(int v:a)p=(p*Math.floorMod((long)v,MOD))%MOD;return p;}
 public static void solve(Scanner in,PrintWriter out){int n=in.nextInt();out.println(productModulo(task_1.Task1.read(in,n)));}
 public static void main(String[] args){solve(new Scanner(System.in),new PrintWriter(System.out,true));}
}
