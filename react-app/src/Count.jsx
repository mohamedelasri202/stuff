 

 function Count (props){
    return (
            <div>
<button onClick={()=>props.updateCount(props.countValue+1) }>click</button>
<p> coutn {props.countValue}</p>
        </div>
    )
 }
 export default Count