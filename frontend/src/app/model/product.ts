export class Product {
    idProduct: number;
    name: string;
    description: string;
    price: number;
    stock: number;
    enabled: boolean;
    idCategory: number;
    idFamily: number;
    idLaboratory: number;
    
    // Para mostrar en la interfaz
    categoryName?: string;
    familyName?: string;
    laboratoryName?: string;
}