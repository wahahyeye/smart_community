package com.neusoft.community.service.controller;

import com.neusoft.community.common.Result;
import com.neusoft.community.common.annotation.NoAuth;
import com.neusoft.community.common.feign.UserFeignClient;
import com.neusoft.community.service.entity.*;
import com.neusoft.community.service.mapper.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/community")
@RequiredArgsConstructor
@Slf4j
public class CommunityController {

    private final NoticeMapper noticeMapper;
    private final ParkSpaceMapper parkSpaceMapper;
    private final ParkApplicationMapper parkAppMapper;
    private final RepairApplicationMapper repairMapper;
    private final ComplaintMapper complaintMapper;
    private final FeeConfigMapper feeConfigMapper;
    private final PropertyPaymentMapper paymentMapper;
    private final VisitorMapper visitorMapper;
    private final UserFeignClient userFeignClient;

    // ============ 用户首页仪表盘 ============
    @GetMapping("/dashboard/stats")
    public Result<Map<String, Object>> dashboardStats(@RequestAttribute("userId") Long userId) {
        Map<String, Object> stats = new HashMap<>();

        // 1. 待缴物业账单数量（未缴清的费用类型数）
        List<FeeConfig> configs = feeConfigMapper.selectActive();
        int unpaidCount = 0;
        for (FeeConfig fc : configs) {
            BigDecimal paid = paymentMapper.sumPaidAmountByUserAndConfig(userId, fc.getId());
            BigDecimal configAmt = fc.getUnitPrice() != null ? fc.getUnitPrice() : BigDecimal.ZERO;
            if (configAmt.compareTo(paid) > 0) unpaidCount++;
        }
        stats.put("unpaidBills", unpaidCount);

        // 2. 车位状态
        List<ParkApplication> parkApps = parkAppMapper.selectByUserId(userId);
        String parkingStatus = "未绑定";
        if (parkApps != null && !parkApps.isEmpty()) {
            ParkApplication latest = parkApps.get(parkApps.size() - 1);
            int st = latest.getStatus() != null ? latest.getStatus() : 0;
            parkingStatus = (st == 1) ? "已绑定" : (st == 0 ? "审核中" : "已拒绝");
        }
        stats.put("parkingStatus", parkingStatus);

        // 3. 已发布公告总数
        List<Notice> allNotices = noticeMapper.selectPublished();
        stats.put("noticesCount", allNotices.size());

        // 4. 待处理报修数
        List<RepairApplication> myRepairs = repairMapper.selectByUserId(userId);
        int pendingCount = 0;
        if (myRepairs != null) {
            for (RepairApplication r : myRepairs) {
                if (r.getStatus() != null && r.getStatus() == 0) pendingCount++;
            }
        }
        stats.put("pendingRepairs", pendingCount);

        return Result.success(stats);
    }

    /** 管理端仪表盘 - 待处理事项统计 */
    @NoAuth
    @GetMapping("/dashboard/stats/admin")
    public Result<Map<String, Object>> adminDashboardStats() {
        Map<String, Object> stats = new HashMap<>();

        // 访客待审批数（status=0 未到访）
        List<Visitor> allVisitors = visitorMapper.selectAllVisitors();
        long pendingVisitors = 0;
        if (allVisitors != null) {
            pendingVisitors = allVisitors.stream().filter(v -> v.getStatus() != null && v.getStatus() == 0).count();
        }
        stats.put("pendingVisitors", pendingVisitors);

        // 投诉待处理数（status=0）
        List<Complaint> allComplaints = complaintMapper.selectList(null);
        long pendingComplaints = 0;
        if (allComplaints != null) {
            pendingComplaints = allComplaints.stream().filter(c -> c.getStatus() != null && c.getStatus() == 0).count();
        }
        stats.put("pendingComplaints", pendingComplaints);

        // 报修待处理数（status=0）
        List<RepairApplication> pendingRepairs = repairMapper.selectPending();
        stats.put("pendingRepairs", pendingRepairs != null ? pendingRepairs.size() : 0);

        // 车位申请待审批数（status=0）
        List<ParkApplication> pendingParkApps = parkAppMapper.selectPending();
        stats.put("pendingParkApps", pendingParkApps != null ? pendingParkApps.size() : 0);

        return Result.success(stats);
    }

