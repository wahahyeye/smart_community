package com.neusoft.community.service.controller;

import com.neusoft.community.common.Result;
import com.neusoft.community.common.annotation.NoAuth;
import com.neusoft.community.service.entity.*;
import com.neusoft.community.service.mapper.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/community")
@RequiredArgsConstructor
public class CommunityController {

    private final NoticeMapper noticeMapper;
    private final ParkSpaceMapper parkSpaceMapper;
    private final ParkApplicationMapper parkAppMapper;
    private final RepairApplicationMapper repairMapper;
    private final ComplaintMapper complaintMapper;
    private final FeeConfigMapper feeConfigMapper;
    private final PropertyPaymentMapper paymentMapper;
    private final VisitorMapper visitorMapper;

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
        if (ps.getStatus() == null) ps.setStatus("0"); 
        parkSpaceMapper.insert(ps); 
        return Result.success("添加成功"); 
    }

    @PutMapping("/park/update/{id}")
    public Result<String> updateParkSpace(@PathVariable Long id, @RequestBody ParkSpace ps) { ps.setId(id); parkSpaceMapper.updateById(ps); return Result.success("更新成功"); }

    @DeleteMapping("/park/delete/{id}")
    public Result<String> deleteParkSpace(@PathVariable Long id) { parkSpaceMapper.deleteById(id); return Result.success("删除成功"); }

    @PostMapping("/park/apply")
    public Result<String> applyPark(@RequestAttribute("userId") Long userId, @RequestBody ParkApplication app) {
        app.setUserId(userId); app.setStatus("0"); parkAppMapper.insert(app); return Result.success("申请已提交");
    }

    @GetMapping("/park/my-applications")
    public Result<List<ParkApplication>> myParkApps(@RequestAttribute("userId") Long userId) {
        return Result.success(parkAppMapper.selectByUserId(userId));
    }

    @GetMapping("/park/pending")
    public Result<List<ParkApplication>> pendingParkApps() { return Result.success(parkAppMapper.selectPending()); }

    @PutMapping("/park/approve/{id}")
    public Result<String> approvePark(@PathVariable Long id, @RequestBody Map<String, Object> data) {
        ParkApplication app = parkAppMapper.selectById(id);
        if (app == null) return Result.fail("申请不存在");
        if (data.get("status") != null) app.setStatus(String.valueOf(data.get("status")));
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
        if (data.get("assignedWorker") != null) ra.setAssignedWorker((String) data.get("assignedWorker"));
        if (data.get("handleDetail") != null) ra.setHandleDetail((String) data.get("handleDetail"));
        repairMapper.updateById(ra);
        return Result.success("已处理");
    }

    // ============ 投诉 ============
    @PostMapping("/complaint/create")
    public Result<String> createComplaint(@RequestAttribute("userId") Long userId, @RequestBody Complaint c) {
        c.setUserId(userId); c.setIsHandled(0); complaintMapper.insert(c); return Result.success("投诉已提交");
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
        if (data.get("status") != null) c.setIsHandled(((Number) data.get("status")).intValue());
        if (data.get("handleResult") != null) c.setHandleResult((String) data.get("handleResult"));
        complaintMapper.updateById(c);
        return Result.success("已处理");
    }

    // ============ 缴费 ============
    @NoAuth @GetMapping("/fee/config")
    public Result<List<FeeConfig>> feeConfigs() { return Result.success(feeConfigMapper.selectActive()); }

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
            if (data.get("name") != null) existing.setName((String)data.get("name"));
            if (data.get("amount") != null) existing.setAmount(new java.math.BigDecimal(data.get("amount").toString()));
            if (data.get("unit") != null) existing.setUnit((String)data.get("unit"));
            if (data.get("description") != null) existing.setDescription((String)data.get("description"));
            feeConfigMapper.updateById(existing);
            return Result.success("更新成功");
        }
        // 不存在则新增
        FeeConfig fc = new FeeConfig();
        fc.setFeeType(type);
        fc.setName((String)data.getOrDefault("name", type + "费"));
        if (data.get("amount") != null) fc.setAmount(new java.math.BigDecimal(data.get("amount").toString()));
        fc.setUnit((String)data.getOrDefault("unit", "元/月"));
        fc.setDescription((String)data.getOrDefault("description", ""));
        fc.setStatus(1);
        feeConfigMapper.insert(fc);
        return Result.success("创建成功");
    }

    @PostMapping("/payment/pay")
    public Result<String> payFee(@RequestAttribute("userId") Long userId, @RequestBody Map<String, Object> data) {
        PropertyPayment payment = new PropertyPayment();
        payment.setUserId(userId);

        String type = (String) data.get("type");
        if (type == null || type.isEmpty()) {
            return Result.fail("请指定费用类型");
        }
        payment.setType(type);

        payment.setAmount(new java.math.BigDecimal(data.get("amount").toString()));
        payment.setStatus("paid");
        String method = (String) data.getOrDefault("method", "wallet");
        payment.setPayMethod(method);
        payment.setNote((String) data.getOrDefault("note", 
            ("wallet".equals(method) ? "钱包支付" : ("alipay".equals(method) ? "支付宝支付" : "微信支付"))
        ));
        paymentMapper.insert(payment);
        return Result.success("缴费成功");
    }

    @GetMapping("/payment/my")
    public Result<List<PropertyPayment>> myPayments(@RequestAttribute("userId") Long userId) {
        return Result.success(paymentMapper.selectByUserId(userId));
    }

    @GetMapping("/payment/list")
    public Result<List<PropertyPayment>> allPayments() { return Result.success(paymentMapper.selectList(null)); }

    @PutMapping("/payment/update/{id}")
    public Result<String> updatePayment(@PathVariable Long id, @RequestBody Map<String, Object> data) {
        PropertyPayment p = paymentMapper.selectById(id);
        if (p == null) return Result.fail("缴费记录不存在");
        if (data.get("status") != null) p.setStatus((String) data.get("status"));
        if (data.get("payMethod") != null) p.setPayMethod((String) data.get("payMethod"));
        if (data.get("note") != null) p.setNote((String) data.get("note"));
        paymentMapper.updateById(p);
        return Result.success("更新成功");
    }

    @DeleteMapping("/payment/delete/{id}")
    public Result<String> deletePayment(@PathVariable Long id) { paymentMapper.deleteById(id); return Result.success("删除成功"); }

    // ============ 访客 ============
    @PostMapping("/visitor/register")
    public Result<String> registerVisitor(@RequestAttribute("userId") Long userId, @RequestBody Visitor visitor) {
        visitor.setRelatedUser(userId); visitor.setStatus(0); visitorMapper.insert(visitor); return Result.success("登记成功");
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
        return Result.success(visitorMapper.selectByRelatedUser(userId));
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
