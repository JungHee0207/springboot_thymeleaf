"use client";
import ProductForm from "@/app/components/ProductForm";

export default function NewProduct() {
    console.log('111111');
  const handleSubmit = async (data: any) => {
    console.log('22222');
    const res = await fetch("/api/product", {
      method: "POST",
      body: JSON.stringify(data),
    });
console.log('33333');
    if (res.ok) {
      alert("등록 성공!");
      window.location.href = "/admin/product";
    }
  };

  return (
    <div className="p-10">
      <h2 className="text-2xl mb-5">상품 등록1</h2>
      <ProductForm onSubmit={handleSubmit} />
    </div>
  );
}
