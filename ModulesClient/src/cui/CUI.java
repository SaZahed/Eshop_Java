package cui;

import domain.EShop;
import exceptions.*;
import valueobjects.*;

import java.io.IOException;
import java.util.*;


public class CUI {
    EShop e; //Referenz auf Eshop Objekt

    //Referenzen auf aktuell angemeldeten Personen
    Employee currentEmployee = null;
    Customer currentCustomer = null;
    User currentUser = null;

    //Konstruktor, der ein eshop Objekt erstellt
    public CUI(String baseFilename) throws IOException {
        e = new EShop(baseFilename);
    }
    public static void main(String[] args) throws IOException {
        CUI cui = new CUI("e");
        cui.run();//Programmeinstieg
    }

    public void run() {
        Scanner scanner1 = new Scanner(System.in);
        boolean continueRunning = true; //bleibt immer auf true momentan

        while (continueRunning) {
            try {
                //Standard Text der im Hauptmenü ausgegeben wird
                System.out.println("Willkommen! --------- Bitte treffen Sie eine Auswahl");
                System.out.println("Registrieren: 1");
                System.out.println("Einloggen: 2");
                System.out.println("Artikel anzeigen: 3");
                System.out.print("> ");

                int number = scanner1.nextInt(); //user input für Auswahl im Hauptmenü
                scanner1.nextLine();

                switch (number) {
                    case 1:
                        registerUser();
                        break;
                    case 2:
                        login();
                        break;
                    case 3:
                        listItemsUser();
                        break;
                    default:
                        throw new MenuException(); //exception werfen, die zahleneingaben nach 4 z.B auffängt
                }
            } catch (MenuException e) {
                System.out.println( e.getMessage());
            } catch (InputMismatchException e) {
                System.err.println("Fehler: Bitte geben Sie eine gültige Option ein.");//exception ausgelöst durch Texteingabe statt Zahl
                scanner1.nextLine();//räumt im zweiten Fall die fehlerhafte Eingabezeile auf, damit die Schleife erneut fragen kann.
            }
        }
    }
    public void registerUser() {
        Scanner scannerRegister = new Scanner(System.in);

        int generatedCustomerID = e.getAvailableID("Customer");//beginnt bei 24?

        String eingabeName = null;
        try{
            System.out.println("Bitte geben Sie Ihren Namen ein");
            eingabeName = scannerRegister.nextLine();

        } catch (IllegalArgumentException haha) {
            System.err.println("Ungültige Eingabe! Bitte geben Sie keine Zahlen ein.");
            run();
        }
        String eingabePassword = null;
        System.out.println("Bitte geben Sie ihr gewuenschtes Passwort ein");
        eingabePassword = scannerRegister.nextLine();

        System.out.println("Bitte geben Sie ihre Adresse ein");
        System.out.println("Straße: ");
        String eingabeStrasse = scannerRegister.nextLine();


            System.out.println("Hausnummer: ");
            int eingabeHausnummer = scannerRegister.nextInt();
            scannerRegister.nextLine();

        System.out.println("Stadt: ");
        String eingabeStadt = scannerRegister.nextLine();

        System.out.println("Postleizahl: ");
        int eingabePostleitzahl = scannerRegister.nextInt();
        scannerRegister.nextLine();

        System.out.println("Land:");
        String eingabeLand = scannerRegister.nextLine();

        boolean alreadyRegistered = e.checkRegister(eingabeName);

        if (alreadyRegistered) {
            System.err.println("Sie sind bereits registriert!");
        } else {
            Address addressRegister = new Address(eingabeStrasse, eingabeHausnummer, eingabeStadt, eingabePostleitzahl, eingabeLand);

            Customer customer = new Customer(generatedCustomerID, eingabeName, eingabePassword, addressRegister);
            //Sowohl customer als auch user Speicherung
            e.addCustomer(customer);
            e.saveCustomer(customer);
            User user = new User(generatedCustomerID, eingabeName, eingabePassword);
            e.addUser(user);
            System.out.println("Kunde erfolgreich registriert: " + eingabeName);

        }
        run();
    }

