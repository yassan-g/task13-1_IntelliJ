package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class StudentManager {

  List<Student> studentList = new ArrayList<>();
  Scanner scanner = new Scanner(System.in);

  // 名前の追加、削除、点数の更新、平均点の計算処理
  public void run() {
    while (true) {
      System.out.println("1. 学生を追加");
      System.out.println("2. 学生を削除");
      System.out.println("3. 点数を更新");
      System.out.println("4. 平均点を計算");
      System.out.println("5. 全学生の情報を表示");
      System.out.println("6. 終了");
      System.out.println("選択してください：");

      int choice;
      try {
        choice = Integer.parseInt(scanner.nextLine());
      } catch (NumberFormatException e) {
        System.out.println("無効な入力です。数字を入力してください");
        continue;
      }

      switch (choice) {
        case 1 -> addStudent();
        case 2 -> removeStudent();
        case 3 -> updateScore();
        case 4 -> calculateAverage();
        case 5 -> displayStudents();
        case 6 -> System.out.println("プログラムを終了します");
        default -> System.out.println("無効な選択です。もう一度お試しください");
      }

      if (choice == 6)
        break;
    }

    scanner.close();
  }

  // 学生を追加する処理
  private void addStudent() {
    System.out.println("学生の名前を入力してください：");
    String name = scanner.nextLine();
    // 名前の重複チェック
    boolean exists = studentList.stream().anyMatch(s -> s.getName().equals(name));
    if (exists) {
      System.out.println("すでに同じ名前の学生が登録されています");
      return;
    }
    System.out.println(name + "の点数を入力してください：");
    try {
      int score = Integer.parseInt(scanner.nextLine());
      studentList.add(new Student(name, score));
    } catch (NumberFormatException e) {
      System.out.println("無効な点数です。整数を入力してください");
    }
  }

  // 学生を削除する処理
  private void removeStudent() {
    System.out.println("削除する学生の名前を入力してください：");
    String name = scanner.nextLine();
    boolean removed = studentList.removeIf(s -> s.getName().equals(name));
    System.out.println(removed ? name + "を削除しました" : name + "は見つかりませんでした");
  }

  // 点数を更新する処理
  private void updateScore() {
    System.out.println("点数を更新する学生の名前を入力してください：");
    String name = scanner.nextLine();
    Optional<Student> studentOpt = studentList.stream()
        .filter(s -> s.getName().equals(name))
        .findFirst();
    if (studentOpt.isPresent()) {
      System.out.println(name + "の新しい点数を入力してください：");
      try {
        int newScore = Integer.parseInt(scanner.nextLine());
        studentOpt.get().setScore(newScore);
        System.out.println(name + "の点数を更新しました");
      } catch (NumberFormatException e) {
        System.out.println("無効な点数です。整数を入力してください");
      }
    } else {
      System.out.println(name + "は見つかりませんでした");
    }
  }

  // 平均点を計算する処理
  private void calculateAverage() {
    if (studentList.isEmpty()) {
      System.out.println("学生が登録されていません");
    } else {
      double average = studentList.stream()
          .mapToInt(Student::getScore)
          .average()
          .orElse(0.0);
      System.out.printf("\n平均点: %.1f点\n", average);
    }
  }

  // 全学生の情報を表示する処理
  private void displayStudents() {
    System.out.println("学生一覧：");
    studentList.forEach(System.out::println);
  }

}
