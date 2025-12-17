"use client";

import { useState } from "react";
import { useRouter } from "next/navigation";
import Link from "next/link";

export default function ProductActions({ id }: { id: string | number }) {
  const router = useRouter();
  const [loading, setLoading] = useState(false);

  const handleDelete = async () => {
    if (!confirm("정말로 삭제하시겠습니까?")) return;
    setLoading(true);
    try {
      const res = await fetch(`/api/product/${id}`, { method: "DELETE" });
      if (res.ok) {
        alert("상품이 삭제되었습니다.");
        router.push("/products");
      } else {
        const data = await res.json().catch(() => ({}));
        alert(data?.message || "삭제에 실패했습니다.");
      }
    } catch (e: any) {
      alert("네트워크 오류: " + (e?.message ?? String(e)));
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="flex items-center gap-3 mt-4">
      <Link
        href={`/admin/product/${id}/edit`}
        className="px-4 py-2 bg-yellow-500 text-white rounded hover:bg-yellow-600"
      >
        수정
      </Link>

      <button
        onClick={handleDelete}
        disabled={loading}
        className="px-4 py-2 bg-red-600 text-white rounded hover:bg-red-700 disabled:opacity-50"
      >
        {loading ? "삭제 중..." : "삭제"}
      </button>
    </div>
  );
}
