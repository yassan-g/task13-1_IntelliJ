package org.example;

import java.util.Scanner;

public class Calculator {

  // 計算処理
  public void run() {
    Scanner scanner = new Scanner(System.in);

    System.out.println("1番目の数字を入力してください：");
    double number1 = scanner.nextDouble();

    System.out.println("演算子を入力してください（+, -, *, /）：");
    char operator = scanner.next().charAt(0);

    System.out.println("2番目の数字を入力してください：");
    double number2 = scanner.nextDouble();

    double result;

    switch (operator) {
      case '+':
        result = number1 + number2;
        break;
      case '-':
        result = number1 - number2;
        break;
      case '*':
        result = number1 * number2;
        break;
      case '/':
        if (number2 != 0) {
          result = number1 / number2;
        } else {
          System.out.println("エラー：0で割ることはできません。");
          scanner.close();
          return;
        }
        break;
      default:
        System.out.println("無効な演算子です。");
        scanner.close();
        return;
    }

    System.out.println("計算結果：" + result);
    scanner.close();
  }
}
