import  axios  from "axios";
import { storeToRefs } from 'pinia';
import { useUserStore } from '../store/user';


const instance = axios.create({
  baseURL: '/dev-api',
  timeout: 3000,
  // headers: {'Authorization': 'Token eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJ1c2VyIjp7ImlkIjozMzkyOH0sImlhdCI6MTc1NzQwNzQ3NCwiZXhwIjoxNzYyNTkxNDc0fQ.q2ME6jLh5fDzxNOEEYaDsMAiOvP7XF67jIfNfF3AFhE'}
});
// 添加请求拦截器
instance.interceptors.request.use(function (config) {
    let store = useUserStore();
    const { userinfo } = storeToRefs(store);
    if(userinfo.value !== null){
      config.headers.Authorization = `Token ${userinfo.value.token}`;
    }
    // 在发送请求之前做些什么
    return config;
  }, function (error) {
    // 对请求错误做些什么
    return Promise.reject(error);
  });
  // 添加响应拦截器
instance.interceptors.response.use(function (response) {
  // 2xx 范围内的状态码都会触发该函数。
  // 对响应数据做点什么
  return response.data;
}, function (error) {
  // 超出 2xx 范围的状态码都会触发该函数。
  // 对响应错误做点什么
  return Promise.reject(error);
});

export default instance;