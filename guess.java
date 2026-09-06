package com.bbc.Test;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.security.PublicKey;
import java.util.Scanner;
import java.util.Random;
import javax.swing.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class guess {
    public static void main(String[] args) {
        Scanner c = new Scanner(System.in);
        int hp = 100;
        int damage = 0;
        while (true) {
            damage = c.nextInt();
            hp = hp - damage;
            if (hp <= 0) {
                System.out.println("she is dead");
                break;
            }
            System.out.println(hp);
        }
    }

}