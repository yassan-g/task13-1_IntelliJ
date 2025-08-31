package org.example;

import java.util.Scanner;

public class MobileNumberValidator {

  // 正規表現：070,080,090で始まり、ハイフン区切りの形式
  private static final String PHONE_REGEX = "^(070|080|090)-\\d{4}-\\d{4}$";

  // 携帯電話番号の入力を求め、正しい形式であるかをチェックする
  public void run() {
    Scanner scanner = new Scanner(System.in);

    while (true) {
      System.out.print("携帯電話番号を入力してください：");
      String input = scanner.nextLine();

      if (isValidPhoneNumber(input)) {
        System.out.println(input + "は有効な携帯電話番号です。");
        break;
      } else {
        System.out.println(input + "は無効な携帯電話番号です。もう1度入力してください。");
      }
    }

    scanner.close();
  }

  // 携帯電話番号が指定された正規表現に一致するかを判定する
  private boolean isValidPhoneNumber(String input) {
    return input.matches(PHONE_REGEX);
  }

}
