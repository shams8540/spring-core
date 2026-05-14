
import './App.css'
import './../node_modules/bootstrap/dist/css/bootstrap.min.css'
import { BrowserRouter,Routes,Route,Link} from "react-router-dom";
import Home from './components/Home';
import Edite from './components/Edite';
import Add from './components/Add';
import View from './components/View';


function App() {
   

  return (
    <>
     <BrowserRouter >
      
     <Routes>
      <Route path='/' element={<Home/>}/>
      <Route path='/edite/:id' element={<Edite/>}/>
       <Route path='/add' element={<Add/>} />
       <Route path='/view/:id' element={<View/>}/>
     </Routes>
     </BrowserRouter>
      
    </>
  )
}

export default App
