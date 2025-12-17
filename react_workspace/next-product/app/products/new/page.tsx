"use client";
import ProductForm from "@/app/components/ProductForm";

export default function NewProductPage() {
  
  const handleCreate = async (form: any) => {
    await fetch("/api/product", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(form),
    });
console.log('>>>3333')
    alert("상품 등록 완료!");
    window.location.href = "/products";
  };

  return <ProductForm onSubmit={handleCreate} />;
}