    // ============ 公告 ============
    @NoAuth @GetMapping("/notice/list")
    public Result<List<Notice>> listNotice() { return Result.success(noticeMapper.selectPublished()); }

    @GetMapping("/notice/{id}")
    public Result<Notice> getNotice(@PathVariable Long id) { return Result.success(noticeMapper.selectById(id)); }

    @PostMapping("/notice/create")
    public Result<String> createNotice(@RequestBody Notice notice) { noticeMapper.insert(notice); return Result.success("发布成功"); }

    @PutMapping("/notice/update/{id}")
    public Result<String> updateNotice(@PathVariable Long id, @RequestBody Notice notice) { notice.setId(id); noticeMapper.updateById(notice); return Result.success("更新成功"); }

    @DeleteMapping("/notice/delete/{id}")
    public Result<String> deleteNotice(@PathVariable Long id) { noticeMapper.deleteById(id); return Result.success("删除成功"); }

    // ============ 车位 ============
    @NoAuth @GetMapping("/park/list")
    public Result<List<ParkSpace>> listParkSpace() { return Result.success(parkSpaceMapper.selectList(null)); }

    @GetMapping("/park/available")
    public Result<List<ParkSpace>> availableParkSpace() { return Result.success(parkSpaceMapper.selectAvailable()); }

    @PostMapping("/park/create")
    public Result<String> createParkSpace(@RequestBody ParkSpace ps) { 
        if (ps.getStatus() == null) ps.setStatus(0); 
        parkSpaceMapper.insert(ps); 
        return Result.success("添加成功"); 
    }

    @PutMapping("/park/update/{id}")
    public Result<String> updateParkSpace(@PathVariable Long id, @RequestBody ParkSpace ps) { ps.setId(id); parkSpaceMapper.updateById(ps); return Result.success("更新成功"); }

    @DeleteMapping("/park/delete/{id}")
    public Result<String> deleteParkSpace(@PathVariable Long id) { parkSpaceMapper.deleteById(id); return Result.success("删除成功"); }

    @PostMapping("/park/apply")
    public Result<String> applyPark(@RequestAttribute("userId") Long userId, @RequestBody ParkApplication app) {
        app.setUserId(userId); app.setStatus(0); parkAppMapper.insert(app); return Result.success("申请已提交");
    }

    @GetMapping("/park/my-applications")
    public Result<List<ParkApplication>> myParkApps(@RequestAttribute("userId") Long userId) {
        return Result.success(parkAppMapper.selectByUserId(userId));
    }

    @GetMapping("/park/pending")
    public Result<List<ParkApplication>> pendingParkApps() { return Result.success(parkAppMapper.selectPending()); }

    /** 管理员查看所有车位申请（含全部状态） */
    @GetMapping("/park/applications")
    public Result<List<ParkApplication>> allParkApps() { return Result.success(parkAppMapper.selectList(null)); }

    @PutMapping("/park/approve/{id}")
    public Result<String> approvePark(@PathVariable Long id, @RequestBody Map<String, Object> data) {
        ParkApplication app = parkAppMapper.selectById(id);
        if (app == null) return Result.fail("申请不存在");
        if (data.get("status") != null) app.setStatus(((Number) data.get("status")).intValue());
        if (data.get("reason") != null) app.setReason((String) data.get("reason"));
        parkAppMapper.updateById(app);
        return Result.success("已处理");
    }

    // ============ 报修 ============
    @PostMapping("/repair/apply")
    public Result<String> applyRepair(@RequestAttribute("userId") Long userId, @RequestBody RepairApplication ra) {
        ra.setUserId(userId); ra.setStatus(0); repairMapper.insert(ra); return Result.success("报修已提交");
    }

