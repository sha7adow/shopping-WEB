package com.leshop.shopping.Dao.recommend;


import com.leshop.shopping.Dao.recommend.entity.entity_recommend;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface recommend_interface {

    @Select("SELECT *,MATCH(shop) AGAINST(#{keyword} IN NATURAL LANGUAGE MODE) AS score  FROM unit  ORDER BY score desc")
    List<entity_recommend> search(@Param("keyword") String keyword);


    @Select("SELECT * FROM unit WHERE ${excludeColumn} != #{excludeValue} ORDER BY RAND() LIMIT #{limit} OFFSET #{offset}")
    List<entity_recommend> findRandomWithExclude(@Param("limit") int limit, @Param("offset") int offset, @Param("excludeColumn") String excludeColumn, @Param("excludeValue") String excludeValue);
}
