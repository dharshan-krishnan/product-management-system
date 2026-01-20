// import React,{useState,useEffect} from 'react';
// import api from '../api';
// import './CategoryPage.css';
// export default function CategoryPage(){const[c,setC]=useState([]);const[name,setName]=useState('');const load=()=>api.get('/api/categories').then(r=>setC(r.data)); useEffect(load,[]);const add=async(e)=>{e.preventDefault(); await api.post('/api/categories',{categoryName:name}); setName(''); load();};return(<div className="page"><h2>Categories</h2><form onSubmit={add}><input value={name} onChange={e=>setName(e.target.value)}/><button>Add</button></form><ul>{c.map(k=>(<li key={k.categoryId}>{k.categoryName}</li>))}</ul></div>);}


// import React,{useState,useEffect} from 'react';
// import api from '../api';
// import './CategoryPage.css';
// export default function CategoryPage(){const[c,setC]=useState([]);const[name,setName]=useState('');const load=()=>api.get('/api/categories').then(r=>setC(r.data)); useEffect(load,[]);const add=async(e)=>{e.preventDefault(); await api.post('/api/categories',{categoryName:name}); setName(''); load();};return(<div className="page"><h2>Categories</h2><form onSubmit={add}><input value={name} onChange={e=>setName(e.target.value)}/><button>Add</button></form><ul>{c.map(k=>(<li key={k.categoryId}>{k.categoryName}</li>))}</ul></div>);}
