import React, { useEffect, useState } from 'react'
import { Link, useParams } from 'react-router-dom'

const View = () => {
  const [values, setValues] = useState({
    id: '',
    name: '',
    email: '',
    phone: ''
  })
  const [messages,setMessages]=useState("");
  useEffect(() => {
    handleSubmit();
  }, [])
  const { id } = useParams()

  const handleSubmit = () => {

    fetch(`http://localhost:8181/getEmployeeById/${id}`,{
      method:'GET'
    })
      .then(res => {
        if (!res.ok) {
          throw new Error(`http status error ${res.status}`);
        }
        return res.json();
      })
      .then(data => { setValues(data.employeeData),setMessages(data.message) })


      .catch(error => {
        console.error('error', error);

      });
  }
  console.log(values);
  


  return (
    <div className="container">
      <div className="row">
      <div className="col-md-6 offset-md-3 border rounded p-4 mt-2 shadow">
    <div >
      <h1>view item</h1>
      <form >
        <div>
          <label htmlFor=""><b>id:</b></label>
          {values.id}

        </div>
        <div>
          <label htmlFor=""><b>name:</b></label>
          {values.name}
        </div>
        <div>
          <label htmlFor=""><b>email:</b></label>
          {values.email}
        </div>
        <div>
          <label htmlFor=""><b>phone:</b></label>
          {values.phone}
        </div>
        <div>
          <h3>message:{messages}</h3>
          
        </div>
        <Link to='/' className='btn btn-danger'>cancle</Link>
      </form>
    </div>
    </div>
    </div>
    </div>
  )
}

export default View
