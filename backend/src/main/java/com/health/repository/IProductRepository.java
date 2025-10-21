package com.health.repository;

import com.health.model.Product;
import java.util.List;

public interface IProductRepository extends IGenericRepository<Product, Integer> {
    List<Product> findByCategoryIdCategory(Integer categoryId);
    List<Product> findByFamilyIdFamily(Integer familyId);
    List<Product> findByLaboratoryIdLaboratory(Integer laboratoryId);
    List<Product> findByExpired(boolean expired);
}