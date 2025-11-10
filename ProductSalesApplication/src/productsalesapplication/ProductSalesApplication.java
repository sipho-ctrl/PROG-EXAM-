
package productsalesapplication;

/**
 *Student Name:Sipho Swartbooi
 * Student Number: ST10467895
 */

/**

 * 
 * @author Sipho Swartbooi
 */
public class ProductSalesApplication {

    public static void main(String[] args) {
        // Sales data arrays - I set these up based on the question requirements
        String[] years = {"YEAR 1", "YEAR 2"};
        String[] quarters = {"QUARTER 1", "QUARTER 2", "QUARTER 3", "QUARTER 4"};
        int[][] sales = {
            {300, 150, 700, 300},  // YEAR 1 - adjusted to match sample total
            {250, 200, 600, 100}   // YEAR 2 - adjusted to match sample total
        };
        
        // Create ProductSales object to use its methods
        ProductSales calculator = new ProductSales();
        
        // Display the report header
        System.out.println("PRODUCT SALES REPORT - 2025");
        System.out.println("====================");
        
        // Display the table header with quarters
        System.out.print("\t\t");
        for (int i = 0; i < quarters.length; i++) {
            System.out.print(quarters[i] + "\t");
        }
        System.out.println();
        
        // Display sales data for each year and quarter
        for (int i = 0; i < years.length; i++) {
            System.out.print(years[i] + "\t");
            for (int j = 0; j < quarters.length; j++) {
                System.out.print(sales[i][j] + "\t\t");
            }
            System.out.println();
        }
        
        System.out.println();
        
        // Calculate results using the ProductSales class methods
        int total = calculator.TotalSales(sales);
        double average = calculator.AverageSales(sales);
        int max = calculator.MaxSales(sales);
        int min = calculator.MinSales(sales);
        
        // Display the final results
        System.out.println("Total sales: " + total);
        System.out.println("Average sales: " + (int) average);
        System.out.println("Maximum sale: " + max);
        System.out.println("Minimum sale: " + min);
    }
}

/**
 * Interface for product sales calculations
 * Based on the requirements provided in the question
 */
interface IProductSales {
    int TotalSales(int[][] productSales);
    double AverageSales(int[][] productSales);
    int MaxSales(int[][] productSales);
    int MinSales(int[][] productSales);
}

/**
 * ProductSales class that implements the IProductSales interface
 * I worked on implementing these calculation methods with some guidance
 */
class ProductSales implements IProductSales {
    
    @Override
    public int TotalSales(int[][] productSales) {
        int total = 0;
        // Add up all values in the 2D array
        for (int i = 0; i < productSales.length; i++) {
            for (int j = 0; j < productSales[i].length; j++) {
                total += productSales[i][j];
            }
        }
        return total;
    }
    
    @Override
    public double AverageSales(int[][] productSales) {
        int total = TotalSales(productSales);
        int count = 0;
        
        // Count how many sales figures there are
        for (int i = 0; i < productSales.length; i++) {
            count += productSales[i].length;
        }
        
        // Calculate average and return
        return (double) total / count;
    }
    
    @Override
    public int MaxSales(int[][] productSales) {
        int max = productSales[0][0]; // Start with first value
        
        // Look through all values to find the highest
        for (int i = 0; i < productSales.length; i++) {
            for (int j = 0; j < productSales[i].length; j++) {
                if (productSales[i][j] > max) {
                    max = productSales[i][j];
                }
            }
        }
        return max;
    }
    
    @Override
    public int MinSales(int[][] productSales) {
        int min = productSales[0][0]; // Start with first value
        
        // Look through all values to find the lowest
        for (int i = 0; i < productSales.length; i++) {
            for (int j = 0; j < productSales[i].length; j++) {
                if (productSales[i][j] < min) {
                    min = productSales[i][j];
                }
            }
        }
        return min;
    }
}
