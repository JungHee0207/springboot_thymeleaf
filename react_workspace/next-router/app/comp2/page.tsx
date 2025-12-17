"use client"
import {useState } from "react";

export default function Comp2(){

    // count + - => 0~10
    const [count, setCount] = useState<number>(0);

    function onIncre(){
        setCount(num => (num< 10)? num +1 : num);

        // if(count >= 10){
        //     setCount(10);
        // }else{
        //     setCount(count+1);
        // }
    }

    function onDecre(){
        setCount(num => (num > 0)? num - 1 : num);
        // if(count <= 0){
        //     setCount(0);
        // }else{
        //     setCount(count-1);
        // }
    }

    // input 값 처리 onChange
    const [text, setText] = useState<string>('');

    const onChange = (e: React.ChangeEvent<HTMLInputElement>) =>{
        setText(e.target.value);
    }

    // input color로 값 처리
    const [color, setcolor] = useState<string>('');

    const style = {
        color : 'black',
        backgroundColor:color
    }
    
    return(
        <div className="flex flex-col min-h-screen items-center justify-center bg-zinc-50 font-sans dark:bg-black">
            <h1 className="text-3xl font-bold m-5">Comp2.tsx Page</h1>

            {/* counter */}

            <h1 className="text-xl font-bold text-center pb-5">{count}</h1>
            <div>
                <button className="bg-blue-500 text-white mr-3 px-4 py-3"
                    onClick={onIncre}
                >+</button>
                <button className="bg-blue-500 text-white mr-3 px-4 py-3"
                    onClick={onDecre}
                >-</button>

            </div>
            <br />
            <div>
                <input className="p-2 font-bold bg-blue-100" 
                    type="text" 
                    name="text"
                    value={text}
                    onChange={onChange}
                />
                <br />
                <div>input 글자 출력 : {text} </div>
            </div>
            <br />
            <div>
                <h2 style={style}>BackgroundColor</h2>
                <input type="color" onChange={(e)=>{setcolor(e.target.value)}}/>
            </div>
            
        </div>
    )
}