# Implementación del Modelo Product - FRONTEND

## Descripción
Este documento describe la implementación completa del CRUD para el modelo **Product** en el frontend de la aplicación Angular 20 para la gestión de consultorio médico.

## Características Implementadas

### 1. Modelos Creados
- **Product**: Modelo principal con validaciones
- **Category**: Modelo para categorías de productos  
- **Family**: Modelo para familias de productos
- **Laboratory**: Modelo para laboratorios

### 2. Servicios HTTP
- **ProductService**: CRUD completo con Subject para comunicación entre componentes
- **CategoryService**: Servicio para obtener categorías
- **FamilyService**: Servicio para obtener familias  
- **LaboratoryService**: Servicio para obtener laboratorios

### 3. Componentes Desarrollados

#### ProductComponent
- Lista de productos con tabla Material
- Búsqueda y filtrado
- Paginación y ordenamiento
- Botones de acción (editar/eliminar)
- Modal de confirmación para eliminar

#### ProductEditComponent  
- Formulario reactivo con validaciones
- Listas desplegables para Category, Family, Laboratory
- Modo crear/editar
- Validaciones del lado del cliente
- Mensajes de error personalizados

#### ConfirmDialogComponent
- Modal de confirmación para eliminación
- Diseño consistente con Material Design

### 4. Validaciones Implementadas

**Frontend (Formulario Reactivo):**
- **name**: Requerido, mínimo 3 caracteres, máximo 100
- **description**: Requerido, mínimo 5 caracteres, máximo 500  
- **price**: Requerido, valor mínimo 0.01
- **stock**: Requerido, valor mínimo 0, solo números enteros
- **idCategory**: Requerido
- **idFamily**: Requerido
- **idLaboratory**: Requerido

### 5. Funcionalidades Adicionales

#### Listas Desplegables
- Las categorías, familias y laboratorios se cargan desde el backend
- Selección obligatoria en el formulario de producto

#### Modal de Confirmación
- Confirma antes de eliminar un producto
- Muestra el nombre del producto a eliminar
- Opciones Cancelar/Eliminar

#### Navegación
- Rutas configuradas para CRUD completo
- Integración con el menú lateral (sidenav)
- Icono de inventario para productos

### 6. Estructura de Archivos

```
src/app/
├── model/
│   ├── product.ts
│   ├── category.ts  
│   ├── family.ts
│   └── laboratory.ts
├── services/
│   ├── product-service.ts
│   ├── category-service.ts
│   ├── family-service.ts
│   └── laboratory-service.ts
└── pages/
    └── product-component/
        ├── product-component.ts
        ├── product-component.html
        ├── product-component.css
        ├── confirm-dialog/
        │   ├── confirm-dialog-component.ts
        │   ├── confirm-dialog-component.html
        │   └── confirm-dialog-component.css
        └── product-edit-component/
            ├── product-edit-component.ts
            ├── product-edit-component.html
            └── product-edit-component.css
```

### 7. Rutas Configuradas

```typescript
{ 
  path: 'pages/product', 
  component: ProductComponent,
  children: [
    { path: 'new', component: ProductEditComponent },
    { path: 'edit/:id', component: ProductEditComponent }
  ]
}
```

### 8. Endpoints del Backend (Esperados)

- `GET /products` - Listar todos los productos
- `GET /products/{id}` - Obtener producto por ID
- `POST /products` - Crear nuevo producto  
- `PUT /products/{id}` - Actualizar producto
- `DELETE /products/{id}` - Eliminar producto
- `GET /categories` - Listar categorías
- `GET /families` - Listar familias
- `GET /laboratories` - Listar laboratorios

### 9. Tecnologías Utilizadas
- **Angular 20**
- **Angular Material** para componentes UI
- **RxJS** para programación reactiva
- **TypeScript** para tipado fuerte
- **Formularios Reactivos** para validaciones

### 10. Próximos Pasos
1. Completar la implementación del backend con API REST nivel 2 Richardson
2. Probar la integración frontend-backend
3. Implementar tests unitarios
4. Documentar las APIs del backend

## Comandos para Ejecutar

```bash
# Instalar dependencias
npm install

# Ejecutar en modo desarrollo  
ng serve

# Compilar para producción
ng build

# Ejecutar tests
ng test
```

## Autor
Implementación completada según especificaciones de la evaluación T2.