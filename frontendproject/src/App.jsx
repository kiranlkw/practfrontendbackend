import { useState } from 'react'
import 'bootstrap/dist/css/bootstrap.min.css';

import './App.css'

import {  Route, Routes, BrowserRouter } from 'react-router-dom';
import Home from './components/Home';
import About from './components/About';
import Contact from './components/Contact';
import Login from './components/Login';
import ProductList from './components/ProductList';







function App() {
  const [count, setCount] = useState(0)

  return (
    <>
      <BrowserRouter>
       
       <div className="container-fluid1">
         <Routes>
          
           <Route path="/" element={<Home />} />
           <Route path="/about" element={<About />} />
           <Route path="/contact" element={<Contact />} />
           <Route path="/product"  element={<ProductList />} />
           <Route path="/login"  element={<Login />} />
         
         </Routes>
       </div>
     
     </BrowserRouter>
    </>
  )
}

export default App
