import { useState } from "react"
import Count from "./Count"

  function App(){
    const [count ,setCount ] = useState(0)

    return (

      <div>
          <Count  countValue ={count} updateCount ={setCount} />

      </div>
    )
  }
  export default App