    @GetMapping("/repair/my")
    public Result<List<RepairApplication>> myRepairs(@RequestAttribute("userId") Long userId) {
        return Result.success(repairMapper.selectByUserId(userId));
    }

    @GetMapping("/repair/pending")
    public Result<List<RepairApplication>> pendingRepairs() { return Result.success(repairMapper.selectPending()); }

    @PutMapping("/repair/handle/{id}")
    public Result<String> handleRepair(@PathVariable Long id, @RequestBody Map<String, Object> data) {
        RepairApplication ra = repairMapper.selectById(id);
        if (ra == null) return Result.fail("报修不存在");
        if (data.get("status") != null) ra.setStatus(((Number) data.get("status")).intValue());
        if (data.get("handleResult") != null) ra.setHandleResult((String) data.get("handleResult"));
        repairMapper.updateById(ra);
        return Result.success("已处理");
    }

    // ============ 投诉 ============
    @PostMapping("/complaint/create")
    public Result<String> createComplaint(@RequestAttribute("userId") Long userId, @RequestBody Complaint c) {
        c.setUserId(userId); c.setStatus(0); complaintMapper.insert(c); return Result.success("投诉已提交");
    }

    @GetMapping("/complaint/my")
    public Result<List<Complaint>> myComplaints(@RequestAttribute("userId") Long userId) {
        return Result.success(complaintMapper.selectByUserId(userId));
    }

    @GetMapping("/complaint/list")
    public Result<List<Complaint>> listComplaints() { return Result.success(complaintMapper.selectList(null)); }

    @PutMapping("/complaint/handle/{id}")
    public Result<String> handleComplaint(@PathVariable Long id, @RequestBody Map<String, Object> data) {
        Complaint c = complaintMapper.selectById(id);
        if (c == null) return Result.fail("投诉不存在");
        if (data.get("status") != null) c.setStatus(((Number) data.get("status")).intValue());
        if (data.get("handleResult") != null) c.setHandleResult((String) data.get("handleResult"));
        complaintMapper.updateById(c);
        return Result.success("已处理");
    }

    // ============ 缴费 ============
    @NoAuth @GetMapping("/fee/config")
    public Result<List<FeeConfig>> feeConfigs() { return Result.success(feeConfigMapper.selectActive()); }

    /**
     * 获取我的待缴费用（配置金额 - 已缴金额），按类型聚合
     */
    @GetMapping("/fee/my")
    public Result<Map<String, Object>> myFees(@RequestAttribute("userId") Long userId) {
        List<FeeConfig> configs = feeConfigMapper.selectActive();
        Map<String, Map<String, Object>> grouped = new HashMap<>();
        for (FeeConfig fc : configs) {
            String type = (fc.getFeeType() != null ? fc.getFeeType() : "other").toLowerCase();
            grouped.computeIfAbsent(type, k -> {
                Map<String, Object> item = new HashMap<>();
                item.put("configAmount", BigDecimal.ZERO);
                item.put("paidAmount", BigDecimal.ZERO);
                item.put("configIds", new java.util.ArrayList<Long>());
                item.put("name", fc.getFeeName());
                item.put("unit", fc.getUnit());
                return item;
            });
            Map<String, Object> item = grouped.get(type);
            BigDecimal configAmt = fc.getUnitPrice() != null ? fc.getUnitPrice() : BigDecimal.ZERO;
            item.put("configAmount", ((BigDecimal) item.get("configAmount")).add(configAmt));
            BigDecimal paid = paymentMapper.sumPaidAmountByUserAndConfig(userId, fc.getId());
            item.put("paidAmount", ((BigDecimal) item.get("paidAmount")).add(paid));
            ((java.util.ArrayList<Long>) item.get("configIds")).add(fc.getId());
        }
        Map<String, Object> result = new HashMap<>();
        for (Map.Entry<String, Map<String, Object>> entry : grouped.entrySet()) {
            Map<String, Object> item = entry.getValue();
            BigDecimal configAmount = (BigDecimal) item.get("configAmount");
            BigDecimal paidAmount = (BigDecimal) item.get("paidAmount");
            BigDecimal remaining = configAmount.subtract(paidAmount).max(BigDecimal.ZERO);
            item.put("id", ((java.util.ArrayList<Long>) item.get("configIds")).get(0));
            item.put("amount", remaining);
            item.remove("configIds");
            result.put(entry.getKey(), item);
        }
        return Result.success(result);
    }

