import { NextRequest, NextResponse } from "next/server";
import db from "@/app/db/db";

// 상세 조회
export async function GET(_: NextRequest, { params }: { params: any }) {
  try {
    const resolvedParams = await params;
    const id = resolvedParams?.id;

    const [rows]: any = await db.query("SELECT * FROM products WHERE id = ?", [id]);

    if (!rows || rows.length === 0) {
      return NextResponse.json({ message: "상품 없음" }, { status: 404 });
    }

    return NextResponse.json(rows[0]);
  } catch (e: any) {
    // Return error information as JSON (avoid exposing sensitive info in production)
    return NextResponse.json({ error: e?.message ?? String(e) }, { status: 500 });
  }
}

// 수정
export async function PUT(req: NextRequest, { params }: { params: any }) {
  try {

    const { name, price, stock, description, category, image_url } = await req.json();
    const resolvedParams = await params;
    const id = resolvedParams?.id;

    await db.query(
      "UPDATE products SET name=?, price=?, stock=?, description=?, category=?, image_url=? WHERE id=?",
      [name, price, stock, description, category, image_url, id]
    );

    return NextResponse.json({ message: "상품 수정 성공" });
  } catch (e: any) {
    return NextResponse.json({ error: e.message }, { status: 500 });
  }
}

// 삭제
export async function DELETE(_: NextRequest, { params }: { params: any }) {
  try {
    const resolvedParams = await params;
    const id = resolvedParams?.id;

    const [result]: any = await db.query("DELETE FROM products WHERE id = ?", [id]);

    if (result.affectedRows === 0)
      return NextResponse.json({ message: "상품 없음" }, { status: 404 });

    return NextResponse.json({ message: "상품 삭제 성공" });
  } catch (e: any) {
    return NextResponse.json({ error: e?.message ?? String(e) }, { status: 500 });
  }
}
