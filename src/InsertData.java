import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Arrays;
import java.util.List;

public class InsertData {

    public static List<ProductsData> insertInClass(){
        ProductsData product = new ProductsData();

        product.setId(1);
        product.setTitle("Essence Mascara Lash Princess");
        product.setDescription("The Essence Mascara Lash Princess is a popular mascara known for its volumizing and lengthening effects. Achieve dramatic lashes with this long-lasting and cruelty-free formula.");
        product.setCategory("beauty");
        product.setPrice(9.99);
        product.setDiscountPercentage(10.48);
        product.setRating(2.56);
        product.setStock(99);
        product.setBrand("Essence");
        product.setSku("BEA-ESS-ESS-001");
        product.setWeight(4);
        product.setWarrantyInformation("1 week warranty");
        product.setShippingInformation("Ships in 3-5 business days");
        product.setAvailabilityStatus("In Stock");
        product.setReturnPolicy("No return policy");
        product.setMinimumOrderQuantity(48);
        product.setThumbnail("https://cdn.dummyjson.com/product-images/beauty/essence-mascara-lash-princess/thumbnail.webp");


        ProductsData moisturizer = new ProductsData();

        moisturizer.setId(2);
        moisturizer.setTitle("Neutrogena Hydro Boost Water Gel");
        moisturizer.setDescription("Neutrogena Hydro Boost Water Gel is a lightweight, oil-free moisturizer that instantly quenches dry skin. Powered by hyaluronic acid, it delivers long-lasting hydration and a smooth, supple finish.");
        moisturizer.setCategory("beauty");
        moisturizer.setPrice(9.99);
        moisturizer.setDiscountPercentage(12.75);
        moisturizer.setRating(4.32);
        moisturizer.setStock(120);
        moisturizer.setBrand("Neutrogena");
        moisturizer.setSku("BEA-NEU-HYD-002");
        moisturizer.setWeight(50); // in grams
        moisturizer.setWarrantyInformation("No warranty");
        moisturizer.setShippingInformation("Ships in 2-4 business days");
        moisturizer.setAvailabilityStatus("In Stock");
        moisturizer.setReturnPolicy("7-day return policy");
        moisturizer.setMinimumOrderQuantity(24);
        moisturizer.setThumbnail("https://cdn.dummyjson.com/product-images/beauty/neutrogena-hydro-boost/thumbnail.webp");



        ProductsData powderCanister = new ProductsData();

        powderCanister.setId(3);
        powderCanister.setTitle("Powder Canister");
        powderCanister.setDescription("The Powder Canister is a finely milled setting powder designed to set makeup and control shine. With a lightweight and translucent formula, it provides a smooth and matte finish.");
        powderCanister.setCategory("beauty");
        powderCanister.setPrice(14.99);
        powderCanister.setDiscountPercentage(9.84);
        powderCanister.setRating(4.64);
        powderCanister.setStock(89);
        powderCanister.setBrand("Velvet Touch");
        powderCanister.setSku("BEA-VEL-POW-003");
        powderCanister.setWeight(8); // in grams
        powderCanister.setWarrantyInformation("3 months warranty");
        powderCanister.setShippingInformation("Ships in 1-2 business days");
        powderCanister.setAvailabilityStatus("In Stock");
        powderCanister.setReturnPolicy("No return policy");
        powderCanister.setMinimumOrderQuantity(22);
        powderCanister.setThumbnail("https://cdn.dummyjson.com/product-images/beauty/powder-canister/thumbnail.webp");


        List<ProductsData> ListProducts = Arrays.asList(product,moisturizer,powderCanister);
        return ListProducts;
    }

    public static void insertData(List<ProductsData> ListProducts){
        try (Connection conn = dbConnection.getConnection()){
            PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO products_data( title, description, category, price, discount_percentage, rating, stock, brand, sku, weight, warranty_information, shipping_information, availability_status, return_policy, minimum_order_quantity, thumbnail) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)"
            );
            for(ProductsData product : ListProducts ) {
                ps.setString(1, product.getTitle());
                ps.setString(2, product.getDescription());
                ps.setString(3, product.getCategory());
                ps.setDouble(4, product.getPrice());
                ps.setDouble(5, product.getDiscountPercentage());
                ps.setDouble(6, product.getRating());
                ps.setInt(7, product.getStock());
                ps.setString(8, product.getBrand());
                ps.setString(9, product.getSku());
                ps.setDouble(10, product.getWeight());
                ps.setString(11, product.getWarrantyInformation());
                ps.setString(12, product.getShippingInformation());
                ps.setString(13, product.getAvailabilityStatus());
                ps.setString(14, product.getReturnPolicy());
                ps.setInt(15, product.getMinimumOrderQuantity());
                ps.setString(16, product.getThumbnail());

                ps.addBatch();
            }
            ps.executeBatch(); // Execute all inserts at once
            System.out.println("Batch insert completed successfully.");


        }catch (Exception e){
            e.printStackTrace();
        }
    }

}
