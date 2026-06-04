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
    public Result<String> createParkSpace(@RequestBody ParkSpace ps) { parkSpaceMapper.insert(ps); return Result.success("添加成功"); }

    @PutMapping("/park/update/{id}")
    public Result<String> updateParkSpace(@PathVariable Long id, @RequestBody ParkSpace ps) { ps.setId(id); parkSpaceMapper.updateById(ps); return Result.success("更新成功"); }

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

    @PutMapping("/park/approve/{id}")
    public Result<String> approvePark(@PathVariable Long id, @RequestBody Map<String, Object> data) {
        ParkApplication app = parkAppMapper.selectById(id);
        if (app == null) return Result.fail("申请不存在");
        app.setStatus((Integer) data.getOrDefault("status", 1));
        app.setReason((String) data.getOrDefault("reason", ""));
        parkAppMapper.updateById(app);
        if (app.getStatus() == 1 && app.getParkSpaceId() != null) {
            ParkSpace ps = parkSpaceMapper.selectById(app.getParkSpaceId());
            if (ps != null) { ps.setStatus(1); parkSpaceMapper.updateById(ps); }
        }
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
        ra.setStatus((Integer) data.getOrDefault("status", 1));
        ra.setHandleResult((String) data.getOrDefault("handleResult", ""));
        ra.setHandleImages((String) data.getOrDefault("handleImages", ""));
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
        c.setStatus((Integer) data.getOrDefault("status", 1));
        c.setHandleResult((String) data.getOrDefault("handleResult", ""));
        complaintMapper.updateById(c);
        return Result.success("已处理");
    }

    // ============ 缴费 ============
    @NoAuth @GetMapping("/fee/config")
    public Result<List<FeeConfig>> feeConfigs() { return Result.success(feeConfigMapper.selectActive()); }

    @PostMapping("/fee/config")
    public Result<String> createFeeConfig(@RequestBody FeeConfig fc) { feeConfigMapper.insert(fc); return Result.success("创建成功"); }

    @PutMapping("/fee/config/{id}")
    public Result<String> updateFeeConfig(@PathVariable Long id, @RequestBody FeeConfig fc) { fc.setId(id); feeConfigMapper.updateById(fc); return Result.success("更新成功"); }

    @PostMapping("/payment/pay")
    public Result<String> payFee(@RequestAttribute("userId") Long userId, @RequestBody Map<String, Object> data) {
        PropertyPayment payment = new PropertyPayment();
        payment.setUserId(userId);
        payment.setFeeConfigId(((Number) data.get("feeConfigId")).longValue());
        payment.setAmount(new java.math.BigDecimal(data.get("amount").toString()));
        payment.setStatus(1);
        payment.setPayTime(java.time.LocalDateTime.now().toString());
        paymentMapper.insert(payment);
        return Result.success("缴费成功");
    }

    @GetMapping("/payment/my")
    public Result<List<PropertyPayment>> myPayments(@RequestAttribute("userId") Long userId) {
        return Result.success(paymentMapper.selectByUserId(userId));
    }

    @GetMapping("/payment/list")
    public Result<List<PropertyPayment>> allPayments() { return Result.success(paymentMapper.selectList(null)); }

    // ============ 访客 ============
    @PostMapping("/visitor/register")
    public Result<String> registerVisitor(@RequestAttribute("userId") Long userId, @RequestBody Visitor visitor) {
        visitor.setUserId(userId); visitor.setStatus(0); visitorMapper.insert(visitor); return Result.success("登记成功");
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
}
