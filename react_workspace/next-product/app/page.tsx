
export default function Home() {
  return (
    <div className="min-h-screen bg-zinc-50 dark:bg-black">
      <section className="max-w-6xl mx-auto px-4 py-20">
        <div className="grid grid-cols-1 md:grid-cols-2 gap-8 items-center">
          <div>
            <h1 className="text-4xl md:text-5xl font-extrabold text-gray-900 dark:text-white leading-tight">맛있는 제품, 더 좋은 가격</h1>
            <p className="mt-4 text-lg text-gray-600 dark:text-gray-300">간편한 관리와 빠른 배송으로 여러분의 쇼핑을 도와드립니다. 지금 바로 인기 상품을 확인해보세요.</p>

            <div className="mt-6 flex gap-3">
              <a href="/products" className="inline-block bg-blue-600 text-white px-5 py-3 rounded-md shadow hover:bg-blue-700">상품 보러가기</a>
              <a href="/admin/product" className="inline-block border border-gray-300 px-5 py-3 rounded-md text-gray-700 hover:bg-gray-50">관리자 화면</a>
            </div>
          </div>

          <div className="flex items-center justify-center">
            {/* decorative image (local banner) */}
            {/* eslint-disable-next-line @next/next/no-img-element */}
            <img src="/banner.svg" alt="banner" className="w-full max-w-md drop-shadow-lg rounded-lg" />
          </div>
        </div>
      </section>
    </div>
  );
}
