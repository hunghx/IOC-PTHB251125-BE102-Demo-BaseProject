package ra.edu.bussiness.impl;

import ra.edu.bussiness.IProductService;
import ra.edu.model.Product;

import java.time.LocalDateTime;
import java.util.*;

public class ProductServiceImpl implements IProductService {
    private final static List<Product> products = new ArrayList<>();
    static {
        products.add(new Product("P001","IPhone 14 Pro",499.99f,99, LocalDateTime.now(), null));
        products.add(new Product("P002","IPhone 15 Pro",699.99f,99, LocalDateTime.now(), null));
        products.add(new Product("P003","IPhone 17 Pro",999.99f,99, LocalDateTime.now(), null));
        products.add(new Product("P004","IPhone 8 Pro",19.99f,99, LocalDateTime.now(), null));
        products.add(new Product("P005","IPhone xs",99.99f,99, LocalDateTime.now(), null));
    }
    @Override
    public void add(Product product) {
        products.add(product);
    }

    @Override
    public void update(Product product, String id) {
        products.set(products.indexOf(findById(id)), product);
    }

    @Override
    public void delete(String id) {
        Product p = findById(id);
        if (p != null) {
            products.remove(p);
        }
    }

    @Override
    public Product findById(String id) {
        for(Product product:products){
            if (product.getId().equals(id)){
                return product;
            }
        }
        return null;
    }

    @Override
    public List<Product> findAll() {
        return products;
    }

    @Override
    public void sort() {

    }

    @Override
    public boolean existById(String id) {
        for (Product product:products){
            if (product.getId().equals(id)){
                return true;
            }
        };
        return false;
    }

    @Override
    public Map<String, Integer> statisticsProduct() {
        Map<String, Integer> map = new TreeMap();
        // lập qua từng sp và kiểm tra khaongr giá
        for (Product product:products){
            String type = "";
            if (product.getPrice()<20){
                type = "Hàng giá rẻ";
            } else if (product.getPrice()<200) {
                type = "Hàng rep 1:1";
            }else {
                type= "Hàng Auth";
            }

            // kiê tra tồn tai
            if (map.containsKey(type)){
                // tăng số lượng
                map.put(type, map.get(type) + 1);
            }else {
                // tạo mới sô lượng ban đầu = 1
                map.put(type, 1);
            }
        }
        return map;
    }
}
