package mirea.practice2.Controllers;

import mirea.practice2.Models.Goods;
import mirea.practice2.Services.GoodsService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/goods")
public class ForThymeleafController {
    private final GoodsService goodsService;

    public ForThymeleafController(GoodsService goodsService) {
        this.goodsService = goodsService;
    }

    @GetMapping("/{id}")
    public String showProduct(@PathVariable int id, Model model) {
        Goods goods = goodsService.findById(id);
        if (goods == null) {
            return "redirect:/goods/all";
        }
        model.addAttribute("product", goods);
        return "product";
    }

    @GetMapping("/all")
    public String showAll(Model model){
        List<Goods> goods = goodsService.findAll();
        model.addAttribute("goodsList", goods);
        return "products";
    }

    @GetMapping("/add")
    public String addForm(Model model){
        model.addAttribute("product", new Goods());
        return "addProduct";
    }

    @PostMapping("/add")
    public String addProduct(@ModelAttribute Goods goods){
        goodsService.save(goods);
        return "redirect:/goods/all";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable int id, Model model){
        Goods goods = goodsService.findById(id);
        if(goods == null){
            return "redirect:/goods/all";
        }
        model.addAttribute("product", goods);
        return "editProduct";
    }

    @PostMapping("/edit/{id}")
    public String editProduct(@PathVariable int id, @ModelAttribute Goods goods){
        goods.setId(id); // чтобы id оставался прежним
        goodsService.save(goods);
        return "redirect:/goods/all";
    }

    @PostMapping("/delete/{id}")
    public String deleteProduct(@PathVariable int id){
        goodsService.deleteById(id);
        return "redirect:/goods/all";
    }
}
