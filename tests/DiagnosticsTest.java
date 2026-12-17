package com.bodylab.watch;
public class DiagnosticsTest {
 public static void main(String[] args) {
  for(int code:new int[]{4,7,8,9,10,11,13,14,15,17,18}) {assert Diagnostics.failure(code); assert !Diagnostics.advice(code).contains("Unrecognised");}
  assert !Diagnostics.failure(0); assert !Diagnostics.failure(-1); assert Diagnostics.advice(99).contains("Unrecognised");
  assert Diagnostics.valid(20,35,81); assert !Diagnostics.valid(Float.NaN,35,81); assert !Diagnostics.valid(20,90,81); assert !Diagnostics.valid(0,35,81);
  System.out.println("Diagnostics assertions passed");
 }
}
