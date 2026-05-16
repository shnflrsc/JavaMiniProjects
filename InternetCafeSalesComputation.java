
package projects;

import java.io.IOException;

import java.util.Scanner;
import java.text.DecimalFormat;

public class InternetCafeSalesComputation {

    static Scanner input = new Scanner(System.in);
    static Scanner pause = new Scanner(System.in);
    static DecimalFormat twodec = new DecimalFormat("0.00");

    static double standardUnitRate = 25.00;
    static double gamingUnitRate = 50.00;
    static double bwPrintRate = 3.00;
    static double coloredPrintRate = 10.00;
    static double scanRate = 5.00;

    static int totalStandardUnitHours = 0;
    static int totalGamingUnitHours = 0;
    static int totalBwPrintedPages = 0;
    static int totalColoredPrintedPages = 0;
    static int totalScannedPages = 0;

    public static void main(String[] args) {

        System.out.println("===============================================================================");
        System.out.println("                                     GROUP 5");
        System.out.println("                        INTERNET CAFE SALES COMPUTATION");
        System.out.println("===============================================================================");
        System.out.println("                          1. Dela Cruz, Carla R.");
        System.out.println("                          2. Floresca, Darl Shanen G.");
        System.out.println("                          3. Tolentino, Kyla Trisha S.");
        
        internetCafeLoop();

    }

    public static void internetCafeLoop() {

        char transactionType;

        char loop = 'Y';

        while (loop == 'Y') {
  
            System.out.println("===============================================================================");
            System.out.println("                        WELCOME TO CC 103 INTERNET CAFE");
            System.out.println("===============================================================================");

            transactionType = getTransactionType();

            switch (transactionType) {
                case 'R': {

                    computerRentalLoop();

                    break;
                }
                case 'P': {

                    printingLoop();

                    break;
                }
                case 'S': {

                    scanningLoop();

                    break;
                }
                case 'A': {
                    
                    displayAccount();
                    
                    break;
                }
                case 'O': {

                    checkOut();
                    loop = 'N';

                    break;
                }
                case 'X': {

                    loop = 'N';

                    break;
                }
            }
            
            clearConsole();
            
        }

    }

    public static void computerRentalLoop() {

        System.out.println("===============================================================================");
        System.out.println("                                COMPUTER RENTAL");
        System.out.println("===============================================================================");

        char unitType;
        int hours;

        char loop = 'Y';

        while (loop == 'Y') {

            unitType = getUnitType();

            if (unitType == 'X') {
                loop = 'N';
            } else {

                hours = getHours();

                if (hours == 0) {
                    loop = 'N';
                } else {

                    calculateTotalComputerHours(unitType, hours);

                }

                System.out.print("Do you want to continue renting a computer? [Y/N] : ");
                loop = input.next().toUpperCase().charAt(0);
            }

        }
    }

    public static void printingLoop() {

        System.out.println("===============================================================================");
        System.out.println("                                   PRINTING");
        System.out.println("===============================================================================");

        char printType;

        int pages;

        char loop = 'Y';

        while (loop == 'Y') {

            printType = getPrintType();

            if (printType == 'X') {
                loop = 'N';
            } else {

                pages = getPrintingPages();

                if (pages == 0) {
                    loop = 'N';
                } else {
                    calculateTotalPrintPages(printType, pages);
                }

                System.out.print("Do you want to continue printing? [Y/N] : ");
                loop = input.next().toUpperCase().charAt(0);

            }

        }
    }

    public static void scanningLoop() {

        System.out.println("===============================================================================");
        System.out.println("                                   SCANNING");
        System.out.println("===============================================================================");

        int pages;

        char loop = 'Y';

        while (loop == 'Y') {

            pages = getScanningPages();

            if (pages == 0) {
                loop = 'N';
            } else {
                calculateTotalScanPages(pages);

                System.out.print("Do you want to continue scanning? [Y/N] : ");
                loop = input.next().toUpperCase().charAt(0);
            }

        }

    }

