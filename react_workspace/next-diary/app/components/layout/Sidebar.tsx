"use client";
import Link from "next/link";
import React from "react";
export default function Sidebar() {
  return (
    <aside className="w-35 text-center bg-white border-r">
      <div className="p-4">
        <nav className="flex flex-col gap-2">
          <Link href="/diary" className="px-3 py-2 rounded hover:bg-gray-50">일기장 목록</Link>
          <Link href="/diary/write" className="px-3 py-2 rounded hover:bg-gray-50">일기장 쓰기</Link>
        </nav>
      </div>
    </aside>
  );
}
