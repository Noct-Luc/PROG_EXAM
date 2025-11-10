



public class Main {
    public static void main(String[] args) {

        int [][] sales = {{300,150,700},{250,200,600}};
        String [] quarters = {"Quarter 1","Quarter 2","Quarter 3"};
        String [] years = {"Year 1","Year 2"};

        System.out.println("PRODUCT SALES INFORMATION");

        System.out.printf( "%-10s", " ");
        for (String quarter:quarters){
            System.out.printf("%-10s", quarter +"\t");
        }
        System.out.println(" ");

        for (int i = 0; i<sales.length; i++){
            System.out.printf("%-10s", years[i], "\t");

            for (int j= 0; j<sales[i].length; j++){
                System.out.printf("%-10s", sales[i][j], "\t");
            }
            System.out.println(" ");
        }


        ProductSales report = new ProductSales();
        System.out.println("PRODUCT SALES REPORT");
        System.out.println("------------------------------------------");
        System.out.println("\nTotal sales: " + report.TotalSale(sales));
        System.out.println("Average sales: " + report.AverageSales(sales));
        System.out.println("Maximum sale: " + report.MaxSale(sales));
        System.out.println("Minium sale: " + report.MinSale(sales));

        System.out.println("------------------------------------------");
    }
}