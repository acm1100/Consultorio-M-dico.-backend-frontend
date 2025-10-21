import { Component, OnInit } from '@angular/core';
import { FormControl, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { Router, ActivatedRoute } from '@angular/router';
import { MatSnackBar } from '@angular/material/snack-bar';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatButtonModule } from '@angular/material/button';
import { MatSelectModule } from '@angular/material/select';
import { MatCheckboxModule } from '@angular/material/checkbox';
import { MatCardModule } from '@angular/material/card';
import { MatIconModule } from '@angular/material/icon';
import { CommonModule } from '@angular/common';
import { switchMap, forkJoin } from 'rxjs';

import { ProductService } from '../../../services/product-service';
import { CategoryService } from '../../../services/category-service';
import { FamilyService } from '../../../services/family-service';
import { LaboratoryService } from '../../../services/laboratory-service';
import { Product } from '../../../model/product';
import { Category } from '../../../model/category';
import { Family } from '../../../model/family';
import { Laboratory } from '../../../model/laboratory';

@Component({
  selector: 'app-product-edit',
  imports: [
    ReactiveFormsModule,
    MatFormFieldModule,
    MatInputModule,
    MatButtonModule,
    MatSelectModule,
    MatCheckboxModule,
    MatCardModule,
    MatIconModule,
    CommonModule
  ],
  templateUrl: './product-edit-component.html',
  styleUrl: './product-edit-component.css',
})
export class ProductEditComponent implements OnInit {

  id: number = 0;
  isEdit: boolean = false;
  form: FormGroup;
  categories: Category[] = [];
  families: Family[] = [];
  laboratories: Laboratory[] = [];

  constructor(
    private productService: ProductService,
    private categoryService: CategoryService,
    private familyService: FamilyService,
    private laboratoryService: LaboratoryService,
    private router: Router,
    private route: ActivatedRoute,
    private _snackBar: MatSnackBar
  ) {}

  ngOnInit(): void {
    this.form = new FormGroup({
      idProduct: new FormControl(0),
      name: new FormControl('', [Validators.required, Validators.minLength(3), Validators.maxLength(100)]),
      description: new FormControl('', [Validators.required, Validators.minLength(5), Validators.maxLength(500)]),
      price: new FormControl('', [Validators.required, Validators.min(0.01)]),
      stock: new FormControl('', [Validators.required, Validators.min(0), Validators.pattern('^[0-9]+$')]),
      enabled: new FormControl(true),
      idCategory: new FormControl('', [Validators.required]),
      idFamily: new FormControl('', [Validators.required]),
      idLaboratory: new FormControl('', [Validators.required])
    });

    this.route.params.subscribe(data => {
      this.id = data['id'];
      this.isEdit = data['id'] != null;
      this.initForm();
    });

    this.loadSelectData();
  }

  loadSelectData(): void {
    forkJoin({
      categories: this.categoryService.findAll(),
      families: this.familyService.findAll(),
      laboratories: this.laboratoryService.findAll()
    }).subscribe(result => {
      this.categories = result.categories;
      this.families = result.families;
      this.laboratories = result.laboratories;
    });
  }

  initForm(): void {
    if (this.isEdit) {
      this.productService.findById(this.id).subscribe(data => {
        this.form.setValue({
          idProduct: data.idProduct,
          name: data.name,
          description: data.description,
          price: data.price,
          stock: data.stock,
          enabled: data.enabled,
          idCategory: data.idCategory,
          idFamily: data.idFamily,
          idLaboratory: data.idLaboratory
        });
      });
    }
  }

  operate(): void {
    if (this.form.invalid) {
      this.markFormGroupTouched();
      return;
    }

    const product: Product = new Product();
    product.idProduct = this.form.value['idProduct'];
    product.name = this.form.value['name'];
    product.description = this.form.value['description'];
    product.price = this.form.value['price'];
    product.stock = this.form.value['stock'];
    product.enabled = this.form.value['enabled'];
    product.idCategory = this.form.value['idCategory'];
    product.idFamily = this.form.value['idFamily'];
    product.idLaboratory = this.form.value['idLaboratory'];

    if (this.isEdit) {
      this.productService.update(this.id, product)
        .pipe(switchMap(() => this.productService.findAll()))
        .subscribe(data => {
          this.productService.setProductChange(data);
          this.productService.setMessageChange('PRODUCTO ACTUALIZADO!');
        });
    } else {
      this.productService.save(product)
        .pipe(switchMap(() => this.productService.findAll()))
        .subscribe(data => {
          this.productService.setProductChange(data);
          this.productService.setMessageChange('PRODUCTO CREADO!');
        });
    }
    this.router.navigate(['/pages/product']);
  }

  private markFormGroupTouched(): void {
    Object.keys(this.form.controls).forEach(key => {
      const control = this.form.get(key);
      control?.markAsTouched();
    });
  }

  getErrorMessage(fieldName: string): string {
    const control = this.form.get(fieldName);
    if (control?.hasError('required')) {
      return 'Este campo es obligatorio';
    }
    if (control?.hasError('minlength')) {
      return `Mínimo ${control.errors?.['minlength'].requiredLength} caracteres`;
    }
    if (control?.hasError('maxlength')) {
      return `Máximo ${control.errors?.['maxlength'].requiredLength} caracteres`;
    }
    if (control?.hasError('min')) {
      return `El valor mínimo es ${control.errors?.['min'].min}`;
    }
    if (control?.hasError('pattern')) {
      return 'Solo se permiten números enteros';
    }
    return '';
  }

  cancel(): void {
    this.router.navigate(['/pages/product']);
  }
}