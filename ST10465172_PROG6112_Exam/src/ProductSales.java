public class ProductSales implements IProduct{
    @Override
    public int TotalSale(int[][] productSales) {
        int totalSales = 0;
//this method finds the total amount
        for(int[] rows: productSales){
          for (int sales: rows ) {
                totalSales += sales;
            }
        }
        return totalSales;

    }

    @Override
    public double AverageSales(int[][] productSales) {
        int aveTotal = 0;
        int aveCount = 0;
//this method finds the average amount
        for (int[] rows : productSales) {
            for (int sales : rows) {
                aveTotal += sales;
                aveCount++;
            }
        }

        return (double) aveTotal / aveCount;
    }


    @Override
    public int MaxSale(int[][] productSales) {
        int maxi = productSales[0][0];
//this method finds the maximum amount

        for (int[] rows : productSales) {
            for (int sales : rows) {
                if (sales > maxi) {
                    maxi = sales;
                }
            }
        }

        return maxi;
    }

    @Override
    public int MinSale(int[][] productSales) {
        int mini = productSales[0][0];
//this method finds the minimum amount

        for (int[] rows : productSales) {
            for (int sales : rows) {
                if (sales < mini) {
                    mini = sales;
                }
            }
        }
        return mini;
    }
}


//ChatGPT was used as a template to write this code