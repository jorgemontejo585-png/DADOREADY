import test from 'node:test';
import assert from 'node:assert/strict';
import { parseSizesInput, getProductSizes } from '../src/utils/sizes';
import { getDefaultSizesByCategory, INITIAL_PRODUCTS } from '../src/data/initialData';

test('getDefaultSizesByCategory returns expected sizes per category', () => {
  assert.deepEqual(getDefaultSizesByCategory(1), ['S', 'M', 'L', 'XL']);
  assert.deepEqual(getDefaultSizesByCategory(2), ['S', 'M', 'L', 'XL']);
  assert.deepEqual(getDefaultSizesByCategory(3), ['28', '30', '32', '34']);
  assert.deepEqual(getDefaultSizesByCategory(4), ['Única']);
});

test('parseSizesInput trims whitespace and removes empties/duplicates', () => {
  assert.deepEqual(parseSizesInput(' S, M , L, M, '), ['S', 'M', 'L']);
  assert.deepEqual(parseSizesInput('28,30, 32, 34'), ['28', '30', '32', '34']);
});

test('getProductSizes prefers explicit tallas and falls back by category', () => {
  assert.deepEqual(getProductSizes({ id_categoria: 1, tallas: ['M', 'L'] }), ['M', 'L']);
  assert.deepEqual(getProductSizes({ id_categoria: 3, tallas: [] }), ['28', '30', '32', '34']);
  assert.deepEqual(getProductSizes({ id_categoria: 4 }), ['Única']);
});

test('every initial product includes at least one size', () => {
  for (const product of INITIAL_PRODUCTS) {
    assert.ok(Array.isArray(product.tallas) && product.tallas.length > 0, `${product.nombre} should have tallas`);
  }
});