    public void registerEmployee() {
        Scanner registerEmployee = new Scanner(System.in);

        System.out.println("Geben Sie den Namen des Mitarbeiters ein:");
        String name = registerEmployee.nextLine();

        String password;
        while (true) { //wird false beim auslösen der IOException exceptions und bei erfolgreicher Passworteingabe
            System.out.println("Geben Sie das Passwort des Mitarbeiters ein (nicht länger als 10 Stellen):");
            password = registerEmployee.nextLine();

            try {
                e.registerEmployee(name, password);
                System.out.println("Employee " + name + " wurde erfolgreich registriert.");
                break;
            } catch (InvalidPasswordException ex) {
                System.err.println("Fehler: " + ex.getMessage());
            } catch (IOException ex) {
                System.err.println("Fehler beim Speichern des Mitarbeiters: " + ex.getMessage());
                break;
            }
        }
        employeeMenu();
    }

    public void login() {// mit Unterscheidung Employee und Customer
        Scanner loginScanner = new Scanner(System.in);

        System.out.println("Möchten Sie sich als Kunde einlogin (1) oder als Mitarbeiter einlogin (2)?");
        System.out.print("> ");
        int loginType = loginScanner.nextInt();
        loginScanner.nextLine();
        System.out.println("Bitte geben Sie Ihren Namen ein:");
        System.out.print("> ");
        String name = loginScanner.nextLine();
        System.out.println("Bitte geben Sie Ihr Passwort ein:");
        System.out.print("> ");
        String password = loginScanner.nextLine();

        if (loginType == 1) {
            boolean erfolg = e.checkLoginCustomer(name, password);
            if (erfolg) {
                System.out.println("Sie sind als Kunde eingeloggt.");
                currentCustomer = e.getCustomer(name);
                currentUser = e.getLoggedInUser();
                customerMenu();
            } else {
                System.err.println("Falsche Logindaten!");
                login();
            }
            //customerMenu();
        } else if (loginType == 2) {
            boolean erfolg = e.checkLoginEmployee(name, password);
            if (erfolg) {
                System.out.println("Sie sind als Mitarbeiter eingeloggt.");
                currentEmployee = e.getEmployee(name);
                currentUser = e.getLoggedInUser();
                employeeMenu();
            } else {
                System.err.println("Falsche Logindaten!");
                login();
            }
        }else{
            System.err.println("Ungültige Eingabe; bitte nur 1 oder 2 eingeben");
            run();
        }
    }
    private void employeeMenu() {
        try {
        System.out.println("Logout: 1");
        System.out.println("Mitarbeiter registrieren: 2");
        System.out.println("Artikel einsehen: 3");
        System.out.println("Artikel hinzufügen: 4");
        System.out.println("Bestand erhöhen: 5");
        System.out.println("Bestand verringern: 6");
        System.out.println("Log für Artikel: 7");
        System.out.print("> ");

        Scanner miMenu = new Scanner(System.in);
        System.out.println("Bitte wählen Sie eine Option");
        System.out.print("> ");
        String menuOption = miMenu.nextLine();

        switch (Integer.valueOf(menuOption)) {
            case 1:
                System.out.println("Sie wurden abgemeldet und werden zur Satrtseite weitergeleitet!");
                run();
                break;
            case 2:
                registerEmployee();
                break;
            case 3:
                listItemsEmployee();
                break;
            case 4:
                createNewItem();
                break;
            case 5:
                increaseStockOutput();
                break;
            case 6:
                decreaseStockOutput();
                break;
            case 7:
                listLogForItem();
                break;
            default:
                throw new MenuException();
        }
        run();
        } catch (MenuException e) {
            System.err.println( e.getMessage());
            employeeMenu();//damit nach exception noch angemeldet bleibt
        } catch (NumberFormatException | NullPointerException nFEorNPE){ //2 exeptions gleichzeitig catchen
            System.err.println("Ungueltige Eingabe! Bitte waehlen Sie eine gueltige Option ein.");
            employeeMenu();
        }
    }

    public void createNewItem() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Bitte geben Sie die Artikelbeschreibung ein:");
        System.out.print("> ");
        String description = scanner.nextLine();

