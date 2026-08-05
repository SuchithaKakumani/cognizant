import React, { useState } from 'react';
import UserList from './components/UserList';

function App() {
  const [users, setUsers] = useState(['Alice', 'Bob', 'Charlie']);
  const [newUser, setNewUser] = useState('');

  const handleAddUser = (e) => {
    e.preventDefault();
    if (newUser.trim() !== '') {
      setUsers([...users, newUser.trim()]);
      setNewUser('');
    }
  };

  return (
    <div style={{ padding: '20px', fontFamily: 'Arial' }}>
      <h1>React Basics: User Manager</h1>
      
      <form onSubmit={handleAddUser} style={{ marginBottom: '20px' }}>
        <input 
          type="text" 
          value={newUser} 
          onChange={(e) => setNewUser(e.target.value)} 
          placeholder="Enter user name"
          style={{ padding: '5px', marginRight: '10px' }}
        />
        <button type="submit" style={{ padding: '5px 10px' }}>Add User</button>
      </form>

      {/* Passing state as props to a child component */}
      <UserList users={users} />
    </div>
  );
}

export default App;
