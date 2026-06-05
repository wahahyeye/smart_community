package com.neusoft.community.mall.controller;

import com.neusoft.community.common.PageResult;
import com.neusoft.community.common.Result;
import com.neusoft.community.common.annotation.NoAuth;
import com.neusoft.community.mall.entity.Product;
import com.neusoft.community.mall.service.MallService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 商城服务控制器
 */
@RestController
@RequestMapping("/mall")
@RequiredArgsConstructor
public class MallController {

    private final MallService mallService;

    // ==================== 商品 ====================

    @NoAuth
    @GetMapping("/product/list")
    public Result<PageResult<Product>> getProductList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) String keyword) {
        return Result.success(mallService.getProductList(page, size, categoryId, keyword));
    }

    @NoAuth
    @GetMapping("/product/detail/{productId}")
    public Result<Product> getProductDetail(@PathVariable Long productId) {
        return Result.success(mallService.getProductDetail(productId));
    }

    @PostMapping("/product/create")
    public Result<Product> createProduct(@RequestAttribute("userId") Long merchantId, @RequestBody Product product) {
        product.setMerchantId(merchantId);
        return Result.success(mallService.createProduct(product));
    }

    @PutMapping("/product/update/{productId}")
    public Result<Product> updateProduct(@PathVariable Long productId, @RequestBody Product product) {
        return Result.success(mallService.updateProduct(productId, product));
    }

    @DeleteMapping("/product/delete/{productId}")
    public Result<String> deleteProduct(@PathVariable Long productId) {
        mallService.deleteProduct(productId);
        return Result.success("删除成功");
    }

    @GetMapping("/product/merchant")
    public Result<List<Product>> getMerchantProducts(@RequestAttribute("userId") Long merchantId) {
        return Result.success(mallService.getMerchantProducts(merchantId));
    }

    @NoAuth
    @GetMapping("/category/list")
    public Result<?> getCategories() {
        return mallService.getCategories();
    }

    // ==================== 购物车 ====================

    @GetMapping("/cart/list")
    public Result<List<Map<String, Object>>> getCartList(@RequestAttribute("userId") Long userId) {
        return Result.success(mallService.getCartList(userId));
    }

    @PostMapping("/cart/add")
    public Result<String> addToCart(@RequestAttribute("userId") Long userId,
                                     @RequestBody Map<String, Object> data) {
        Long productId = ((Number) data.get("productId")).longValue();
        Integer quantity = (Integer) data.getOrDefault("quantity", 1);
        return mallService.addToCart(userId, productId, quantity);
    }

    @PostMapping("/cart/delete")
    public Result<String> removeFromCart(@RequestAttribute("userId") Long userId,
                                          @RequestBody Map<String, Object> data) {
        Long productId = ((Number) data.get("productId")).longValue();
        return mallService.removeFromCart(userId, productId);
    }

    @PostMapping("/cart/update")
    public Result<String> updateCart(@RequestAttribute("userId") Long userId,
                                      @RequestBody Map<String, Object> data) {
        Long productId = ((Number) data.get("productId")).longValue();
        Integer quantity = (Integer) data.get("quantity");
        return mallService.updateCartQuantity(userId, productId, quantity);
    }

    // ==================== 订单 ====================

    @PostMapping("/order/create")
    public Result<?> createOrder(@RequestAttribute("userId") Long userId,
                                  @RequestBody Map<String, Object> orderData) {
        return mallService.createOrder(userId, orderData);
    }

    @GetMapping("/order/list")
    public Result<?> getOrderList(@RequestAttribute("userId") Long userId,
                                   @RequestAttribute("userRole") String role) {
        return mallService.getOrderList(userId, role);
    }

    @GetMapping("/order/detail/{orderId}")
    public Result<?> getOrderDetail(@PathVariable Long orderId) {
        return mallService.getOrderDetail(orderId);
    }

    @PostMapping("/order/pay/{orderId}")
    public Result<?> payOrder(@PathVariable Long orderId) {
        return mallService.payOrder(orderId);
    }

    @PostMapping("/order/cancel/{orderId}")
    public Result<?> cancelOrder(@PathVariable Long orderId) {
        return mallService.cancelOrder(orderId);
    }

    @PostMapping("/order/ship/{orderId}")
    public Result<?> shipOrder(@PathVariable Long orderId) {
        return mallService.shipOrder(orderId);
    }
}
