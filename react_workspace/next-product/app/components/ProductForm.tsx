"use client";
import { useState, useEffect } from "react";

export default function ProductForm({ product, onSubmit }: any) {
  const [form, setForm] = useState<any>(product || {});
  const [submitting, setSubmitting] = useState(false);

  // product prop may arrive after mount (edit page fetches it). Keep form in sync when product changes.
  useEffect(() => {
    if (product) setForm(product);
  }, [product]);

  const handleChange = (e: any) => {
    const { name, value, type } = e.target;
    let v: any = value;
    if (type === "number") {
      v = value === "" ? "" : Number(value);
    }
    setForm({ ...form, [name]: v });
  };

  const handleSubmit = async () => {
    setSubmitting(true);
    try {
      await onSubmit(form);
    } finally {
      setSubmitting(false);
    }
  };

  return (
    <div className="p-6 bg-white rounded shadow-md w-full max-w-2xl mx-auto">
      <h2 className="text-2xl font-semibold mb-6">
        {product ? "상품 수정" : "상품 등록"}
      </h2>

      <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
        <div className="flex flex-col">
          <label className="text-sm text-gray-600 mb-1">상품명</label>
          <input name="name" value={form.name || ""} onChange={handleChange} placeholder="상품명" className="border p-2 rounded" />
        </div>

        <div className="flex flex-col">
          <label className="text-sm text-gray-600 mb-1">가격 (원)</label>
          <input name="price" type="number" value={form.price ?? ""} onChange={handleChange} placeholder="가격" className="border p-2 rounded" />
        </div>

        <div className="flex flex-col">
          <label className="text-sm text-gray-600 mb-1">재고</label>
          <input name="stock" type="number" value={form.stock ?? ""} onChange={handleChange} placeholder="재고" className="border p-2 rounded" />
        </div>

        <div className="flex flex-col">
          <label className="text-sm text-gray-600 mb-1">카테고리</label>
          <input name="category" value={form.category || ""} onChange={handleChange} placeholder="카테고리" className="border p-2 rounded" />
        </div>

        <div className="md:col-span-2 flex flex-col">
          <label className="text-sm text-gray-600 mb-1">이미지 URL</label>
          <input name="image_url" value={form.image_url || ""} onChange={handleChange} placeholder="이미지 URL" className="border p-2 rounded" />
        </div>

        <div className="md:col-span-2 flex flex-col">
          <label className="text-sm text-gray-600 mb-1">설명</label>
          <textarea name="description" value={form.description || ""} onChange={handleChange} placeholder="설명" className="border p-2 rounded h-32" />
        </div>
      </div>

      <div className="mt-6 flex gap-3">
        <button onClick={handleSubmit} disabled={submitting} className="flex-1 bg-blue-600 text-white p-3 rounded hover:bg-blue-700 disabled:opacity-60">
          {submitting ? "저장 중..." : "저장하기"}
        </button>

        <button onClick={() => window.history.back()} type="button" className="px-4 py-3 border rounded">
          취소
        </button>
      </div>
    </div>
  );
}
