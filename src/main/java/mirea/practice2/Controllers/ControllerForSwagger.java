package mirea.practice2.Controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import mirea.practice2.Models.Goods;
import mirea.practice2.Services.GoodsService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/goods")
@Tag(name = "Goods API", description = "CRUD операции для товаров")
public class ControllerForSwagger {

    private final GoodsService goodsService;

    public ControllerForSwagger(GoodsService goodsService) {
        this.goodsService = goodsService;
    }

    @GetMapping
    @Operation(summary = "Получить все товары")
    public List<Goods> getAll() {
        return goodsService.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить товар по ID")
    public Goods getById(@PathVariable int id) {
        return goodsService.findById(id);
    }

    @PostMapping
    @Operation(summary = "Создать новый товар")
    public Goods create(@RequestBody Goods goods) {
        return goodsService.save(goods);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить товар")
    public Goods update(@PathVariable int id, @RequestBody Goods goods) {
        goods.setId(id);
        return goodsService.save(goods);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить товар")
    public void delete(@PathVariable int id) {
        goodsService.deleteById(id);
    }
}