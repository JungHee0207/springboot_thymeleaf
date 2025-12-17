import { NextRequest, NextResponse } from "next/server";
import db from "@/app/lib/db";

// GET : 일기 목록
export async function GET() {
  console.log('=====GET START=====')
  const [rows] = await db.query("SELECT * FROM diary ORDER BY id DESC");
  return NextResponse.json(rows);
}

// POST : 일기 등록
export async function POST(req: NextRequest) {
  try {
    console.log('0000');
    const { title, contents } = await req.json();
console.log('4444');
    const [result]: any = await db.query(
      "INSERT INTO diary (title,  contents,reg_date) VALUES (?, ?, now())",
      [title, contents]
    );
console.log('5555');
    return NextResponse.json(
      { message: "일기 등록 성공", id: result.insertId },
      { status: 201 }
    );
  } catch (e: any) {
    return NextResponse.json({ error: e.message }, { status: 500 });
  }
}
