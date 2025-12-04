import axios from 'axios'

const httpClient = axios.create({
  baseURL: import.meta.env.VITE_API_BASE ?? '/api',
  timeout: 15000
})

httpClient.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response) {
      console.warn('[HTTP]', error.response.status, error.response.data)
    } else {
      console.warn('[HTTP]', error.message)
    }
    return Promise.reject(error)
  }
)

export default httpClient
