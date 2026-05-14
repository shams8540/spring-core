import React, { useState } from 'react'
import { useNavigate ,Link} from 'react-router-dom'
import axios from 'axios';

const Add = () => {
  let navigate = useNavigate();

  const [user, setUser] = useState({
    id:"",
    name: "",
    email: "",
    phone: "",
  });

  const {id, name,  email,phone } = user;

  const onInputChange = (e) => {
    setUser({ ...user, [e.target.name]: e.target.value });
    console.log(user);
    
  };

  
    
    const onSubmit = () => {

         fetch("http://localhost:8181/saveEmployee", {
          method:'POST',
            headers:{
              'Content-Type':'application/json'
            },
          body:JSON.stringify(user)
       
        })
        .then(response => {
          
          if (!response.ok) {
            throw new Error(`HTTP error! status: ${response.status}`);
          }
          return response.json(); 
        })
        .then(responseData => {
          console.log('Success:', responseData); 
        })
        .catch(err=>{
          console.error(err)
          
        })
         
          navigate("/")
      
    };
  

 
  
  
  return (
    <div className="container">
      <div className="row">
        <div className="col-md-6 offset-md-3 border rounded p-4 mt-2 shadow">
          <h2 className="text-center m-4">Register User</h2>
           
          <form onSubmit={onSubmit}>
          <div className="mb-3">
              <label htmlFor="Name" className="form-label">
                id
              </label>
              <input
                type={"number"}
                className="form-control"
                placeholder="Enter your name"
                name="id"
                value={id}
                onChange={(e) => onInputChange(e)}
              />
            </div>
            <div className="mb-3">
              <label htmlFor="Name" className="form-label">
                Name
              </label>
              <input
                type={"text"}
                className="form-control"
                placeholder="Enter your name"
                name="name"
                value={name}
                onChange={(e) => onInputChange(e)}
              />
            </div>
            <div className="mb-3">
              <label htmlFor="Email" className="form-label">
                E-mail
              </label>
              <input
                type={"email"}
                className="form-control"
                placeholder="Enter your e-mail address"
                name="email"
                value={email}
                onChange={(e) => onInputChange(e)}
              />
            </div>
            <div className="mb-3">
              <label htmlFor="Username" className="form-label">
                phone
              </label>
              <input
                type={"text"}
                className="form-control"
                placeholder="Enter your username"
                name="phone"
                value={phone}
                onChange={(e) => onInputChange(e)}
              />
            </div>
            
            <button type="submit" className="btn btn-outline-primary">
              Submit
            </button>
            <Link className="btn btn-outline-danger mx-2" to="/">
              Cancel
            </Link>
          </form>
        </div>
      </div>
    </div>
  );
}

export default Add
