
String name;
int age;
String email;
String adres;
String phoneNumber;
double height;
double weight;
double BMI;
double heightM;
//    Definieer hier de variabelen


void main(String[] args) {
    printMenu();
    setName();
    setAge();
    setEmail();
    setAdres();
    setPhoneNumber();
    setHeight();
    setWeight();
//        Roep hier de andere methodes aan

    printProfile();
    IO.println("Afsluiten. Tot ziens!");
}

void printMenu() {
    IO.println("======================================");
    IO.println("Welkom bij de profiel app");
    IO.println("Deze app zal het volgende uitvoeren:");
    IO.println(" 1  - Vul naam in");
    IO.println(" 2  - Vul leeftijd in");
    IO.println(" 3  - Vul email in");
    IO.println(" 4  - Vul adres in");
    IO.println(" 5  - Vul telefoonnummer in");
    IO.println(" 6  - Vul lengte in (cm)");
    IO.println(" 7  - Vul gewicht in (kg)");
    IO.println(" 8  - Toon profiel");
//        Vul hier het menu aan

}

void printProfile() {
    IO.println();
    IO.println("----- PROFIEL -----");
    IO.println("Naam: " + name);
    IO.println("Leeftijd: " + age);
    IO.println("Email: " + email);
    IO.println("Adres: " + adres);
    IO.println("Telefoonnummer: " + phoneNumber);
    IO.println("Lengte: " + height);
    IO.println("Gewicht: " + weight);
//        Print hier de andere variabelen

//        Roep de calculateBMI() methode aan
    calculateBMI();

    IO.println("-------------------");
}

void setName() {
    IO.print("Voer je volledige naam in: ");
    String input = IO.readln().trim();
    name = input;
    IO.println("Naam opgeslagen: " + name);
}

void setAge(){
    IO.print("Voer hier je leeftijd in: ");
    int input = Integer.parseInt(IO.readln().trim()); //Als ik de Interger.parseInt er niet voor zet krijg ik een foutmelding ...
    age = input;
    IO.println("Leeftijd opgeslagen: " + age);
}

void setEmail(){
    IO.print("Voer hier je email adres in: ");
    String input = IO.readln().trim();
    email = input;
    IO.println("Email opgeslagen: " + email);
}

void setAdres(){
    IO.print("Voer hier je adres in: ");
    String input = IO.readln().trim();
    adres = input;
    IO.println("Adres opgeslagen: " + adres);
}

void setPhoneNumber(){
    IO.print("Voer hier je telefoonnummer in: ");
    String input = IO.readln().trim();
    phoneNumber = input;
    IO.println("Telefoonnummer opgeslagen: " + phoneNumber);
}

void setHeight(){
    IO.print("Voer hier je lengte in: ");
    double input = Integer.parseInt(IO.readln().trim()); //Zelfde probleem als bij age
    height = input;
    IO.println("Lengte opgeslagen: " + height);
}

void setWeight(){
    IO.print("Voer hier je gewicht in: ");
    double input = Integer.parseInt(IO.readln().trim()); //Zelfde probleem als bij age
    weight = input;
    IO.println("Gewicht opgeslagen: " + weight);
}

void calculateBMI(){
    heightM = height/100;
    BMI = weight/(heightM*heightM);
    IO.println("Je BMI is: " + BMI);
}


//        Schrijf hier de andere methodes