    public static char getTransactionType() {

        char transactionType;

        while (true) {

            System.out.println("\n[R] Computer Rental");
            System.out.println("[P] Printing");
            System.out.println("[S] Scanning");
            System.out.println("\n[A] View Account");
            System.out.println("[O] Checkout");
            System.out.println("\n[X] Exit");

            System.out.print("\nWhat service would you like to use? : ");
            transactionType = input.next().toUpperCase().charAt(0);

            if (transactionType == 'R'
                    || transactionType == 'P'
                    || transactionType == 'S'
                    || transactionType == 'A'
                    || transactionType == 'O'
                    || transactionType == 'X') {
                return transactionType;
            } else {
                System.out.println("Invalid service, please try again.");
            }
        }

    }

    public static char getUnitType() {

        char unitType;

        while (true) {

            System.out.println("\n[S] Standard Unit");
            System.out.println("[G] Gaming Unit");
            System.out.println("\n[X] Cancel");

            System.out.print("\nWhat type of unit? : ");
            unitType = input.next().toUpperCase().charAt(0);

            if (unitType == 'S' || unitType == 'G' || unitType == 'X') {
                return unitType;
            } else {
                System.out.println("Invalid unit type, please try again.");
            }
        }

    }

    public static int getHours() {

        int hours;

        while (true) {

            System.out.print("How many hours? (0 to cancel) : ");
            hours = input.nextInt();

            if (hours >= 0) {
                return hours;
            } else {
                System.out.println("Invalid amount of hours. Please try again.");
            }

        }

    }

    public static void calculateTotalComputerHours(char unitType, int hours) {

        switch (unitType) {
            case 'S': {

                totalStandardUnitHours += hours;
                System.out.println("Total Standard Unit Hours: " + totalStandardUnitHours);

                break;
            }
            case 'G': {

                totalGamingUnitHours += hours;
                System.out.println("Total Gaming Unit Hours: " + totalGamingUnitHours);

                break;
            }
        }

    }

    public static char getPrintType() {

        char printType;

        while (true) {

            System.out.println("\n[B] Black & White");
            System.out.println("[C] Colored");
            System.out.println("\n[X] Cancel");

            System.out.print("\nWhat type of print? : ");
            printType = input.next().toUpperCase().charAt(0);

            if (printType == 'B' || printType == 'C' || printType == 'X') {
                return printType;
            } else {
                System.out.println("Invalid print type. Please try again.");
            }

        }

    }

    public static int getPrintingPages() {

        int pages;

        while (true) {

            System.out.print("How many pages would you like to print? (0 to cancel) : ");
            pages = input.nextInt();

            if (pages >= 0) {
                return pages;
            } else {
                System.out.println("Invalid amount of pages. Please try again.");
            }

        }

    }

    public static void calculateTotalPrintPages(char printType, int pages) {

        switch (printType) {
            case 'B': {

                totalBwPrintedPages += pages;
                System.out.println("Total B&W Pages to Print: " + totalBwPrintedPages);

                break;
            }
            case 'C': {

                totalColoredPrintedPages += pages;
                System.out.println("Total Colored Pages to Print: " + totalColoredPrintedPages);

                break;
            }
        }

    }

    public static int getScanningPages() {

        int pages;

        while (true) {

            System.out.print("How many pages would you like to scan? (0 to cancel) : ");
            pages = input.nextInt();

            if (pages >= 0) {
                return pages;
            } else {
                System.out.println("Invalid amount of pages. Please try again.");
            }

        }

    }

    public static void calculateTotalScanPages(int pages) {

        totalScannedPages += pages;
        System.out.println("Total Pages to Scan: " + totalScannedPages);

    }

    public static void displayAccount() {
        
        System.out.println("===============================================================================");
        System.out.println("                               CURRENT ACCOUNT");
        System.out.println("===============================================================================");
        
        System.out.println("\nComputer Rental per Hour");
        System.out.println("\nStandard Unit         : " + totalStandardUnitHours);
        System.out.println("Gaming Unit           : " + totalGamingUnitHours);
        System.out.println("\nPrinting Services");
        System.out.println("\nBlack & White Pages   : " + totalBwPrintedPages);
        System.out.println("\nColored Pages         : " + totalColoredPrintedPages);
        System.out.println("\nScanning Services");
        System.out.println("\nScanned Pages         : " + totalScannedPages);
        
        System.out.print("\nPress Enter to continue...");
        
        pause.nextLine();
        
    }
    
