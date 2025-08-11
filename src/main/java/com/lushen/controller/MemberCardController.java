package com.lushen.controller;

import com.lushen.common.result.Result;
import com.lushen.pojo.entity.MemberCard;
import com.lushen.service.MemberCardService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/member-card")
public class MemberCardController {

    @Autowired
    private MemberCardService memberCardService;

    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id) {
        MemberCard memberCard = memberCardService.getById(id);
        if (memberCard == null) {
            return Result.error("会员卡不存在");
        }
        return Result.success(memberCard);
    }

    @GetMapping("/member/{memberId}")
    public Result getByMemberId(@PathVariable Integer memberId) {
        MemberCard memberCard = memberCardService.getByMemberId(memberId);
        if (memberCard == null) {
            return Result.error("会员卡不存在");
        }
        return Result.success(memberCard);
    }

    @GetMapping("/no/{cardNo}")
    public Result getByCardNo(@PathVariable String cardNo) {
        MemberCard memberCard = memberCardService.getByCardNo(cardNo);
        if (memberCard == null) {
            return Result.error("会员卡不存在");
        }
        return Result.success(memberCard);
    }

    @GetMapping("/list")
    public Result getAll() {
        java.util.List memberCards = memberCardService.getAllWithMember();
        return Result.success(memberCards);
    }

    // 分页（卡号/状态/类型；会员姓名可后续扩展）
    @GetMapping("/page")
    public Result page(
            @RequestParam(required = false) String cardNo,
            @RequestParam(required = false) String memberName,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String cardType,
            @RequestParam(required = false, defaultValue = "1") Integer pageNum,
            @RequestParam(required = false, defaultValue = "10") Integer pageSize
    ) {
        return Result.success(memberCardService.page(cardNo, memberName, status, cardType, pageNum, pageSize));
    }

    @GetMapping("/status/{status}")
    public Result getByStatus(@PathVariable String status) {
        List<MemberCard> memberCards = memberCardService.getByStatus(status);
        return Result.success(memberCards);
    }

    @PostMapping("/add")
    public Result add(@RequestBody MemberCard memberCard) {
        try {
            memberCardService.add(memberCard);
            return Result.success("会员卡添加成功");
        } catch (Exception e) {
            log.error("添加会员卡失败", e);
            return Result.error("添加会员卡失败: " + e.getMessage());
        }
    }

    @PutMapping("/update")
    public Result update(@RequestBody MemberCard memberCard) {
        try {
            memberCardService.update(memberCard);
            return Result.success("会员卡更新成功");
        } catch (Exception e) {
            log.error("更新会员卡失败", e);
            return Result.error("更新会员卡失败: " + e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public Result<String> deleteById(@PathVariable Integer id) {
        try {
            memberCardService.deleteById(id);
            return Result.success("会员卡删除成功");
        } catch (Exception e) {
            log.error("删除会员卡失败", e);
            return Result.error("删除会员卡失败: " + e.getMessage());
        }
    }

    @GetMapping("/generate-no")
    public Result<String> generateCardNo() {
        String cardNo = memberCardService.generateCardNo();
        return Result.success(cardNo);
    }

    @PostMapping("/{id}/recharge")
    public Result<String> recharge(@PathVariable Integer id, @RequestParam BigDecimal amount) {
        try {
            memberCardService.recharge(id, amount);
            return Result.success("充值成功");
        } catch (Exception e) {
            log.error("充值失败", e);
            return Result.error("充值失败: " + e.getMessage());
        }
    }

    @PostMapping("/{id}/consume")
    public Result<String> consume(@PathVariable Integer id, @RequestParam BigDecimal amount) {
        try {
            memberCardService.consume(id, amount);
            return Result.success("消费成功");
        } catch (Exception e) {
            log.error("消费失败", e);
            return Result.error("消费失败: " + e.getMessage());
        }
    }

    @PutMapping("/{id}/report-loss")
    public Result<String> reportLoss(@PathVariable Integer id) {
        try {
            memberCardService.reportLoss(id);
            return Result.success("挂失成功");
        } catch (Exception e) {
            log.error("挂失失败", e);
            return Result.error("挂失失败: " + e.getMessage());
        }
    }

    @PutMapping("/{id}/unblock")
    public Result<String> unblock(@PathVariable Integer id) {
        try {
            memberCardService.unblock(id);
            return Result.success("解挂成功");
        } catch (Exception e) {
            log.error("解挂失败", e);
            return Result.error("解挂失败: " + e.getMessage());
        }
    }
} 