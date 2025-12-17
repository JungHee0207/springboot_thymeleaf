import Link from "next/link";

export default function Header(){
    return(
        <header className="bg-white shadow-sm" >
            <div className="max-w-6xl mx-auto px-4 py-4 flex items-center justify-between">
            <Link href="/" className="text-2xl font-bold text-gray-800">일기장</Link>

            <nav className="flex items-center gap-4">
            <Link href="/" className="text-sm text-gray-600 hover:text-gray-900">목록</Link>
            <Link href="/" className="text-sm text-gray-600 hover:text-gray-900">일기 쓰기</Link>
            </nav>
        </div>
      </header>
    )
}