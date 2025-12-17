import React from "react";
import Header from "../components/Header";
import Link from "next/link";

export default function AdminLayout({ children }: { children: React.ReactNode }) {
	return (
		<div className="min-h-screen bg-gray-50">
			<Header />

			{/* admin subnav */}
			<div className="bg-gray-100 border-b">
				<div className="max-w-6xl mx-auto px-4 py-3 flex items-center gap-4">
					<Link href="/admin/product" className="text-sm font-medium text-gray-700 hover:text-gray-900">상품 관리</Link>
					<Link href="/admin/product/new" className="text-sm text-green-600 hover:underline">상품 등록</Link>
				</div>
			</div>

			<main className="max-w-6xl mx-auto px-4 py-8">
				<div className="bg-white rounded-lg shadow-sm p-6">{children}</div>
			</main>
		</div>
	);
}
