package task_27;
import java.io.*; import java.math.BigInteger; import java.util.*;
/** Задача 27. Точная сумма квадратов элементов (BigInteger исключает переполнение). */
public final class Task27 {
 private Task27() {}
 public static BigInteger sumSquares(int[] a){Objects.requireNonNull(a);BigInteger s=BigInteger.ZERO;for(int v:a){BigInteger b=BigInteger.valueOf(v);s=s.add(b.multiply(b));}return s;}
 public static void solve(Scanner in,PrintWriter out){int n=in.nextInt();out.println(sumSquares(task_1.Task1.read(in,n)));}
 public static void main(String[] args){solve(new Scanner(System.in),new PrintWriter(System.out,true));}
}
