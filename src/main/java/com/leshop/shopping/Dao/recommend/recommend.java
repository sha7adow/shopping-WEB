package com.leshop.shopping.Dao.recommend;

import com.leshop.shopping.Dao.recommend.entity.entity_recommend;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class recommend {
    @Autowired
    recommend_interface recommend_interface;
    List<entity_recommend> all_data = new ArrayList<>();
    List<entity_recommend> search_data = new ArrayList<>();
    public List<entity_recommend> getRecommendData(int limit, int offset,String excludeId)
    {
        if(all_data.isEmpty()){
            all_data.addAll(recommend_interface.findRandomWithExclude(480,0,"id","-1"));
        }

        return new ArrayList<>(all_data.subList(limit * 48, limit * 48 + offset));
    }
    public List<entity_recommend> search(String keyword,int limit)
    {
        if(!search_data.isEmpty()){
            search_data.clear();
        }
        search_data.addAll(recommend_interface.search(keyword));
//        if(search_data.size() < (limit-1) * 48){
//            return new ArrayList<entity_recommend>();
//        } else if (search_data.size() >= (limit-1) * 48 && search_data.size() <limit * 48) {
//            return new ArrayList<>(search_data.subList((limit-1) * 48, search_data.size()));
//
//        }
        return new ArrayList<>(search_data.subList((limit-1) * 48, limit * 48));
    }
}
