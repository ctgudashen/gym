package com.lushen.controller;

import com.lushen.common.result.Result;
import com.lushen.pojo.entity.Coach;
import com.lushen.service.CoachService;
import com.lushen.pojo.vo.CoachListVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/coach")
public class CoachController {

    @Autowired
    private CoachService coachService;

    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id) {
        Coach coach = coachService.getById(id);
        if (coach == null) {
            return Result.error("教练不存在");
        }
        return Result.success(coach);
    }

    @GetMapping("/user/{userId}")
    public Result getByUserId(@PathVariable Integer userId) {
        Coach coach = coachService.getByUserId(userId);
        if (coach == null) {
            return Result.error("教练不存在");
        }
        return Result.success(coach);
    }

    @GetMapping("/no/{coachNo}")
    public Result getByCoachNo(@PathVariable String coachNo) {
        Coach coach = coachService.getByCoachNo(coachNo);
        if (coach == null) {
            return Result.error("教练不存在");
        }
        return Result.success(coach);
    }

    /**
     * 查询全部教练信息
     *
     * @return
     */
    @GetMapping("/list")
    public Result getAll() {
        List<CoachListVo> coaches = coachService.getAllWithUser();
        return Result.success(coaches);
    }

    /**
     * 查看对应状态的教练
     *
     * @param status
     * @return
     */
    @GetMapping("/status/{status}")
    public Result getByStatus(@PathVariable String status) {
        List<Coach> coaches = coachService.getByStatus(status);
        if (coaches.isEmpty()) {
            return Result.success("当前无教练");
        }

        return Result.success(coaches);
    }

    /**
     * 添加教练
     * @param coach
     * @return
     */
    @PostMapping("/add")
    public Result add(@RequestBody Coach coach) {
        try {
            coachService.add(coach);
            return Result.success("教练添加成功");
        } catch (Exception e) {
            log.error("添加教练失败", e);
            return Result.error("添加教练失败: " + e.getMessage());
        }
    }

    /**
     * 更新教练信息
     * @param coach
     * @return
     */
    // TODO sql需重写值CoachMapper.xml中,使用<if>判断传递进来的字段是否为空
    // TODO 未使用apifox测试
    @PutMapping("/update")
        public Result update(@RequestBody Coach coach) {
        try {
            coachService.update(coach);
            return Result.success("教练更新成功");  
        } catch (Exception e) {
            log.error("更新教练失败", e);
            return Result.error("更新教练失败: " + e.getMessage());
        }
    }

    /**
     * 通过id删除教练
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public Result deleteById(@PathVariable Integer id) {
        try {
            coachService.deleteById(id);
            return Result.success("教练删除成功");
        } catch (Exception e) {
            log.error("删除教练失败", e);
            return Result.error("删除教练失败: " + e.getMessage());
        }
    }

}