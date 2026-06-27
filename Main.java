package com.wipro.bank.main;

import java.util.Scanner;
import com.wipro.bank.service.BankService;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        BankService bankService = new BankService();
        System.out.print("Enter tenure : ");
        int tenure = scan.nextInt();
        System.out.print("Enter principal amount: ");
        float principal = scan.nextFloat();
        System.out.print("Enter age: ");
        int age = scan.nextInt();
        System.out.print("Enter gender : ");
        String gender = scan.next();
        bankService.calculate(principal, tenure, age, gender);
scan.close();
    }
}
