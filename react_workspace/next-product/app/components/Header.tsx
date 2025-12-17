"use client";
import Link from "next/link";
import React from "react";
export default function Header() {
  return (
    <header className="bg-white shadow-sm">
      <div className="max-w-6xl mx-auto px-4 py-4 flex items-center justify-between">
        <Link href="/" className="text-2xl font-bold text-gray-800">Next Product</Link>

        <nav className="flex items-center gap-4">
          <Link href="/products" className="text-sm text-gray-600 hover:text-gray-900">쇼핑몰</Link>
          <Link href="/admin/product" className="text-sm text-gray-600 hover:text-gray-900">관리자</Link>
        </nav>
      </div>
    </header>
  );
}
