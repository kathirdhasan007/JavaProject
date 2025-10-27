import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Manager {

    public static List<Products> GetData() {
        List<Products> ListOfProducts = new ArrayList<>();
        try(Connection conn = dbConnection.getConnection()) {
            Statement state = conn.createStatement();
            ResultSet rs = state.executeQuery("SELECT * FROM products_data");

            while (rs.next()){
                Products pro = new Products(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        rs.getString("category"),
                        rs.getDouble("price"),
                        rs.getDouble("discount_percentage"),
                        rs.getDouble("rating"),
                        rs.getInt("stock"),
                        rs.getString("brand"),
                        rs.getString("sku"),
                        rs.getDouble("weight"),
                        rs.getString("warranty_information"),
                        rs.getString("shipping_information"),
                        rs.getString("availability_status"),
                        rs.getString("return_policy"),
                        rs.getInt("minimum_order_quantity"),
                        rs.getString("thumbnail")
                );
                ListOfProducts.add(pro);

            }
            return ListOfProducts;
        }catch (Exception e){
            e.printStackTrace();
        }
        return ListOfProducts;
    }

    public Map<Integer, List<Integer>> groupedByIds(List<Products> ProductDetails){
        Map<Integer, List<Integer>> groupedIds = ProductDetails.stream().collect(
                Collectors.groupingBy(
                        Products::getId, Collectors.mapping(Products::getId,
                                Collectors.toList())));
        return groupedIds;
    }

    public List <String> duplicates(List<Products> ProductDetails) {
        List <String> dupli = new ArrayList<>();
        dupli = ProductDetails.stream().filter(n -> n.getPrice() == 9.99).map(title -> title.getTitle()).collect(Collectors.toList());
        return dupli;
    }

    public Map <Double,List<Products>> ListOfProByPice(List<Products> ProductDetails) {
        Map <Double,List<Products>> priceDetail= ProductDetails.stream().collect(Collectors.groupingBy(Products :: getPrice));
        return priceDetail;
    }

    public Map<Double, Long> CountingByPrice(List<Products> ProductDetails) {
        Map<Double, Long> result =   ProductDetails.stream().collect(Collectors.groupingBy(Products::getPrice,Collectors.counting()));
        return result;
    }

    public Map<String,List<Products>> IsReturnPolicy(List <Products> ProductDetails){
        Map<String,List<Products>> result  = ProductDetails.stream().collect(Collectors.groupingBy(Products::getReturnPolicy));
        return result;
    }

    public Map<Integer,List<Products>> StockDetail(List <Products> ProductDetails){
        Map<Integer,List<Products>> stockDetails =  ProductDetails.stream().collect(Collectors.groupingBy(Products::getStock));
        return stockDetails;
    }

    public List<Products> sortedByPrice(List <Products> ProductDetails){
        List<Products> result = ProductDetails.stream()
                .sorted(Comparator.comparing(Products::getPrice))
                .collect(Collectors.toList());
        return result;
    }

    public List<Products> sortedByPriceDesc(List <Products> ProductDetails){
        List<Products> result = ProductDetails.stream().sorted(Comparator.comparing(Products::getPrice).reversed()).collect(Collectors.toList());
        return result;
    }

    public List<Products> FindAvailable(List<Products> ProductDetails){
        List<Products> result = ProductDetails.stream().filter(products -> products.getAvailabilityStatus().equals( "In Stock")).collect(Collectors.toList());
        return result;
    }


}
