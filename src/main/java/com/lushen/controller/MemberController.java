package com.lushen.controller;

import com.lushen.common.result.Result;
import com.lushen.pojo.entity.Member;
import com.lushen.pojo.dto.MemberDto;
import com.lushen.service.MemberService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/member")
public class MemberController {
    
    @Autowired
    private MemberService memberService;
    
    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id) {
        Member member = memberService.getById(id);
        if (member == null) {
            return Result.error("会员不存在");
        }
        return Result.success(member);
    }
    
    @GetMapping("/user/{userId}")
    public Result getByUserId(@PathVariable Integer userId) {
        Member member = memberService.getByUserId(userId);
        if (member == null) {
            return Result.error("会员不存在");
        }
        return Result.success(member);
    }
    
    @GetMapping("/no/{memberNo}")
    public Result getByMemberNo(@PathVariable String memberNo) {
        Member member = memberService.getByMemberNo(memberNo);
        if (member == null) {
            return Result.error("会员不存在");
        }
        return Result.success(member);
    }
    
    @GetMapping("/list")
    public Result getAll() {
        // 返回所有会员，以便在下拉列表中选择
        java.util.List<com.lushen.pojo.vo.MemberListVo> members = memberService.getAllWithUser();
        return Result.success(members);
    }
    
    @GetMapping("/status/{status}")
    public Result getByStatus(@PathVariable String status) {
        List<Member> members = memberService.getByStatus(status);
        return Result.success(members);
    }
    
    @PostMapping("/add")
    public Result add(@RequestBody MemberDto member) {
        try {
            // 使用 DTO 以兼容 name/phone 等前端字段
            memberService.addByDto(member);
            return Result.success("会员添加成功");
        } catch (Exception e) {
            log.error("添加会员失败", e);
            return Result.error("添加会员失败: " + e.getMessage());
        }
    }
    
    @PutMapping("/update")
    public Result update(@RequestBody MemberDto member) {
        try {
            memberService.updateByDto(member);
            return Result.success("会员更新成功");
        } catch (Exception e) {
            log.error("更新会员失败", e);
            return Result.error("更新会员失败: " + e.getMessage());
        }
    }

    // 详情接口（可供前端详情页使用）
    @GetMapping("/detail/{id}")
    public Result getDetailById(@PathVariable Integer id) {
        com.lushen.pojo.vo.MemberDetailVo detail = memberService.getDetailById(id);
        if (detail == null) {
            return Result.error("会员不存在");
        }
        return Result.success(detail);
    }

    @GetMapping("/page")
    public Result page(
            @RequestParam(required = false) String memberNo,
            @RequestParam(required = false) String memberLevel,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String phone,
            @RequestParam(required = false) String joinStart,
            @RequestParam(required = false) String joinEnd,
            @RequestParam(required = false) String expireStart,
            @RequestParam(required = false) String expireEnd,
            @RequestParam(required = false, defaultValue = "1") Integer pageNum,
            @RequestParam(required = false, defaultValue = "10") Integer pageSize
    ) {
        return Result.success(
                memberService.getPage(
                        memberNo, memberLevel, status,
                        name, phone, joinStart, joinEnd, expireStart, expireEnd,
                        pageNum, pageSize
                )
        );
    }
    
    @DeleteMapping("/{id}")
    public Result deleteById(@PathVariable Integer id) {
        try {
            memberService.deleteById(id);
            return Result.success("会员删除成功");
        } catch (Exception e) {
            log.error("删除会员失败", e);
            return Result.error("删除会员失败: " + e.getMessage());
        }
    }
    
    @GetMapping("/generate-no")
    public Result generateMemberNo() {
        String memberNo = memberService.generateMemberNo();
        return Result.success(memberNo);
    }
} 