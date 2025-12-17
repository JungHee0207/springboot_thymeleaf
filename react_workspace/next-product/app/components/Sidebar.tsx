"use client";
import Link from "next/link";
import React from "react";
export default function Sidebar() {
  return (
    <aside className="w-64 bg-white border-r">
      <div className="p-4">
        <nav className="flex flex-col gap-2">
          <Link href="/" className="px-3 py-2 rounded hover:bg-gray-50">홈</Link>
          <Link href="/products" className="px-3 py-2 rounded hover:bg-gray-50">상품</Link>
          <Link href="/admin/product" className="px-3 py-2 rounded hover:bg-gray-50">관리자 - 상품</Link>
        </nav>
      </div>
    </aside>
  );
}
