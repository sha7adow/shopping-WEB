package com.leshop.shopping.Service_recommend;
import com.leshop.shopping.Dao.recommend.entity.entity_recommend;
import com.leshop.shopping.Dao.recommend.recommend_interface;
import com.leshop.shopping.Dao.recommend.recommend;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class recommendService {

    @Autowired
    private recommend_interface recommendInterface;

    @Autowired
    private recommend recommendDao;
    List<entity_recommend> allData = new CopyOnWriteArrayList<>();
    List<entity_recommend> allData_search = new CopyOnWriteArrayList<>();

    Random random = new Random();
    // 使用线程安全的列表存储所有数据
    public List<entity_recommend> getRecommendData(int limit,String excludeId) {

        if(!allData.isEmpty()){
            allData.clear();
        }

        allData.addAll(recommendDao.getRecommendData(limit,48,excludeId));
        return allData;
    }
    public List<entity_recommend> search(String keyword,int limit) {
        if(!allData_search.isEmpty()){
            allData_search.clear();
        }
        allData_search.addAll(recommendDao.search(keyword,limit));
        return allData_search;
    }


}
