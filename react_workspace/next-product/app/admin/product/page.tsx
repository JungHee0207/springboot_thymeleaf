async function getProducts() {
  const origin = process.env.NEXT_PUBLIC_SITE_URL || "http://localhost:3000";
  const url = new URL("/api/product", origin).toString();
  const res = await fetch(url, { cache: "no-store" });
  return res.json();
}

export default async function ProductListPage() {
  const products = await getProducts();

  return (
    <div className="p-6">
      <div className="flex items-center justify-between mb-6">
        <h2 className="text-2xl font-bold">상품 목록</h2>
        <a href="/admin/product/new" className="bg-green-500 text-white px-4 py-2 rounded hover:bg-green-600">상품 등록</a>
      </div>

      <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-6">
        {products.map((p: any) => (
          <div key={p.id} className="bg-white rounded-lg shadow p-4 flex flex-col">
            <div className="flex items-center gap-4">
              {p.image_url ? (
                // eslint-disable-next-line @next/next/no-img-element
                <img src={p.image_url} alt={p.name} className="w-24 h-24 object-cover rounded" />
              ) : (
                <div className="w-24 h-24 bg-gray-100 rounded flex items-center justify-center text-gray-400">이미지</div>
              )}

              <div className="flex-1">
                <h3 className="font-semibold text-lg">{p.name}</h3>
                <p className="text-sm text-gray-500">ID: {p.id}</p>
                <p className="text-green-600 font-bold mt-2">₩{p.price}</p>
              </div>
            </div>

            <div className="mt-4 flex items-center justify-between">
              <div className="text-sm text-gray-600">재고: {p.stock}</div>
              <div className="flex items-center gap-2">
                <a href={`/admin/product/${p.id}/edit`} className="px-3 py-1 bg-yellow-400 text-white rounded hover:bg-yellow-500">수정</a>
                <a href={`/products/${p.id}`} className="px-3 py-1 border rounded text-gray-700 hover:bg-gray-50">보기</a>
              </div>
            </div>
          </div>
        ))}
      </div>
    </div>
  );
}
