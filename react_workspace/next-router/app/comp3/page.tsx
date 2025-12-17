"use client"
import Link from "next/link"
import Student from "../components/Student";
import { students } from "../data/data";
import { useState } from "react";

export default function Comp3(){

    const id = '홍길동';

    const [inputs, setInputs] = useState({
        idName: '',
        nick: ''
    });

    const { idName, nick } = inputs;

    const onChange = (e: React.ChangeEvent<HTMLInputElement>) => {
        const { name, value } = e.target;

        setInputs({
            ...inputs,
            [name]: value
        });
    };

    return(
        <div className="flex flex-col min-h-screen justify-center bg-zinc-50 font-sans dark:bg-black">
            <h1 className="text-3xl text-center font-bold m-5">Comp3.tsx Page</h1>

            <div className="flex flex-col items-center gap-3">
                <Link href={`/param/${id}`}>path variable로 데이터 전달</Link>
                <Link href={`/param?page=2&no=10&name=홍길동`}>query string 여러개의 데이터 전달</Link>
            </div> 

            <div className="flex flex-col items-center gap-3 mt-10">
                {students.map((s, i) => (
                    <Link key={i} href={`/param/${s.name}`}>
                        <Student std={s} />
                    </Link>
                ))}
            </div>

            <div className="flex flex-col items-center gap-3 mt-10">
                <input
                    className="bg-blue-500 text-white mr-3 px-4 py-3"
                    type="text"
                    name="idName"
                    value={idName}
                    placeholder="idName..."
                    onChange={onChange}
                />

                <input
                    className="bg-blue-500 text-white mr-3 px-4 py-3"
                    type="text"
                    name="nick"
                    value={nick}
                    placeholder="nick..."
                    onChange={onChange}
                />

                <Link href={`/param2?id=${idName}&nick=${nick}`}>
                    <button className="bg-blue-500 text-white mr-3 px-4 py-3">전송</button>
                </Link>
            </div>

        </div>
    )
}
