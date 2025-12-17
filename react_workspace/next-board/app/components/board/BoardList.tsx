"use client"
import { boardList } from "@/app/data/data"
import { boardType } from "@/app/type/boardType";
import Link from "next/link";
import { useEffect, useState } from "react";

export default function BoardList(){
    // data.ts에서 sample data 가져오기
    // const board = boardList;
    
    const [board, setBoard] = useState<boardType[] | []>([]);

    // DB에서 가져오기
    useEffect(()=>{
        const fetchData = async () =>{
            try{
                const response = await fetch('/api/board');     // GET 
                const data = await response.json();
                setBoard(data);

            }catch(e){
                console.log(e);
            }
        }
        fetchData();
    },[]);

    if(!board) return <div className="container w-300 mx-auto my-10">Not Found !!</div>

    return(
        <div className="container w-300 mx-auto my-10">
            <table className="table-auto boarder boarder-gray-300 m-5">
                <thead>
                    <tr className="border border-gray-300 text-xl text-center h-10">
                        <th>ID</th>
                        <th>title</th>
                        <th>writer</th>
                        <th>reg_date</th>
                    </tr>
                </thead>
                <tbody>
                    {

                        board.map(b=>(
                            <tr key={b.id} className="border border-gray-300 text-center h-10">
                                <td className="w-20">{b.id}</td>
                                <td className="w-150">
                                    <Link href={`/board/${b.id}`} className="hover:underline">
                                        {b.title}
                                    </Link>
                                </td>
                                <td className="w-50">{b.writer}</td>
                                <td className="w-80">{(b.reg_date).slice(0,10)}</td>
                            </tr>
                        ))
                    }
                </tbody>
            </table>
            <div className="text-center">
                <Link href={"/"}>
                <button className="bg-blue-500 text-white px-4 py-2 rounded m-2">
                    Home</button>
                </Link>
                <Link href={"/board/write"}>
                <button className="bg-blue-500 text-white px-4 py-2 rounded m-2">
                    Add</button>
                </Link>
            </div>
        </div>
    )
}