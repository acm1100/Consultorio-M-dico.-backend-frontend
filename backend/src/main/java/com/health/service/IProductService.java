package com.health.service;

import com.health.model.Product;
import java.util.List;

public interface IProductService extends IGenericService<Product, Integer> {
    List<Product> findByCategoryId(Integer categoryId) throws Exception;
    List<Product> findByFamilyId(Integer familyId) throws Exception;
    List<Product> findByLaboratoryId(Integer laboratoryId) throws Exception;
    List<Product> findByExpired(boolean expired) throws Exception;
}