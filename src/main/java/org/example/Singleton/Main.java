package org.example.Singleton;

public class Main {
    public static void main(String[] args) {

        //System.out.println("Hello, World!");

        /* Obs: Este é uma classe apenas para pequenos testes, existe a classe * VersionManagerTest.java * com
         os testes unitários.
         */

        System.out.println("Testes de desenvolvimento.");

        VersionManager versao = VersionManager.getInstance();

        VersionManager.getInstance().setVersion(1, 4, 2);

        System.out.println(versao);

        versao.incrementMajor();

        System.out.println(versao);

    }

}