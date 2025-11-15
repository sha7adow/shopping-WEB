package com.leshop.shopping.Controller_recommend;
import com.leshop.shopping.Dao.recommend.entity.entity_recommend;
import com.leshop.shopping.Service_recommend.recommendService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Random;


@RestController
@RequestMapping("/home")
public class Controller_recommend {

        @Autowired
        private recommendService service_recommend;
    @GetMapping("/recommend")
    public List<entity_recommend> recommend(@RequestParam("page") int page){
        List<entity_recommend> a = service_recommend.getRecommendData(page,"-1");
        return a;
    }
    @GetMapping("/search")
    public List<entity_recommend> search(@RequestParam("word") String keyword,@RequestParam("page") int page){
        System.out.println(keyword);
        List<entity_recommend> a = service_recommend.search(keyword,page);
        return a;
    }




}
