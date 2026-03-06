<template>
  <div>
    <div class="message" v-if="message" :class="messageType">
      {{ message }}
    </div>

    <div class="actions">
      <button @click="showAddForm" class="btn btn-primary">Add User</button>
    </div>

    <table>
      <thead>
        <tr>
          <th>ID</th>
          <th>Name</th>
          <th>Email</th>
          <th>Actions</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="user in users" :key="user.id">
          <td>{{ user.id }}</td>
          <td>{{ user.name }}</td>
          <td>{{ user.email }}</td>
          <td class="actions">
            <button @click="editUser(user)" class="btn btn-secondary">Edit</button>
            <button @click="deleteUser(user.id)" class="btn btn-danger">Delete</button>
          </td>
        </tr>
      </tbody>
    </table>

    <UserForm
      v-if="showForm"
      :user="currentUser"
      :is-edit="isEdit"
      @save="handleSave"
      @cancel="showForm = false"
    />
  </div>
</template>

<script>
import axios from 'axios'
import UserForm from './UserForm.vue'

export default {
  name: 'UserList',
  components: {
    UserForm
  },
  data() {
    return {
      users: [],
      showForm: false,
      currentUser: null,
      isEdit: false,
      message: '',
      messageType: 'success'
    }
  },
  mounted() {
    this.fetchUsers()
  },
  methods: {
    async fetchUsers() {
      try {
        const response = await axios.get('http://localhost:9090/api/users')
        this.users = response.data
      } catch (error) {
        console.error('Error fetching users:', error)
        this.showMessage('Error fetching users', 'error')
      }
    },
    showAddForm() {
      this.currentUser = { name: '', email: '' }
      this.isEdit = false
      this.showForm = true
    },
    editUser(user) {
      this.currentUser = { ...user }
      this.isEdit = true
      this.showForm = true
    },
    async deleteUser(id) {
      if (confirm('Are you sure you want to delete this user?')) {
        try {
          await axios.delete(`http://localhost:9090/api/users/${id}`)
          this.showMessage('User deleted successfully!', 'success')
          this.fetchUsers()
        } catch (error) {
          console.error('Error deleting user:', error)
          this.showMessage('Error deleting user', 'error')
        }
      }
    },
    async handleSave(user) {
      try {
        if (this.isEdit) {
          await axios.put(`http://localhost:9090/api/users/${user.id}`, user)
          this.showMessage('User updated successfully!', 'success')
        } else {
          await axios.post('http://localhost:9090/api/users', user)
          this.showMessage('User added successfully!', 'success')
        }
        this.showForm = false
        this.fetchUsers()
      } catch (error) {
        console.error('Error saving user:', error)
        this.showMessage('Error saving user', 'error')
      }
    },
    showMessage(msg, type) {
      this.message = msg
      this.messageType = type
      setTimeout(() => {
        this.message = ''
      }, 3000)
    }
  }
}
</script>

<style scoped>
.actions {
  margin-bottom: 20px;
}

table {
  width: 100%;
  border-collapse: collapse;
  margin-top: 20px;
}

th, td {
  padding: 12px;
  text-align: left;
  border-bottom: 1px solid #ddd;
}

th {
  background-color: #f2f2f2;
}

tr:hover {
  background-color: #f5f5f5;
}

.actions {
  display: flex;
  gap: 10px;
}

.btn {
  padding: 6px 12px;
  border: none;
  border-radius: 3px;
  cursor: pointer;
  font-size: 14px;
}

.btn-primary {
  background-color: #4CAF50;
  color: white;
}

.btn-secondary {
  background-color: #008CBA;
  color: white;
}

.btn-danger {
  background-color: #f44336;
  color: white;
}

.message {
  padding: 10px;
  margin: 10px 0;
  border-radius: 3px;
}

.success {
  background-color: #d4edda;
  color: #155724;
  border: 1px solid #c3e6cb;
}

.error {
  background-color: #f8d7da;
  color: #721c24;
  border: 1px solid #f5c6cb;
}
</style>