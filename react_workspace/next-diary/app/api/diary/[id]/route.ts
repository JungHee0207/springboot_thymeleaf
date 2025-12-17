import { NextRequest, NextResponse } from "next/server";
import db from "@/app/lib/db";

// PUT(수정), GET(단일 조회), DELETE(삭제)

export async function DELETE(_: NextRequest, { params }: { params: any }) {
    try {
        const resolved = await params;
        const id = resolved?.id;

        await db.query("DELETE FROM diary WHERE id = ?", [id]);

        return NextResponse.json({ message: "일기 삭제 성공" }, { status: 200 });
    } catch (e: any) {
        return NextResponse.json({ error: e.message }, { status: 500 });
    }
}


// _:NextRequest
// _(언더스코어) : "사용하지 않는 변수" 라는 것을 명시적으로 표시
// _ 또는 _req 로 사용
export async function GET (_:NextRequest, { params} : {params:any}){
    try{
        // select 의 리턴 값을 무조건 배열
        // select 의 리턴 값이 하나라면 배열의 0번지에서 값을 사용

    const resolved = await params;
    const id = resolved?.id;
    const [rows] = await db.query('SELECT * FROM diary WHERE id = ?', [id]);
        if((rows as any[]).length === 0){
            return NextResponse.json({message: '게시글 없음'}, { status:404});
        }

        return NextResponse.json((rows as any[])[0]);
    }catch(e:any){
        return NextResponse.json({error: e.message}, { status:500});
    }
}

export async function PUT(req: NextRequest,{params}:{params :any}){
    try{
        const {title, writer, contents} = await req.json();
        const resolved = await params;
        const id = resolved?.id;

        await db.query('UPDATE diary SET title =?, writer=?, contents=? WHERE id=?', [title, writer,contents,id])

        return NextResponse.json({message:'게시글 수정 성공'}, {status:200})
    }catch(e:any){
        return NextResponse.json({error: e.message}, { status:500});
    }
}