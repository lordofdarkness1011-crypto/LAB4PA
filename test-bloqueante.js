import http from 'k6/http';

export const options = {
  vus: 50,           // 50 usuarios concurrentes (-c 50)
  iterations: 1000,  // 1000 peticiones en total (-n 1000)
};

export default function () {
  http.get('http://localhost:8081/api/libros');
}
