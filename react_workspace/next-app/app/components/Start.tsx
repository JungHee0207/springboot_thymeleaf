const Start = () =>{
    const name = '홍길동';

    const style ={
        color : 'white',
        backgroundColor : 'black'

    }

    return(
        <div>
            <h2 style={style}>Hello React Next.js</h2>
            <h2>{name} Hello~!!</h2>
        </div>
    )
}

export default Start;