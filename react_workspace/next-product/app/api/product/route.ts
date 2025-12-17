import { NextRequest, NextResponse } from "next/server";
import db from "@/app/db/db";

// GET : 상품 목록
export async function GET() {
  console.log('=====GET START=====')
  const [rows] = await db.query("SELECT * FROM products ORDER BY id DESC");
  return NextResponse.json(rows);
}

// POST : 상품 등록
export async function POST(req: NextRequest) {
  try {
    console.log('0000');
    const { name, price, stock, description, category, image_url } =
      await req.json();
console.log('4444');
    const [result]: any = await db.query(
      "INSERT INTO products (name, price, stock, description, category, image_url) VALUES (?, ?, ?, ?, ?, ?)",
      [name, price, stock, description, category, image_url]
    );
console.log('5555');
    return NextResponse.json(
      { message: "상품 등록 성공", id: result.insertId },
      { status: 201 }
    );
  } catch (e: any) {
    return NextResponse.json({ error: e.message }, { status: 500 });
  }
}
