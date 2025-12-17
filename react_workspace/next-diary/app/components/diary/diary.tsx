"use client"

import { diaryType } from "../../type/diary";
import { useState, useEffect } from "react";
import Link from "next/link";

export default function Diary(){
    const [diary, setDiary] = useState<diaryType[]>([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState<string | null>(null);

    useEffect(()=>{
        const fetchData = async () =>{
            setLoading(true);
            setError(null);
            try{
                const res = await fetch('/api/diary');
                if(!res.ok){
                    const txt = await res.text().catch(()=>"");
                    throw new Error(`서버 오류 ${res.status}${txt ? `: ${txt}` : ''}`);
                }
                const data = await res.json().catch(()=>[]);
                setDiary(Array.isArray(data) ? data : []);
            }catch(e:any){
                console.error(e);
                setError(e?.message ?? String(e));
                setDiary([]);
            }finally{
                setLoading(false);
            }
        }
        fetchData();
    },[]);

    return (
        <div className="max-w-4xl mx-auto my-10 px-4">
            <div className="bg-white shadow rounded-lg overflow-hidden">
                <div className="px-6 py-4 border-b bg-gray-50">
                    <h3 className="text-xl font-semibold">일기 목록</h3>
                    <p className="text-sm text-gray-500">작성한 일기를 목록에서 확인하세요.</p>
                </div>

                <div className="p-6">
                    {loading && <div className="text-center py-8">로딩 중...</div>}
                    {error && <div className="text-center text-red-600 py-4">{error}</div>}

                    {!loading && !error && (
                        <div className="overflow-x-auto">
                            <table className="min-w-full table-auto">
                                <thead>
                                    <tr className="text-left text-sm text-gray-600 border-b">
                                        <th className="py-3 px-4 w-16">ID</th>
                                        <th className="py-3 px-4">제목</th>
                                        <th className="py-3 px-4 w-40">작성일</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    {diary.map((d) => (
                                        <tr key={d.id} className="hover:bg-gray-50">
                                            <td className="py-3 px-4 text-sm text-gray-700">{d.id}</td>
                                            <td className="py-3 px-4">
                                                <Link href={`/diary/${d.id}`} className="text-blue-600 hover:underline">{d.title}</Link>
                                            </td>
                                            <td className="py-3 px-4 text-sm text-gray-500">{d.reg_date?.slice(0,10)}</td>
                                        </tr>
                                    ))}
                                </tbody>
                            </table>
                        </div>
                    )}
                </div>

                <div className="px-6 py-4 border-t bg-gray-50 text-right">
                    <Link href="/">
                        <button className="bg-white border rounded px-4 py-2 mr-2">홈으로</button>
                    </Link>
                    <Link href="/diary/write">
                        <button className="bg-blue-600 text-white rounded px-4 py-2">일기 작성</button>
                    </Link>
                </div>
            </div>
        </div>
    )
}