        try {
            System.out.println("Bitte geben Sie den Preis pro Stueck ein:");
            System.out.print("> ");
            int price = scanner.nextInt();

            System.out.println("Bitte geben Sie die Artikelnummer ein:");
            System.out.print("> ");
            int itemID = scanner.nextInt();

            try {
                e.checkItemExists(itemID);

                System.out.println("Bitte geben Sie den Lagerbestand ein:");
                System.out.print("> ");
                int stock = scanner.nextInt();
                int quantity = 0;

                System.out.println("Welche Art Artikel moechten Sie anlegen?");
                System.out.println("1. Einzelartikel");
                System.out.println("2. Massenartikel");
                System.out.print("> ");
                int option = scanner.nextInt();

                switch (option) {
                    case 1:
                        e.addNewItemToStock(description, price, itemID, stock, quantity);


                        System.out.println("Der neue Artikel wurde hinzugefügt. Hier sind die Daten:");
                        System.out.println("Beschreibung: " + description);
                        System.out.println("Preis: " + price);
                        System.out.println("Artikelnummer: " + itemID);
                        System.out.println("Lagerbestand: " + stock);
                        break;
                    case 2:
                        System.out.println("Bitte geben Sie die Packungsgröße ein:");
                        System.out.print("> ");
                        int packSize = scanner.nextInt();

                        stock *= packSize;
                        price *= packSize;

                        e.addNewBulkItemToStock(description, price, itemID, stock, quantity, packSize);
                        System.out.println("Der neue Massenartikel wurde hinzugefügt. Hier sind die Daten:");
                        System.out.println("Beschreibung: " + description);
                        System.out.println("Preis: " + price);
                        System.out.println("Artikelnummer: " + itemID);
                        System.out.println("Lagerbestand: " + stock);
                        System.out.println("Packungsgröße: " + packSize);
                        break;
                    default:
                        System.out.println("Ungültige Option. Bitte wählen Sie 1 oder 2.");
                }
            } catch (ItemExistsAlreadyException ex) {
                System.err.println("Fehler: " + ex.getMessage());
            }
        } catch (InputMismatchException ex) {
            System.err.println("Ungültige Eingabe! Bitte geben Sie gültige Zahlen ein.");
        }
        employeeMenu();
    }

    public void increaseStockOutput(){
        try {
            Scanner scannerFuerBestand = new Scanner(System.in);
            System.out.println("Bitte geben Sie die Artikelnummer ein:");
            System.out.println(e.getItemArrayList());
            System.out.print("> ");
            int eingabeItemID = scannerFuerBestand.nextInt();

            System.out.println("Bitte geben Sie die Menge ein, um die sich der Bestand erhöhen soll:");
            System.out.print("> ");
            int eingabeStock = scannerFuerBestand.nextInt();

             e.increaseStock(eingabeItemID, eingabeStock);

        }catch (NumberFormatException bestandErhoehen){
            System.err.println("Ungültige Eingabe! Bitte geben Sie gültige Zahlen ein.");

        } catch (ItemDoesNotExistException ex) {
            System.err.println(ex.getMessage());
        }catch(IllegalArgumentException exNegativeZahl){
            System.err.println(exNegativeZahl.getMessage());
        }
        employeeMenu();
    }
    private void decreaseStockOutput() {
        try {
            Scanner scannerDecreaseStock = new Scanner(System.in);
            System.out.println("Bitte geben Sie die Artikelnummer ein:");
            System.out.println(e.getItemArrayList());//damit die Liste ausgegeben wird und man die Nummer parat hat
            System.out.print("> ");
            int eingabeItemID2 = scannerDecreaseStock.nextInt();

            System.out.println("Bitte geben Sie die Menge ein, um die sich der Bestand verringern soll:");
            System.out.print("> ");
            int eingabeStock2 = scannerDecreaseStock.nextInt();

            e.decreaseStock(eingabeItemID2, eingabeStock2);
            //System.out.println(logDecrease);
        }catch (NumberFormatException bestandErhoehen){
            System.err.println("Ungültige Eingabe! Bitte geben Sie gültige Zahlen ein.");
            //todo: man landet wieder im Startmenü, sollte aber net passieren
        }catch(ItemDoesNotExistException ex){
            System.err.println(ex.getMessage());
        }catch(IllegalArgumentException exNegativeZahl){
            System.err.println(exNegativeZahl.getMessage());
        }

        employeeMenu();
    }
    private void customerMenu() {
        try{
        System.out.println("Logout: 1");
        System.out.println("Warenkorb ansehen: 2");
        System.out.println("Artikel zum Warenkorb hinzufügen: 3");
        System.out.println("Artikel aus dem Warenkorb entnehmen: 4");
        System.out.println("Warenkorb leeren: 5");
        System.out.println("Checkout: 6");
        System.out.println("Artikel ausgeben: 7");
        System.out.print("> ");

        Scanner cuMenu = new Scanner(System.in);
        String auswahl = cuMenu.nextLine();

        switch (Integer.valueOf(auswahl)) {
            case 1:
                System.out.println("Sie wurden abgemeldet und kommen wieder zum Hauptmenü!");
                run();
                break;
            case 2:
                viewCart();
                break;
            case 3:
                addItemToCart();
                break;
            case 4:
                removeItemFromCart();
                break;
            case 5:
                clearCart();
                break;
            case 6:
                checkout();
                break;
            case 7:
                listItemsCustomer();
            default:
                System.err.println("Ungültige Eingabe!");
                customerMenu();
                break;
        }
        customerMenu();
        } catch (NumberFormatException excepCusMenu){
            System.err.println("Ungueltige Eingabe! Bitte waehlen Sie eine gueltige Option ein.");
            employeeMenu();
        } catch (ShoppingCartIsEmpty ex) {
            throw new RuntimeException(ex);
        }
    }
    public void viewCart() {
            ShoppingCart cart = currentCustomer.getShoppingCart();
            if (!cart.getShoppingCartItems().isEmpty()) {
                System.out.println("Warenkorb von " + currentCustomer.getUserName() + ":");
                printItems(cart.getShoppingCartItems());
            } else {
                System.out.println("Der Warenkorb von " + currentCustomer.getUserName() + " ist leer.");
            }
            customerMenu();
    }
    // TODO HIER STEHEN GEBLIEBEN MIT REVIEW
    public void addItemToCart() {
        try {
            System.out.println("Welchen Artikel möchten Sie hinzufügen? Bitte geben Sie die ID ein.");
            System.out.println(e.getItemArrayList());
            System.out.print("> ");
            Scanner itemToAdd = new Scanner(System.in);
            int item = Integer.parseInt(itemToAdd.nextLine());

            Item selectedItem = e.getItemByID(item);

            if (selectedItem == null) {
                System.out.println("Artikel mit ID " + item + " nicht gefunden.");
                return;
            }

            System.out.println("Bitte geben Sie die Menge ein:");
            System.out.print("> ");
            int quantity = itemToAdd.nextInt();
            itemToAdd.nextLine();

            String result = e.addItemToCart(currentCustomer, item, quantity);
            System.out.println(result);

        } catch (NumberFormatException | InputMismatchException ex) {
            System.err.println("Ungültige Eingabe! Bitte geben Sie eine gültige Zahl ein.");
        } catch (InsufficientStockException ex) {
            System.err.println("Fehler: " + ex.getMessage());
        } catch (ItemDoesNotExistException exItemExistiertNicht) {
            System.err.println("Fehler: " + exItemExistiertNicht.getMessage());
        }

        customerMenu();
    }

    public void removeItemFromCart() {
        Scanner itemToRemove = new Scanner(System.in);
        ShoppingCart cart = currentCustomer.getShoppingCart();
        boolean exceptionCondition = false;

        while(!exceptionCondition){
            try {
                System.out.println("Artikel im Warenkorb von " + currentCustomer.getUserName() + ":");
                printItems(cart.getShoppingCartItems());

                System.out.println("Welchen Artikel möchten Sie entfernen? Bitte geben Sie die ID ein.");
                int id = Integer.parseInt(itemToRemove.nextLine());

                System.out.println("Wie viele möchten Sie entfernen?");
                int quantity = Integer.parseInt(itemToRemove.nextLine());

                e.checkItemDoesNotExists(id);

                String result = e.removeItemFromShoppingCart(currentCustomer, id, quantity);
                System.out.println(result);
                exceptionCondition = true;
            } catch (NumberFormatException ex) {
                System.err.println("Ungültige Eingabe! Bitte geben Sie eine gültige Zahl ein.");
                // removeItemFromCart(); //rekusiver Aufruf; ggf eine while schleife zur überprüfung
                //exceptionCondition = true;
            } catch (IllegalArgumentException ex) {
                System.err.println(ex.getMessage());
                //removeItemFromCart(); //rekusiver Aufruf
                //exceptionCondition = true;
            } catch (ItemDoesNotExistException ex) {
                System.err.println(ex.getMessage());
                exceptionCondition = true;
            }

        }
        customerMenu();
    }


    private void printItems(Map<Item, Integer> items) {
        System.out.println(currentCustomer.getShoppingCart());
    }

    public void clearCart() throws ShoppingCartIsEmpty {
        clearCart(true);
    }

    public void clearCart(boolean continueToCustomerMenu) throws ShoppingCartIsEmpty {
        ShoppingCart cart = currentCustomer.getShoppingCart();
        if (cart.getShoppingCartItems().isEmpty()) {
            throw new ShoppingCartIsEmpty();
        }

        List<Item> itemList = e.getItemArrayList();

        for (Item item : itemList) {
            int itemQuantity = cart.deleteItem(item);
            item.addQuantity(itemQuantity);
        }
        System.out.println("Der Warenkorb von " + currentCustomer.getUserName() + " wurde geleert.");
        if (continueToCustomerMenu) {
            customerMenu();
        }
    }

    public void checkout() throws ShoppingCartIsEmpty {

        Bill bill = e.checkoutShoppingCart(currentCustomer);

            System.out.println("Checkout erfolgreich abgeschlossen.");
            System.out.println(bill);
            customerMenu();
            customerMenu();
    }

    /**
     * 3 verschiedene listItems Methoden aus folgendem Grund
     * listItemsUser()  enthält die eigentliche Logik zum Sortieren und verarbeitet den Input richtig
     * listItemsEmployee() ruft die allgemeine Methode auf und leitet danach richtig an das employee menü weiter
     * listItemsCustomer() tut das selbe, unterschied leitet an customermenü weiter
     * somit können in beiden menüs die methode verwendet werden und anschließend richtig weitergeleitet werden
     */

    public void listItemsEmployee() {
        try {
            listItemsUser();
        } catch (InputMismatchException | IllegalArgumentException e) {
            System.err.println("Fehler: Ungültige Eingabe! Bitte geben Sie eine gültige Option ein.");
            employeeMenu();
        }
        employeeMenu();
    }

    public void listItemsUser() {
        Scanner sortedItems = new Scanner(System.in);
    try {
        System.out.println("Bitte wählen Sie eine Option:");
        System.out.println("1. Artikel nach Beschreibung anzeigen");
        System.out.println("2. Artikel nach Artikelnummer anzeigen");
        System.out.print("> ");

        int option = sortedItems.nextInt();

        List<Item> itemArrayList = e.getItemArrayList(); //über eshop Objekt wird die Liste geholt und in einer neuen Liste gespeichert

        switch (option) {
            case 1:
                // Artikel nach Beschreibung sortieren und anzeigen
                e.sortByDescription();
                itemArrayList.forEach(System.out::println); //Kurzschreibweise um for schleife zu umgehen
                break;
            case 2:
                e.sortById();
                itemArrayList.forEach(System.out::println);
                // Artikel nach Artikelnummer sortieren und anzeigen
                break;
            default:
                throw new IllegalArgumentException("Ungültige Option! Bitte versuchen Sie es erneut.");
        }
    } catch (IllegalArgumentException e) {
        System.err.println("Fehler: " + e.getMessage());
        }
    }

    public void listItemsCustomer() {
        try {
            listItemsUser(); // Methodenaufruf listItemsUser, die die allgemeine Implementierung hat
        } catch (InputMismatchException | IllegalArgumentException e) {
            System.err.println("Fehler: Ungültige Eingabe! Bitte geben Sie eine gültige Option ein.");
            customerMenu();
        }
        customerMenu();
    }
    public void listLogForItem() {
        System.out.println(e.getItemArrayList());
        Scanner itemScanner = new Scanner(System.in);

        System.out.println("Bitte geben Sie die Artikelnummer ein:");
        int itemID;

        try {
            itemID = itemScanner.nextInt();

            List<Log> log = e.getLogForItem(itemID);

            if (log.isEmpty()) {
                System.out.println("Für diesen Artikel liegen keine Ein- und Auslagerungen vor.");
            } else {
                Collections.sort(log, Comparator.comparing(Log::getDate));

                System.out.println("Ein- und Auslagerungen für Artikel " + itemID + ":");
                for (Log movement : log) {
                    System.out.println(movement);
                }
            }
        } catch (NumberFormatException ex) {
            System.err.println("Ungültige Eingabe! Bitte geben Sie eine gültige Zahl ein.");
        } catch (ItemDoesNotExistException ex) {
            System.err.println(ex.getMessage());
        }
        employeeMenu();

    }

}