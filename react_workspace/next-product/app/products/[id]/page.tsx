import Link from "next/link";
import ProductActions from "@/app/components/ProductActions";

export default async function ProductDetailPage({
  params,
}: {
  params: Promise<{ id: string }>;
}) {
  const { id } = await params; // 🔥 Next.js 15 규칙

  // 상대경로로 호출하되 네트워크 예외/파싱 오류를 try/catch로 방어
  let product: any = null;
  try {
    // 서버에서 상대경로 fetch가 URL 파싱 오류를 일으키는 환경이 있어
    // 절대 URL로 변환해서 호출합니다. 배포 환경에서는 NEXT_PUBLIC_SITE_URL을 설정하세요.
    const origin = process.env.NEXT_PUBLIC_SITE_URL ?? `http://localhost:${process.env.PORT ?? 3000}`;
    const url = new URL(`/api/product/${id}`, origin).toString();
    const res = await fetch(url, { cache: "no-store" });

    if (!res.ok) {
      // API가 4xx/5xx를 반환하면 사용자 친화적 메시지로 처리
      return (
        <div className="p-6">
          <h2 className="text-2xl font-bold mb-4">상품 상세보기</h2>
          <p className="text-red-500">상품을 불러오는 중 오류가 발생했습니다.</p>
          <Link href="/products" className="text-blue-600 underline">
            목록으로 돌아가기
          </Link>
        </div>
      );
    }

    product = await res.json();
  } catch (err) {
    // fetch 또는 JSON 파싱 중 예외가 발생한 경우
    return (
      <div className="p-6">
        <h2 className="text-2xl font-bold mb-4">상품 상세보기</h2>
        <p className="text-red-500">상품을 불러오는 중 오류가 발생했습니다.</p>
        <Link href="/products" className="text-blue-600 underline">
          목록으로 돌아가기
        </Link>
      </div>
    );
  }

  return (
    <div className="p-6 max-w-3xl mx-auto">
      <h2 className="text-3xl font-extrabold mb-6">상품 상세보기</h2>

      <div className="bg-white shadow-lg rounded-lg p-6 mb-6 grid grid-cols-1 md:grid-cols-3 gap-6">
        <div className="col-span-1 flex items-center justify-center">
          {product.image_url ? (
            // eslint-disable-next-line @next/next/no-img-element
            <img
              src={product.image_url}
              alt={product.name}
              className="w-56 h-56 object-cover rounded"
            />
          ) : (
            <div className="w-56 h-56 bg-gray-100 flex items-center justify-center rounded text-gray-400">
              이미지 없음
            </div>
          )}
        </div>

        <div className="col-span-2">
          <div className="mb-4">
            <p className="text-sm text-gray-500">ID: {product.id}</p>
            <h3 className="text-2xl font-semibold mt-2">{product.name}</h3>
            <p className="text-xl text-green-600 font-bold mt-2">₩{product.price}</p>
          </div>

          <div className="space-y-2 text-gray-700">
            <p><strong>재고:</strong> {product.stock}</p>
            <p><strong>카테고리:</strong> {product.category}</p>
            <p><strong>설명:</strong></p>
            <p className="whitespace-pre-line">{product.description}</p>
          </div>

          <ProductActions id={product.id} />
        </div>
      </div>

      <div className="flex justify-start">
        <Link href="/products" className="px-4 py-2 rounded bg-blue-600 text-white">
          목록으로 돌아가기
        </Link>
      </div>
    </div>
  );
}
