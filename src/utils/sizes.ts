import { Product } from '../types';
import { getDefaultSizesByCategory } from '../data/initialData';

export const parseSizesInput = (raw: string): string[] => {
  return Array.from(
    new Set(
      raw
        .split(',')
        .map((s) => s.trim())
        .filter((s) => s.length > 0)
    )
  );
};

export const getProductSizes = (product: Pick<Product, 'tallas' | 'id_categoria'>): string[] => {
  if (product.tallas && product.tallas.length > 0) {
    return product.tallas;
  }
  return getDefaultSizesByCategory(product.id_categoria);
};
