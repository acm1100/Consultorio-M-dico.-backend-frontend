package com.health.service.implementation;

import com.health.model.Product;
import com.health.repository.IGenericRepository;
import com.health.repository.IProductRepository;
import com.health.service.IProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService extends GenericService<Product, Integer> implements IProductService {
    
    private final IProductRepository repository;
    
    @Override
    protected IGenericRepository<Product, Integer> getRepo() {
        return repository;
    }

    @Override
    public List<Product> findByCategoryId(Integer categoryId) throws Exception {
        return repository.findByCategoryIdCategory(categoryId);
    }

    @Override
    public List<Product> findByFamilyId(Integer familyId) throws Exception {
        return repository.findByFamilyIdFamily(familyId);
    }

    @Override
    public List<Product> findByLaboratoryId(Integer laboratoryId) throws Exception {
        return repository.findByLaboratoryIdLaboratory(laboratoryId);
    }

    @Override
    public List<Product> findByExpired(boolean expired) throws Exception {
        return repository.findByExpired(expired);
    }
}