import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Products> ProductDetails = Manager.GetData();

        Manager manage = new Manager();

        System.out.println(manage.groupedByIds(ProductDetails));
        System.out.println(manage.ListOfProByPice(ProductDetails));
        System.out.println(manage.CountingByPrice(ProductDetails));
        System.out.println(manage.IsReturnPolicy(ProductDetails));
        System.out.println(manage.FindAvailable(ProductDetails));
        System.out.println(manage.sortedByPrice(ProductDetails));
        System.out.println(manage.sortedByPriceDesc(ProductDetails));
        System.out.println(manage.StockDetail(ProductDetails));




    }

}