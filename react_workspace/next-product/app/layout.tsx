// app/layout.tsx
import "./globals.css";
import Header from "./components/Header";
import Sidebar from "./components/Sidebar";
import Footer from "./components/Footer";

export default function RootLayout({ children }: { children: React.ReactNode }) {
  return (
    <html lang="ko">
      <body className="bg-gray-100 flex flex-col min-h-screen">
        
        {/* 상단 헤더 */}
        <Header />

        <div className="flex flex-1">
          {/* 왼쪽 메뉴 */}
          <Sidebar />

          {/* 메인 콘텐츠 */}
          <main className="flex-1 p-8">{children}</main>
        </div>

        {/* 하단 */}
        <Footer />
      </body>
    </html>
  );
}
