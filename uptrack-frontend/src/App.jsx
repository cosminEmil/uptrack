import { useEffect, useState } from 'react'
import axios from 'axios';
import './App.css'


function App() {
  const [users, setUsers] = useState([]);

  useEffect(() => {
    axios.get("http://localhost:8080/users")
    .then(response => {
      setUsers(response.data)
    });
  }, []);

  return (
    <div className='p-6 max-w-4xl mx-auto'>
      <h1 className='text-2xl font-bold mb-4'>
        User List
      </h1>
      <ul className='grid grid-cols-1 sm:grid-cols-2 md:grid-cols-3 gap-4'>
        {
          users.map(user => (
            <li key={user.id} className='bg-white shadow p-4 rounded-xl'>
              <h2 className='text-lg font-semibold'>{user.firstName}</h2>
              <p className='text-sm text-gray-600'>{user.email}</p>
            </li>
          ))
        }
      </ul>
    </div>
  )
}

export default App
