"use client";

import { useEffect, useState } from "react";
import { useRouter, useParams } from "next/navigation";
import ProductForm from "@/app/components/ProductForm";

export default function EditPage(_: any) {
  const params = useParams();
  const id = params?.id as string | undefined;
  const [product, setProduct] = useState<any>(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);
  const [lastStatus, setLastStatus] = useState<number | null>(null);
  const [lastBody, setLastBody] = useState<any>(null);
  const router = useRouter();

  useEffect(() => {
    let mounted = true;

    const doFetch = async () => {
      if (!id) {
        if (mounted) {
          setError("잘못된 경로: id가 없습니다.");
          setLoading(false);
        }
        return;
      }

      setError(null);
      try {
        let res = await fetch(`/api/product/${id}`);
        // If relative fetch fails for some environments, try with absolute origin
        if (!res.ok) {
          // try absolute URL on client
          try {
            const origin = window.location.origin;
            const url = new URL(`/api/product/${id}`, origin).toString();
            res = await fetch(url);
          } catch (e) {
            // ignore - will be handled below
          }
        }

        // capture response status and body for debugging
        setLastStatus(res.status);
        const bodyText = await res.text();
        let parsed: any = bodyText;
        try {
          parsed = JSON.parse(bodyText);
        } catch {}
        setLastBody(parsed);

        if (!res.ok) throw new Error("상품을 불러오는 중 오류가 발생했습니다.");
        const data = parsed;
        if (mounted) setProduct(data);
      } catch (err: any) {
        console.error(err);
        if (mounted) {
          setProduct(null);
          setError(err?.message ?? String(err));
        }
      } finally {
        if (mounted) setLoading(false);
      }
    };

    (async () => {
      await doFetch();
    })();

    return () => {
      mounted = false;
    };
  }, [id]);

  const handleSubmit = async (data: any) => {
    if (!id) return alert("잘못된 경로: id가 없습니다.");

    // Ensure numeric fields are numbers
    const payload = {
      ...data,
      price: data.price ? Number(data.price) : 0,
      stock: data.stock ? Number(data.stock) : 0,
    };

    try {
      const res = await fetch(`/api/product/${id}`, {
        method: "PUT",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(payload),
      });

      if (res.ok) {
        alert("수정 성공!");
        router.push("/admin/product");
      } else {
        const d = await res.json().catch(() => ({}));
        alert(d?.message || "수정에 실패했습니다.");
      }
    } catch (e: any) {
      alert("네트워크 오류: " + (e?.message ?? String(e)));
    }
  };

  if (loading) return <div>Loading...</div>;

  if (error)
    return (
      <div className="p-10">
        <h2 className="text-2xl mb-5">상품 수정</h2>
        <p className="text-red-600 mb-4">상품을 불러오지 못했습니다: {error}</p>
        <div className="mb-4">
          <p className="text-sm text-gray-600">HTTP status: {lastStatus}</p>
          <pre className="bg-gray-100 p-2 rounded mt-2 text-xs overflow-auto">{JSON.stringify(lastBody, null, 2)}</pre>
        </div>
        <div className="flex gap-2">
          <button
            onClick={() => {
              setLoading(true);
              setError(null);
              // re-run effect by calling fetch directly
              (async () => {
                try {
                  if (!id) throw new Error("잘못된 경로: id가 없습니다.");
                  let res = await fetch(`/api/product/${id}`);
                  if (!res.ok) {
                    const origin = window.location.origin;
                    const url = new URL(`/api/product/${id}`, origin).toString();
                    res = await fetch(url);
                  }
                  setLastStatus(res.status);
                  const bodyText = await res.text();
                  let parsed: any = bodyText;
                  try {
                    parsed = JSON.parse(bodyText);
                  } catch {}
                  setLastBody(parsed);

                  if (!res.ok) throw new Error("상품을 불러오는 중 오류가 발생했습니다.");
                  const data = parsed;
                  setProduct(data);
                } catch (e: any) {
                  setError(e?.message ?? String(e));
                } finally {
                  setLoading(false);
                }
              })();
            }}
            className="px-4 py-2 bg-blue-600 text-white rounded"
          >
            다시 시도
          </button>

          <button
            onClick={() => {
              // go back to admin list
              const w = window as any;
              if (w && w.location) w.location.href = "/admin/product";
            }}
            className="px-4 py-2 bg-gray-200 rounded"
          >
            목록으로
          </button>
        </div>
      </div>
    );

  return (
    <div className="p-10">
      <h2 className="text-2xl mb-5">상품 수정</h2>
      <ProductForm product={product} onSubmit={handleSubmit} />
    </div>
  );
}
