//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello and welcome!");

        var dog = 8.0;
        var cat = 3.6;
        var paper = 763789;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);

        dog = dog + 4;
        cat = cat + 4;
        paper = paper + 4;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);

        dog = dog - 3.5;
        cat = cat - 1.6;
        paper = paper - 7639;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);

        var friend = 19;
        System.out.println(friend);
        friend = friend + 2;
        System.out.println(friend);
        friend = friend / 7;
        System.out.println(friend);

        var frog = 3.5;
        System.out.println(frog);
        frog = frog * 10;
        System.out.println(frog);
        frog = frog / 3.5;
        System.out.println(frog);
        frog = frog + 4;
        System.out.println(frog);

        var boxer1 = 78.2;
        System.out.println("Масса первого боксера" + boxer1 + " кг");
        var boxer2 = 82.7;
        System.out.println("Масса второго боксера" + boxer2 + " кг");
        var totalWeight = boxer1 + boxer2;
        System.out.println("Общая масса двух бойцов " + totalWeight +" кг" );

        var massDifference = boxer2 - boxer1;
        System.out.println("Разница маас боксеров составляет " + massDifference + " кг!");

        var remainder = boxer1 % boxer2;
        if (boxer1>boxer2) {
            remainder = boxer1 % boxer2;
        } else {
            remainder = boxer2 % boxer1;
        }
        System.out.println("Остаток от деления " + remainder);

        var totalHours = 640;
        System.out.println(totalHours + " часов работы всех сотрудников");
        var oneEmployee = 8;
        System.out.println(oneEmployee + " часов работает один сотрудник");
        var totalEmployee = totalHours / oneEmployee;
        System.out.println(totalEmployee + " сотрудников в компании");
        totalEmployee = totalEmployee + 94;
        System.out.println(totalEmployee + " сотрудников в компании");
        totalHours = totalHours * oneEmployee;
        System.out.println("Если в компании работает " + totalEmployee + " челвека, то всего " + totalHours + " часов работы может быть поделено между сотрудниками");
    }
}