import { useState } from "react";

const InputSample = () =>{
    // input value 값의 변수useState로 관리
    const [text, setText] = useState('');   // 문자 초기값은 공백

    // text 변수에 input 에서 쓰이는 글자가 저장 되는 과정.
    // input에 값이 (적거나, 삭제되거나) 변화할 때마다 text가 변경되는 함수
    // onChange => input 의 상태가 변경될때마다 실행
    const onChange = (e) =>{
        console.log(e.target.value);
        setText(e.target.value);
    }

    const onClick =()=>{
        setText('');
    }

    return(
        <div className="inputSample">
            {/* <input type="text" name="text" value={text} onChange={onChange}/> */}
            <input type="text" name="text" value={text} onChange={(e)=>{setText(e.target.value)}}/>
            {/* <button onClick={onClick}>초기화</button> */}
            <button onClick={()=>{setText('')}}>초기화</button> 
            <div>
                <b>값 : {text}</b>
            </div>
        </div>
    )
}

export default InputSample;