    @NoAuth @GetMapping("/fee/config/type/{type}")
    public Result<FeeConfig> feeConfigByType(@PathVariable String type) {
        List<FeeConfig> list = feeConfigMapper.selectActive();
        FeeConfig fc = list.stream()
            .filter(f -> f.getFeeType() != null && f.getFeeType().equalsIgnoreCase(type))
            .findFirst().orElse(null);
        return fc != null ? Result.success(fc) : Result.fail("未找到该类型费用配置");
    }

    @PostMapping("/fee/config")
    public Result<String> createFeeConfig(@RequestBody FeeConfig fc) { feeConfigMapper.insert(fc); return Result.success("创建成功"); }

    @PutMapping("/fee/config/{id}")
    public Result<String> updateFeeConfig(@PathVariable Long id, @RequestBody FeeConfig fc) { fc.setId(id); feeConfigMapper.updateById(fc); return Result.success("更新成功"); }

    // 按类型更新费用配置
    @PutMapping("/fee/config/type/{type}")
    public Result<String> updateFeeConfigByType(@PathVariable String type, @RequestBody Map<String, Object> data) {
        List<FeeConfig> list = feeConfigMapper.selectActive();
        FeeConfig existing = list.stream()
            .filter(f -> f.getFeeType() != null && f.getFeeType().equalsIgnoreCase(type))
            .findFirst().orElse(null);
        if (existing != null) {
            if (data.get("name") != null) existing.setFeeName((String)data.get("name"));
            if (data.get("amount") != null) existing.setUnitPrice(new java.math.BigDecimal(data.get("amount").toString()));
            if (data.get("unit") != null) existing.setUnit((String)data.get("unit"));
            feeConfigMapper.updateById(existing);
            return Result.success("更新成功");
        }
        // 不存在则新增
        FeeConfig fc = new FeeConfig();
        fc.setFeeType(type);
        fc.setFeeName((String)data.getOrDefault("name", type + "费"));
        if (data.get("amount") != null) fc.setUnitPrice(new java.math.BigDecimal(data.get("amount").toString()));
        fc.setUnit((String)data.getOrDefault("unit", "元/月"));
        fc.setStatus(1);
        feeConfigMapper.insert(fc);
        return Result.success("创建成功");
    }

    @PostMapping("/payment/pay")
    public Result<String> payFee(@RequestAttribute("userId") Long userId, @RequestBody Map<String, Object> data) {
        String method = data.get("method") != null ? data.get("method").toString() : "wallet";
        BigDecimal amount = new BigDecimal(data.get("amount").toString());

        // 解析 feeConfigId：优先取直接传入的，否则按 type 匹配 FeeConfig
        Long feeConfigId = null;
        Object feeConfigIdObj = data.get("feeConfigId");
        if (feeConfigIdObj != null) {
            feeConfigId = ((Number) feeConfigIdObj).longValue();
        } else {
            String feeType = data.get("type") != null ? data.get("type").toString() : null;
            if (feeType != null) {
                List<FeeConfig> configs = feeConfigMapper.selectActive();
                FeeConfig matched = configs.stream()
                    .filter(f -> f.getFeeType() != null && f.getFeeType().equalsIgnoreCase(feeType))
                    .findFirst().orElse(null);
                if (matched != null) {
                    feeConfigId = matched.getId();
                }
            }
        }

        // 如果是钱包支付，先扣款
        if ("wallet".equals(method)) {
            Map<String, Object> deductParams = new HashMap<>();
            deductParams.put("userId", userId);
            deductParams.put("amount", amount);
            try {
                Result<?> deductResult = userFeignClient.deduct(deductParams);
                if (deductResult == null || deductResult.getCode() != 200) {
                    String errMsg = deductResult != null ? deductResult.getMessage() : "钱包扣款失败";
                    return Result.fail(errMsg);
                }
            } catch (Exception e) {
                log.error("钱包扣款异常: userId={}, amount={}", userId, amount, e);
                return Result.fail("钱包扣款失败：" + e.getMessage());
            }
        }

        PropertyPayment payment = new PropertyPayment();
        payment.setUserId(userId);
        payment.setFeeConfigId(feeConfigId);
        payment.setAmount(amount);
        payment.setPayMethod(method);
        payment.setStatus(1);
        payment.setPayTime(java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));

