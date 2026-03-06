
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Pet> listaPets = new ArrayList<>();
        boolean controle = true;
        System.out.println("========================");
        System.out.println("Seja Bem Vindo");
        System.out.println("========================");
        do {
            System.out.println("========================");
            System.out.println("1 - Cadastrar um Pet");
            System.out.println("2 - Mostrar Pets Cadastrados");
            System.out.println("3 - Encerrar o programa");
            System.out.println("========================");
            int escolha = sc.nextInt();
            switch (escolha) {
                case 1:
                    cadastrarPet(sc, listaPets);
                    break;
                case 2:
                    mostrarPetsCadastrados(listaPets);
                    break;
                case 3:
                    controle = false;
                    break;
            }

        } while (controle);

    }

    public static void cadastrarPet(Scanner sc, List<Pet> listaPets) {
        Pet pet = new Pet();
        System.out.println("Cidadão, fala o nome do bicho");
        pet.nome = sc.next();
        System.out.println("Cidadão qual a idade do bicho");
        pet.idade = sc.nextInt();
        listaPets.add(pet);
    }

    public static void mostrarPetsCadastrados(List <Pet> listaPets) {
        for(Pet pet : listaPets) {
            System.out.println("O nome do pet é " + pet.nome);
            System.out.println("E a idade do pet é " + pet.idade);
        }

    }
}