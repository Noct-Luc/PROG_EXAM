public class ProductSales implements IProductSales{

    int [][] sales = {{300,150,700},{250,200,600}};
    String [] quarters = {"Microphone","Speakers","Mixing desk"};
    String [] years = {"Sales for Year 1","sales for Year 2"};
    int limit = 500;


    @Override
    public int[][] GetProductSales() {
        return sales;
    }

    @Override
    public int GetTotalSales() {
        int totalSales = 0;
//this method finds the total amount
        for(int[] rows: sales){
            for (int sales: rows ) {
                totalSales += sales;
            }
        }
        return totalSales;
    }

    @Override
    public int GetOverSalesLimit() {
        int over = 0;
        //This method finds the over sale amount
        for (int[] year : sales) {
            for (int rows : year) {
                if (rows > limit) {
                    over++;
                }
            }
        }
        return over;
    }

    @Override
    public int GetUnderSalesLimit() {
        //This method finds the under sale amount
        int under = 0;
        for (int[] year : sales) {
        for (int rows : year) {
            if (rows < limit) {
                under++;
            }
        }
    }
        return under;
    }

    @Override
    public int GetProductsProcessed() {
        //gets the years
        return years.length;
    }

    @Override
    public int GetAverageSales() {
        //This method gets the average sales
        int totalSales = GetTotalSales();
        int ItemTotal = 0;
        for (int[] year : sales) {
            ItemTotal += year.length;
        }
        return ItemTotal == 0 ? 0 : totalSales / ItemTotal;
    }
}
//ChatGPT was used as a template for this code