        if (data.get("note") != null) {
            payment.setNote(data.get("note").toString());
        }

        paymentMapper.insert(payment);
        return Result.success("缴费成功");
    }

    /**
     * 一键缴纳全部费用：一次性扣款 + 批量创建缴费记录
     */
    @PostMapping("/payment/payAll")
    public Result<String> payAllFees(@RequestAttribute("userId") Long userId, @RequestBody Map<String, Object> data) {
        String method = data.get("method") != null ? data.get("method").toString() : "wallet";
        @SuppressWarnings("unchecked")
        List<Map<String, Object>> fees = (List<Map<String, Object>>) data.get("fees");
        if (fees == null || fees.isEmpty()) {
            return Result.fail("请选择要缴纳的费用");
        }

        // 计算总金额
        BigDecimal totalAmount = BigDecimal.ZERO;
        for (Map<String, Object> fee : fees) {
            totalAmount = totalAmount.add(new BigDecimal(fee.get("amount").toString()));
        }

        // 钱包支付：一次性扣款
        if ("wallet".equals(method)) {
            Map<String, Object> deductParams = new HashMap<>();
            deductParams.put("userId", userId);
            deductParams.put("amount", totalAmount);
            try {
                Result<?> deductResult = userFeignClient.deduct(deductParams);
                if (deductResult == null || deductResult.getCode() != 200) {
                    String errMsg = deductResult != null ? deductResult.getMessage() : "钱包扣款失败";
                    return Result.fail(errMsg);
                }
            } catch (Exception e) {
                log.error("批量缴费-钱包扣款异常: userId={}, totalAmount={}", userId, totalAmount, e);
                return Result.fail("钱包扣款失败：" + e.getMessage());
            }
        }

        // 批量创建缴费记录
        List<FeeConfig> configs = feeConfigMapper.selectActive();
        String now = java.time.LocalDateTime.now()
                .format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        int count = 0;

        for (Map<String, Object> fee : fees) {
            String feeType = fee.get("type") != null ? fee.get("type").toString() : null;
            BigDecimal amount = new BigDecimal(fee.get("amount").toString());

            // 匹配费用配置
            Long feeConfigId = null;
            Object fid = fee.get("feeConfigId");
            if (fid != null) {
                feeConfigId = ((Number) fid).longValue();
            } else if (feeType != null) {
                FeeConfig matched = configs.stream()
                        .filter(f -> f.getFeeType() != null && f.getFeeType().equalsIgnoreCase(feeType))
                        .findFirst().orElse(null);
                if (matched != null) feeConfigId = matched.getId();
            }

            PropertyPayment payment = new PropertyPayment();
            payment.setUserId(userId);
            payment.setFeeConfigId(feeConfigId);
            payment.setAmount(amount);
            payment.setPayMethod(method);
            payment.setStatus(1);
            payment.setPayTime(now);
            payment.setNote("一键缴费");

            paymentMapper.insert(payment);
            count++;
        }

        return Result.success("成功缴纳 " + count + " 项费用，合计 ¥" + totalAmount);
    }

    @GetMapping("/payment/my")
    public Result<List<Map<String, Object>>> myPayments(@RequestAttribute("userId") Long userId) {
        List<PropertyPayment> payments = paymentMapper.selectByUserId(userId);
        return Result.success(enrichPayments(payments));
    }

    @GetMapping("/payment/list")
    public Result<List<Map<String, Object>>> allPayments() {
        List<PropertyPayment> payments = paymentMapper.selectList(null);
        return Result.success(enrichPayments(payments));
    }

    /** 为缴费记录附加费用类型名称信息 */
    private List<Map<String, Object>> enrichPayments(List<PropertyPayment> payments) {
        List<FeeConfig> configs = feeConfigMapper.selectActive();
        Map<Long, FeeConfig> configMap = new HashMap<>();
        for (FeeConfig fc : configs) configMap.put(fc.getId(), fc);
        List<Map<String, Object>> result = new java.util.ArrayList<>();
        for (PropertyPayment p : payments) {
            Map<String, Object> item = new HashMap<>();
            item.put("id", p.getId());
            item.put("userId", p.getUserId());
            item.put("feeConfigId", p.getFeeConfigId());
            item.put("amount", p.getAmount());
            item.put("status", p.getStatus());
            item.put("payMethod", p.getPayMethod());
            item.put("note", p.getNote());
            item.put("payTime", p.getPayTime());
            item.put("createTime", p.getCreateTime());
            FeeConfig fc = p.getFeeConfigId() != null ? configMap.get(p.getFeeConfigId()) : null;
            item.put("type", fc != null ? fc.getFeeType() : null);
            item.put("typeName", fc != null ? fc.getFeeName() : null);
            result.add(item);
        }
        return result;
    }

    @PutMapping("/payment/update/{id}")
    public Result<String> updatePayment(@PathVariable Long id, @RequestBody Map<String, Object> data) {
        PropertyPayment p = paymentMapper.selectById(id);
        if (p == null) return Result.fail("缴费记录不存在");
        if (data.get("status") != null) p.setStatus(((Number) data.get("status")).intValue());
        if (data.get("payTime") != null) p.setPayTime((String) data.get("payTime"));
        paymentMapper.updateById(p);
        return Result.success("更新成功");
    }

    @DeleteMapping("/payment/delete/{id}")
    public Result<String> deletePayment(@PathVariable Long id) { paymentMapper.deleteById(id); return Result.success("删除成功"); }

    // ============ 访客 ============
    @PostMapping("/visitor/register")
    public Result<String> registerVisitor(@RequestAttribute("userId") Long userId, @RequestBody Visitor visitor) {
        visitor.setUserId(userId); visitor.setStatus(0); visitorMapper.insert(visitor); return Result.success("登记成功");
    }

    // 管理员添加访客（无需userId）
    @PostMapping("/visitor/create")
    public Result<String> createVisitor(@RequestBody Visitor visitor) {
        if (visitor.getStatus() == null) visitor.setStatus(0);
        visitorMapper.insert(visitor); return Result.success("添加成功");
    }

    @GetMapping("/visitor/list")
    public Result<List<Visitor>> listVisitors() { return Result.success(visitorMapper.selectAllVisitors()); }

    @GetMapping("/visitor/my")
    public Result<List<Visitor>> myVisitors(@RequestAttribute("userId") Long userId) {
        return Result.success(visitorMapper.selectByUserId(userId));
    }

    @PutMapping("/visitor/approve/{id}")
    public Result<String> approveVisistor(@PathVariable Long id) {
        Visitor v = visitorMapper.selectById(id);
        if (v != null) { v.setStatus(1); visitorMapper.updateById(v); }
        return Result.success("已审批");
    }

    @DeleteMapping("/visitor/delete/{id}")
    public Result<String> deleteVisitor(@PathVariable Long id) {
        visitorMapper.deleteById(id); return Result.success("删除成功");
    }
}
