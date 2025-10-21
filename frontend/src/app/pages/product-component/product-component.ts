import { Component, ViewChild, OnInit } from '@angular/core';
import { ProductService } from '../../services/product-service';
import { Product } from '../../model/product';
import { MatTableDataSource, MatTableModule } from '@angular/material/table';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatPaginator, MatPaginatorModule } from '@angular/material/paginator';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatSort, MatSortModule } from '@angular/material/sort';
import { RouterLink, RouterOutlet } from '@angular/router';
import { MatSnackBar } from '@angular/material/snack-bar';
import { MatDialog } from '@angular/material/dialog';
import { DecimalPipe, CommonModule } from '@angular/common';
import { switchMap } from 'rxjs';
import { ConfirmDialogComponent } from './confirm-dialog/confirm-dialog-component';

@Component({
  selector: 'app-product',
  imports: [
    MatTableModule,
    MatFormFieldModule,
    MatInputModule,
    MatPaginatorModule,
    MatButtonModule,
    MatIconModule,
    MatSortModule,
    RouterOutlet,
    RouterLink,
    DecimalPipe,
    CommonModule,
    ConfirmDialogComponent
  ],
  templateUrl: './product-component.html',
  styleUrl: './product-component.css',
})
export class ProductComponent implements OnInit {
  dataSource: MatTableDataSource<Product>;
  
  columnsDefinitions = [
    { def: 'idProduct', label: 'ID', hide: true },
    { def: 'name', label: 'Nombre', hide: false },
    { def: 'description', label: 'Descripción', hide: false },
    { def: 'price', label: 'Precio', hide: false },
    { def: 'stock', label: 'Stock', hide: false },
    { def: 'enabled', label: 'Habilitado', hide: false },
    { def: 'categoryName', label: 'Categoría', hide: false },
    { def: 'familyName', label: 'Familia', hide: false },
    { def: 'laboratoryName', label: 'Laboratorio', hide: false },
    { def: 'actions', label: 'Acciones', hide: false },
  ];

  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;

  constructor(
    private productService: ProductService,
    private _snackBar: MatSnackBar,
    private dialog: MatDialog
  ) {}

  ngOnInit(): void {
    this.productService.findAll().subscribe(data => this.createTable(data));
    this.productService.getProductChange().subscribe(data => this.createTable(data));
    this.productService.getMessageChange().subscribe(data => 
      this._snackBar.open(data, 'INFO', { 
        duration: 2000, 
        horizontalPosition: 'right', 
        verticalPosition: 'bottom'
      })
    );
  }

  createTable(data: Product[]) {
    this.dataSource = new MatTableDataSource(data);
    this.dataSource.paginator = this.paginator;
    this.dataSource.sort = this.sort;
  }

  getDisplayedColumns() {
    return this.columnsDefinitions.filter((cd) => !cd.hide).map((cd) => cd.def);
  }

  applyFilter(e: any) {
    this.dataSource.filter = e.target.value.trim();
  }

  delete(product: Product) {
    const dialogRef = this.dialog.open(ConfirmDialogComponent, {
      width: '300px',
      data: {
        title: 'Confirmar eliminación',
        message: `¿Está seguro que desea eliminar el producto "${product.name}"?`
      }
    });

    dialogRef.afterClosed().subscribe(result => {
      if (result) {
        this.productService.delete(product.idProduct)
          .pipe(switchMap(() => this.productService.findAll()))
          .subscribe(data => {
            this.productService.setProductChange(data);
            this.productService.setMessageChange('PRODUCTO ELIMINADO!');
          });
      }
    });
  }
}