package ra.edu.bussiness;

import ra.edu.model.Product;

import java.util.Map;

public interface IProductService extends IBaseService<Product, String>{
    boolean existById(String id);
    Map<String, Integer> statisticsProduct();
}
