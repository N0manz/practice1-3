package mirea.practice2.Services;

import mirea.practice2.Models.Goods;
import mirea.practice2.Repositories.GoodsRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GoodsService {

    private final GoodsRepository goodsRepository;

    public GoodsService(GoodsRepository goodsRepository){
        this.goodsRepository = goodsRepository;
    }

    public List<Goods> findAll(){
        return goodsRepository.findAll();
    }

    public Goods findById(int id){
        return goodsRepository.findById(id).orElse(null);
    }

    public Goods save(String name, int price){
        Goods goods = new Goods();
        goods.setName(name);
        goods.setPrice(price);
        return goodsRepository.save(goods);
    }

    public Goods updateById(int id, String name, int price){
        Optional<Goods> optionalGoods = goodsRepository.findById(id);

        if(optionalGoods.isPresent()){
            Goods goods = optionalGoods.get();
            goods.setName(name);
            goods.setPrice(price);
            return goodsRepository.save(goods);
        }

        return null;
    }

    public void deleteById(int id){
        goodsRepository.deleteById(id);
    }
}
