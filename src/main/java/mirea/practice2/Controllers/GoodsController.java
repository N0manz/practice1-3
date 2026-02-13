package mirea.practice2.Controllers;

import mirea.practice2.Models.Goods;
import mirea.practice2.Services.GoodsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/goods")
public class GoodsController {

    private final GoodsService goodsService;

    public GoodsController(GoodsService goodsService){
        this.goodsService = goodsService;
    }

    @GetMapping("/all")
    public List<Goods> getAllGoods(){
        return goodsService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Goods> getGoodById(@PathVariable int id){
        Goods goods = goodsService.findById(id);

        if(goods == null){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(goods);
    }

    @PostMapping("/save")
    public ResponseEntity<Goods> createGoods(@RequestBody Goods goods){
        Goods savedGoods = goodsService.save(goods.getName(), goods.getPrice());
        return ResponseEntity.ok(savedGoods);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Goods> updateGoods(
            @PathVariable int id,
            @RequestBody Goods goods){

        Goods updated = goodsService.updateById(id, goods.getName(), goods.getPrice());

        if(updated == null){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGoods(@PathVariable int id){
        goodsService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
