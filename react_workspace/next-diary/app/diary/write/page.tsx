"use client"
import Link from "next/link";
import { useState } from "react";

export default function BoardWrite(){
    const [form, setForm] = useState({
        title:'',
        contents:''
    });

    const { title,  contents } = form;

    //onChange
    const onChange = (e: React.ChangeEvent<HTMLInputElement | HTMLTextAreaElement>) =>{
        setForm({
            ...form,
            [e.target.name]: e.target.value
        });
    }

    // onSubmit 게시글 등록
    const onSubmit = async () =>{
        // title, writer, contents 값이 없으면 alert 
        if(!title  || !contents){
            alert('제목을 입력해주세요');
            return;
        }

        // 등록 => DB 로 등록
        // request => 내가 보내는 객체 ( 요청 객체)
        // response => 서버에서 보내는 객체 (응답 객체)
        const response = await fetch('/api/diary', {
            method: 'POST',
            headers:{
                'Content-Type': 'application/json'
            },
            body:JSON.stringify(form)
        });

        // 등록이 끝나면 list 페이지로 이동
        window.location.href = "/diary";
    }

    return(
        <div className="max-w-4xl mx-auto my-10 px-4">
            <h2 className="text-2xl text-center font-semibold m-15"
            > 게시글 등록</h2>
            <form className="flex flex-col space-y-4 w-300 mx-auto">
                <input 
                    type="text" 
                    name="title"
                    value={title}
                    placeholder="title..."
                    className="p-2 border rounded"
                    onChange={onChange}
                />
                <textarea 
                    className="p-2 border rounded"
                    name="contents"
                    placeholder="contents..."
                    cols={30}
                    rows={10}
                    onChange={onChange}
                    value={contents}
                >
                </textarea>

                <div className="text-center">
                    <Link href={"/diary"}>
                        <button className="bg-blue-500 text-white px-4 py-2 rounded m-2 hover:bg-blue-700"
                        >일기장 목록</button>
                    </Link>
                    <button
                        type="button"
                         className="bg-amber-500 text-white px-4 py-2 rounded m-2 hover:bg-blue-700"
                        onClick={onSubmit}
                    >등록</button>
                </div>
            </form>
        </div>
    )
}