    public static void checkOut() {

        // Calculate totals of subtypes
        int totalComputerHours = totalStandardUnitHours + totalGamingUnitHours;
        int totalPrintingPages = totalBwPrintedPages + totalColoredPrintedPages;

        // Calculate subtype fees
        double standardUnitFee = standardUnitRate * totalStandardUnitHours;
        double gamingUnitFee = gamingUnitRate * totalGamingUnitHours;
        double bwPrintFee = bwPrintRate * totalBwPrintedPages;
        double coloredPrintFee = coloredPrintRate * totalColoredPrintedPages;

        // Calculate total fees
        double computerFee = standardUnitFee + gamingUnitFee;
        double printingFee = bwPrintFee + coloredPrintFee;
        double scanningFee = scanRate * totalScannedPages;

        // Calculate total fee before discount
        double totalFeeBeforeDiscount = computerFee + printingFee + scanningFee;

        // Calculate discount
        double computerDiscount = 0.00, printingDiscount = 0.00, scanningDiscount = 0.00, discountAmount = 0.00, totalAmountDue = 0.00;

        if (totalComputerHours > 5) {
            computerDiscount = totalFeeBeforeDiscount * 0.05;
        }
        if (totalPrintingPages > 50) {
            printingDiscount = totalFeeBeforeDiscount * 0.05;
        }
        if (totalScannedPages > 30) {
            scanningDiscount = totalFeeBeforeDiscount * 0.05;
        }

        // calculate discountAmount and totalAmountDue
        discountAmount = computerDiscount + printingDiscount + scanningDiscount;
        totalAmountDue = totalFeeBeforeDiscount - discountAmount;

        System.out.println("===============================================================================");
        System.out.println("                                   CHECKOUT");
        System.out.println("===============================================================================");
        
        System.out.println("\nStandard Unit Hours           : " + totalStandardUnitHours);
        System.out.println("Standard Unit Fee             : " + twodec.format(standardUnitFee));

        System.out.println("\nGaming Unit Hours             : " + totalGamingUnitHours);
        System.out.println("Gaming Unit Fee               : " + twodec.format(gamingUnitFee));

        System.out.println("\nTotal Computer Hours          : " + totalComputerHours);
        System.out.println("Total Computer Fee            : " + twodec.format(computerFee));
        System.out.println("Computer Discount             : " + twodec.format(computerDiscount));
        System.out.println("-------------------------------------------------------------------------------");

        System.out.println("\nB&W Pages Printed             : " + totalBwPrintedPages);
        System.out.println("B&W Pages Print Fee           : " + twodec.format(bwPrintFee));

        System.out.println("\nColored Pages Printed         : " + totalColoredPrintedPages);
        System.out.println("Colored Pages Print Fee       : " + twodec.format(coloredPrintFee));

        System.out.println("\nTotal Pages Printed           : " + totalPrintingPages);
        System.out.println("Total Printing Fee            : " + twodec.format(printingFee));
        System.out.println("Printing Discount             : " + twodec.format(printingDiscount));
        System.out.println("-------------------------------------------------------------------------------");

        System.out.println("\nTotal Pages Scanned           : " + totalScannedPages);
        System.out.println("Total Scanning Fee            : " + twodec.format(scanningFee));
        System.out.println("Scanning Discount             : " + twodec.format(scanningDiscount));
        System.out.println("-------------------------------------------------------------------------------");

        System.out.println("\nTotal Fee Before Discount     : " + twodec.format(totalFeeBeforeDiscount));
        System.out.println("Discount Amount               : " + twodec.format(discountAmount));

        System.out.println("\nTotal Amount Due              : " + twodec.format(totalAmountDue));
        
        System.out.print("\nPress Enter to exit...");
        pause.nextLine();

    }

    public static void clearConsole() {
        try {
            new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
        } catch (IOException e) {
        } catch (InterruptedException e) {
        }
    }
}
