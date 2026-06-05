package com.neusoft.community.mall.service;

import com.neusoft.community.common.PageResult;
import com.neusoft.community.common.Result;
import com.neusoft.community.mall.entity.Cart;
import com.neusoft.community.mall.entity.Order;
import com.neusoft.community.mall.entity.Product;
import java.util.List;
import java.util.Map;

/**
 * 商城服务接口
 */
public interface MallService {

    // ========== 商品 ==========
    PageResult<Product> getProductList(Integer page, Integer size, Long categoryId, String keyword);
    Product getProductDetail(Long productId);
    Product createProduct(Product product);
    Product updateProduct(Long productId, Product product);
    void deleteProduct(Long productId);
    List<Product> getMerchantProducts(Long merchantId);

    // ========== 分类 ==========
    Result<?> getCategories();

    // ========== 购物车 ==========
    List<Map<String, Object>> getCartList(Long userId);
    Result<String> addToCart(Long userId, Long productId, Integer quantity);
    Result<String> removeFromCart(Long userId, Long productId);
    Result<String> updateCartQuantity(Long userId, Long productId, Integer quantity);

    // ========== 订单 ==========
    Result<?> createOrder(Long userId, Map<String, Object> orderData);
    Result<?> getOrderList(Long userId, String role);
    Result<?> getOrderDetail(Long orderId);
    Result<?> payOrder(Long orderId);
    Result<?> cancelOrder(Long orderId);
    Result<?> shipOrder(Long orderId);
}
