package com.app.rcg.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.app.rcg.model.CartItem;

@Repository
public interface CartItemRepository extends  JpaRepository<CartItem, Long> {

}
