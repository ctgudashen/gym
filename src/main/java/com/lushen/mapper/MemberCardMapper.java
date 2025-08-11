package com.lushen.mapper;

import com.lushen.pojo.entity.MemberCard;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface MemberCardMapper {

    @Select("SELECT * FROM member_cards WHERE id = #{id}")
    MemberCard getById(Integer id);

    @Select("SELECT * FROM member_cards WHERE member_id = #{memberId}")
    MemberCard getByMemberId(Integer memberId);

    @Select("SELECT * FROM member_cards WHERE card_no = #{cardNo}")
    MemberCard getByCardNo(String cardNo);

    @Select("SELECT * FROM member_cards")
    List<MemberCard> getAll();

    @Select("SELECT * FROM member_cards WHERE status = #{status}")
    List<MemberCard> getByStatus(String status);

    @Insert("INSERT INTO member_cards(member_id, card_no, card_type, balance, issue_date, expire_date, status) VALUES(#{memberId}, #{cardNo}, #{cardType}, #{balance}, #{issueDate}, #{expireDate}, #{status})")
    int insert(MemberCard memberCard);

    @Update("UPDATE member_cards SET card_type = #{cardType}, balance = #{balance}, issue_date = #{issueDate}, expire_date = #{expireDate}, status = #{status} WHERE id = #{id}")
    int update(MemberCard memberCard);

    @Delete("DELETE FROM member_cards WHERE id = #{id}")
    int deleteById(Integer id);

    // 分页与条件（卡号/状态/类型；支持按会员姓名模糊需连表，放到XML更合适——此处先简单条件）
    @Select("SELECT mc.id, mc.member_id AS memberId, u.real_name AS memberName, m.member_no AS memberNo, mc.card_no AS cardNo, mc.card_type AS cardType, mc.balance, mc.points, DATE_FORMAT(mc.issue_date, '%Y-%m-%d') AS issueDate, DATE_FORMAT(mc.expire_date, '%Y-%m-%d') AS expireDate, mc.status FROM member_cards mc LEFT JOIN members m ON mc.member_id = m.id LEFT JOIN users u ON m.user_id = u.id WHERE (#{cardNo} IS NULL OR mc.card_no = #{cardNo}) AND (#{status} IS NULL OR mc.status = #{status}) AND (#{cardType} IS NULL OR mc.card_type = #{cardType}) ORDER BY mc.id DESC LIMIT #{offset}, #{pageSize}")
    java.util.List<com.lushen.pojo.vo.MemberCardListVo> page(@Param("cardNo") String cardNo,
                                                             @Param("status") String status,
                                                             @Param("cardType") String cardType,
                                                             @Param("offset") int offset,
                                                             @Param("pageSize") int pageSize);

    @Select("SELECT COUNT(1) FROM member_cards mc LEFT JOIN members m ON mc.member_id = m.id LEFT JOIN users u ON m.user_id = u.id WHERE (#{cardNo} IS NULL OR mc.card_no = #{cardNo}) AND (#{status} IS NULL OR mc.status = #{status}) AND (#{cardType} IS NULL OR mc.card_type = #{cardType})")
    long count(@Param("cardNo") String cardNo,
               @Param("status") String status,
               @Param("cardType") String cardType);

    // 列表连表返回会员姓名与会员号
    @Select("SELECT mc.id, mc.member_id AS memberId, u.real_name AS memberName, m.member_no AS memberNo, mc.card_no AS cardNo, mc.card_type AS cardType, mc.balance AS balance, mc.points AS points, DATE_FORMAT(mc.issue_date, '%Y-%m-%d') AS issueDate, DATE_FORMAT(mc.expire_date, '%Y-%m-%d') AS expireDate, mc.status AS status FROM member_cards mc LEFT JOIN members m ON mc.member_id = m.id LEFT JOIN users u ON m.user_id = u.id")
    java.util.List<com.lushen.pojo.vo.MemberCardListVo> getAllWithMember();
} 