import React, { useState ,useEffect} from 'react'
import {Link, useNavigate} from 'react-router-dom'




const Home = () => {
  const [data, setData] = useState([]); // To store the fetched data
   
       useEffect(() => {
        fetchData();
       },[]);

     
        const navigate=useNavigate();

        function fetchData(){
          
          fetch('http://localhost:8181/getAllEmployee')
               .then(response => { 
                if(!response.ok){
                  throw new Error("http error in response",response.status);
                }
                return response.json()})
                .then((data)=>{setData(data) })
                
                .catch((err)=>{console.log( "error found in catch block",err);
                })
                
        }

       console.log(data);
        
       const deleteUser=(id)=>{
        fetch(`http://localhost:8181/deleteEmployeeById/${id}`,{
          method:'Delete',
        
        })
               .then(response => { 
                if(!response.ok){
                  throw new Error("errot at deletion",response.status)
                  
                }
               })
                .then(data=>{console.log("data deleted sucessfully")
                })
                
                .catch((err)=>{console.log(err)
                })
                
               fetchData();
       }
    

   
  return (
    <div className='container'>
    <h1 className='text-center'>✔Employee Details:</h1>
    <Link to="/add"  className='btn btn-primary text-center'>add Element</Link>
    <ul>
          <table className='table table-hover'>
            <thead>
              <tr>
                <th>id</th>
                <th>name</th>
                <th>email</th>
                <th>phone</th>
                <th>view</th>
                <th>update</th>
                <th>delete</th>
              </tr>
              </thead>
              <tbody>
        {data.map((item,key) => (
                <tr key={item.id}>
              <td>{item.id}</td>
              <td> {item.name}</td>
              <td>{item.email}</td>
              <td>{item.phone}</td>
              
             <td >
              <Link className='btn btn-success' to={`/view/${item.id}` }>view</Link>
             </td>
              <td>
              <Link className='btn btn-warning' to={`/edite/${item.id}` }>edite</Link> 
             </td>
             <td>
              <button className='btn btn-danger' onClick={()=>deleteUser(item.id)}>delete</button>
             </td>
             </tr>
            ))}
              </tbody>
            
            </table>
    </ul>
</div>
  )
}

export default Home
