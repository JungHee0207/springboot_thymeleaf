"use client";
import { useEffect, useState } from "react";
import Link from "next/link";

export default function ProductListPage() {
  const [list, setList] = useState([]);

  useEffect(() => {
    
    fetch("/api/product")
      .then((res) => res.json())
      .then(setList);
  }, []);

  return (
    <div>
      <h2 className="text-2xl font-bold mb-4">상품 목록</h2>

      <table className="w-full bg-white shadow rounded overflow-hidden">
        <thead className="bg-gray-200">
          <tr>
            <th className="p-3">ID</th>
            <th className="p-3">상품명</th>
            <th className="p-3">가격</th>
            <th className="p-3">재고</th>
            <th className="p-3">관리</th>
          </tr>
        </thead>
        <tbody>
          {list.map((p: any) => (
            <tr key={p.id} className="border-b hover:bg-gray-50">
              <td className="p-2">{p.id}</td>
              <td className="p-2">{p.name}</td>
              <td className="p-2">{p.price}</td>
              <td className="p-2">{p.stock}</td>
              <td className="p-2">
                <Link href={`/products/${p.id}`} className="text-blue-600 underline">
                  상세보기
                </Link>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
