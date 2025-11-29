import React, { useEffect, useState } from 'react';
import axios from 'axios';
import { Link } from 'react-router-dom';
import NavbarDemo from './NavbarDemo';


export default function ProductList() {
    const [products, setProducts] = useState([]);

    useEffect(() => {
      axios.get('http://localhost:8083/p/getAll')
        .then(response => setProducts(response.data))
        .catch(error => console.error('Error fetching products', error));
    }, []);
  
    return (
      <>
          <NavbarDemo />
      <div className="row">
        {products.map(product => (
          <div key={product.id} className="col-lg-4 col-md-6 col-sm-12 mb-4">
            <div className="card shadow-sm border-light rounded">
             
              <div className="card-body">
                <h5 className="card-title">{product.name}</h5>
                <p className="card-text">${product.price}</p>
              
              </div>
            </div>
            
          </div>
        ))}
      </div>
      </>
    );
  };