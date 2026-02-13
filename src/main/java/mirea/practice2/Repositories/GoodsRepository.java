package mirea.practice2.Repositories;

import mirea.practice2.Models.Goods;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface GoodsRepository extends JpaRepository<Goods, Integer> {
}

