package mirea.practice2.Controllers;

import mirea.practice2.Models.Goods;
import mirea.practice2.Services.GoodsService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("goodsButFS")
public class ForThymeleafController {
    private final GoodsService goodsService;

    public ForThymeleafController(GoodsService goodsService) {
        this.goodsService = goodsService;
    }

    @GetMapping("/{id}")
    public String showProduct(@PathVariable int id, Model model) {

        Goods goods = goodsService.findById(id);
        System.out.println(id);
        if (goods == null) {
            return "redirect:/product";
        }

        model.addAttribute("product", goods);
        return "product";
    }
}
