package com.neusoft.community.mall.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.neusoft.community.common.PageResult;
import com.neusoft.community.common.Result;
import com.neusoft.community.common.exception.BusinessException;
import com.neusoft.community.common.feign.UserFeignClient;
import com.neusoft.community.mall.entity.*;
import com.neusoft.community.mall.mapper.*;
import com.neusoft.community.mall.service.MallService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class MallServiceImpl implements MallService {

    private final ProductMapper productMapper;
    private final CategoryMapper categoryMapper;
    private final CartMapper cartMapper;
    private final OrderMapper orderMapper;
    private final OrderItemMapper orderItemMapper;
    private final UserFeignClient userFeignClient;

    // ==================== 商品 ====================

    @Override
    public PageResult<Product> getProductList(Integer page, Integer size, Long categoryId, String keyword) {
        LambdaQueryWrapper<Product> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Product::getStatus, 1);
        if (categoryId != null) {
            wrapper.eq(Product::getCategoryId, categoryId);
        }
        if (keyword != null && !keyword.isEmpty()) {
            wrapper.like(Product::getName, keyword);
        }
        wrapper.orderByDesc(Product::getCreateTime);
        Page<Product> pageResult = productMapper.selectPage(new Page<>(page, size), wrapper);
        return new PageResult<>(pageResult.getTotal(), pageResult.getRecords());
    }

    @Override
    public Product getProductDetail(Long productId) {
        Product product = productMapper.selectById(productId);
        if (product == null) {
            throw new BusinessException("商品不存在");
        }
        return product;
    }

    @Override
    @Transactional
    public Product createProduct(Product product) {
        product.setSales(0);
        product.setStatus(1);
        productMapper.insert(product);
        return product;
    }

    @Override
    @Transactional
    public Product updateProduct(Long productId, Product product) {
        Product exist = productMapper.selectById(productId);
        if (exist == null) {
            throw new BusinessException("商品不存在");
        }
        product.setId(productId);
        productMapper.updateById(product);
        return product;
    }

    @Override
    @Transactional
    public void deleteProduct(Long productId) {
        productMapper.deleteById(productId);
    }

    @Override
    public List<Product> getMerchantProducts(Long merchantId) {
        LambdaQueryWrapper<Product> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Product::getMerchantId, merchantId);
        wrapper.orderByDesc(Product::getCreateTime);
        return productMapper.selectList(wrapper);
    }

    // ==================== 分类 ====================

    @Override
    public Result<?> getCategories() {
        return Result.success(categoryMapper.selectList(null));
    }

    // ==================== 购物车 ====================

    @Override
    public List<Map<String, Object>> getCartList(Long userId) {
        List<Cart> carts = cartMapper.selectByUserId(userId);
        return carts.stream().map(cart -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", cart.getId());
            map.put("productId", cart.getProductId());
            map.put("quantity", cart.getQuantity());
            Product product = productMapper.selectById(cart.getProductId());
            if (product != null) {
                map.put("productName", product.getName());
                map.put("price", product.getPrice());
                map.put("images", product.getImages());
                map.put("stock", product.getStock());
            }
            return map;
        }).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public Result<String> addToCart(Long userId, Long productId, Integer quantity) {
        Product product = productMapper.selectById(productId);
        if (product == null) {
            throw new BusinessException(404, "商品不存在");
        }
        Cart existCart = cartMapper.selectByUserIdAndProductId(userId, productId);
        if (existCart != null) {
            existCart.setQuantity(existCart.getQuantity() + quantity);
            cartMapper.updateById(existCart);
        } else {
            Cart cart = new Cart();
            cart.setUserId(userId);
            cart.setProductId(productId);
            cart.setQuantity(quantity);
            cartMapper.insert(cart);
        }
        return Result.success("添加成功");
    }

    @Override
    @Transactional
    public Result<String> removeFromCart(Long userId, Long productId) {
        Cart cart = cartMapper.selectByUserIdAndProductId(userId, productId);
        if (cart != null) {
            cartMapper.deleteById(cart.getId());
        }
        return Result.success("删除成功");
    }

    @Override
    @Transactional
    public Result<String> updateCartQuantity(Long userId, Long productId, Integer quantity) {
        Cart cart = cartMapper.selectByUserIdAndProductId(userId, productId);
        if (cart != null) {
            cart.setQuantity(quantity);
            cartMapper.updateById(cart);
        }
        return Result.success("更新成功");
    }

    // ==================== 订单 ====================

    @Override
    @Transactional
    public Result<?> createOrder(Long userId, Map<String, Object> orderData) {
        @SuppressWarnings("unchecked")
        List<Map<String, Object>> items = (List<Map<String, Object>>) orderData.get("items");
        if (items == null || items.isEmpty()) {
            throw new BusinessException("订单商品不能为空");
        }

        String orderNo = "ORD" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"))
                + String.format("%04d", new Random().nextInt(10000));

        BigDecimal totalAmount = BigDecimal.ZERO;
        List<OrderItem> orderItems = new ArrayList<>();
        Long merchantId = null; // 从商品中获取商家ID

        for (Map<String, Object> item : items) {
            Long productId = ((Number) item.get("productId")).longValue();
            Integer quantity = (Integer) item.getOrDefault("quantity", 1);
            Product product = productMapper.selectById(productId);
            if (product == null) {
                throw new BusinessException("商品 ID=" + productId + " 不存在");
            }
            if (product.getStock() < quantity) {
                throw new BusinessException("商品「" + product.getName() + "」库存不足");
            }

            // 记录所属商家ID
            if (merchantId == null) {
                merchantId = product.getMerchantId();
            }

            BigDecimal itemTotal = product.getPrice().multiply(BigDecimal.valueOf(quantity));
            totalAmount = totalAmount.add(itemTotal);

            OrderItem orderItem = new OrderItem();
            orderItem.setProductId(productId);
            orderItem.setProductName(product.getName());
            orderItem.setPrice(product.getPrice());
            orderItem.setQuantity(quantity);
            orderItem.setProductImage(product.getImages());
            orderItems.add(orderItem);

            // 减库存
            product.setStock(product.getStock() - quantity);
            product.setSales((product.getSales() == null ? 0 : product.getSales()) + quantity);
            productMapper.updateById(product);
        }

        Order order = new Order();
        order.setOrderNo(orderNo);
        order.setUserId(userId);
        order.setMerchantId(merchantId);
        order.setTotalAmount(totalAmount);
        order.setStatus(0); // 待付款
        order.setReceiverName((String) orderData.getOrDefault("receiverName", ""));
        order.setReceiverPhone((String) orderData.getOrDefault("receiverPhone", ""));
        order.setReceiverAddress((String) orderData.getOrDefault("receiverAddress", ""));
        order.setRemark((String) orderData.getOrDefault("remark", ""));
        orderMapper.insert(order);

        for (OrderItem oi : orderItems) {
            oi.setOrderId(order.getId());
            orderItemMapper.insert(oi);
        }

        // 清空购物车中已购买商品
        for (Map<String, Object> item : items) {
            Long productId = ((Number) item.get("productId")).longValue();
            Cart cart = cartMapper.selectByUserIdAndProductId(userId, productId);
            if (cart != null) {
                cartMapper.deleteById(cart.getId());
            }
        }

        Map<String, Object> result = new HashMap<>();
        result.put("orderId", order.getId());
        result.put("orderNo", orderNo);
        result.put("totalAmount", totalAmount);
        return Result.success("下单成功", result);
    }

    @Override
    public Result<?> getOrderList(Long userId, String role) {
        List<Order> orders;
        if ("MERCHANT".equals(role)) {
            orders = orderMapper.selectByMerchantId(userId);
        } else {
            orders = orderMapper.selectByUserId(userId);
        }

        List<Map<String, Object>> result = orders.stream().map(order -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", order.getId());
            map.put("orderNo", order.getOrderNo());
            map.put("totalAmount", order.getTotalAmount());
            map.put("status", order.getStatus());
            map.put("receiverName", order.getReceiverName());
            map.put("receiverPhone", order.getReceiverPhone());
            map.put("receiverAddress", order.getReceiverAddress());
            map.put("createTime", order.getCreateTime());
            map.put("items", orderItemMapper.selectByOrderId(order.getId()));
            return map;
        }).collect(Collectors.toList());

        return Result.success(result);
    }

    @Override
    public Result<?> getOrderDetail(Long orderId) {
        Order order = orderMapper.selectById(orderId);
        if (order == null) {
            throw new BusinessException("订单不存在");
        }
        Map<String, Object> result = new HashMap<>();
        result.put("order", order);
        result.put("items", orderItemMapper.selectByOrderId(orderId));
        return Result.success(result);
    }

    @Override
    @Transactional
    public Result<?> payOrder(Long orderId) {
        Order order = orderMapper.selectById(orderId);
        if (order == null) throw new BusinessException("订单不存在");
        if (order.getStatus() != 0) throw new BusinessException("订单状态不允许支付");

        // 钱包扣款
        Map<String, Object> deductParams = new HashMap<>();
        deductParams.put("userId", order.getUserId());
        deductParams.put("amount", order.getTotalAmount());
        try {
            Result<?> deductResult = userFeignClient.deduct(deductParams);
            if (deductResult == null || deductResult.getCode() != 200) {
                String errMsg = deductResult != null ? deductResult.getMessage() : "钱包扣款失败";
                throw new BusinessException(errMsg);
            }
        } catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            log.error("订单支付扣款异常: orderId={}, userId={}, amount={}", orderId, order.getUserId(), order.getTotalAmount(), e);
            throw new BusinessException("支付失败：" + e.getMessage());
        }

        order.setPayMethod("wallet");
        order.setStatus(1); // 已付款/待发货
        orderMapper.updateById(order);
        return Result.success("支付成功");
    }

    @Override
    @Transactional
    public Result<?> cancelOrder(Long orderId) {
        Order order = orderMapper.selectById(orderId);
        if (order == null) throw new BusinessException("订单不存在");
        if (order.getStatus() >= 2) throw new BusinessException("订单状态不允许取消");

        // 恢复库存
        List<OrderItem> items = orderItemMapper.selectByOrderId(orderId);
        for (OrderItem item : items) {
            Product product = productMapper.selectById(item.getProductId());
            if (product != null) {
                product.setStock(product.getStock() + item.getQuantity());
                productMapper.updateById(product);
            }
        }

        order.setStatus(4); // 已取消
        orderMapper.updateById(order);
        return Result.success("取消成功");
    }

    @Override
    @Transactional
    public Result<?> shipOrder(Long orderId) {
        Order order = orderMapper.selectById(orderId);
        if (order == null) throw new BusinessException("订单不存在");
        if (order.getStatus() != 1) throw new BusinessException("订单状态不允许发货");
        order.setStatus(2); // 已发货
        orderMapper.updateById(order);
        return Result.success("发货成功");
    }
}
