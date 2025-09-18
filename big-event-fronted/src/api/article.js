//导入请求工具类
import request from '@/utils/request.js'
import { useTokenStore } from '../stores/token'

//文章分类列表查询
export const articleCategoryListService = ()=>{
    //const tokenStore = useTokenStore()
    //return request.get('/category', { headers: { 'Authorization': tokenStore.token } })
    return request.get('/category')
}

//添加文章分类
export const articleCategoryAddService = (categoryData) => {
    return request.post('/category', categoryData)
}

//修改文章分类
export const articleCategoryUpdateService = (categoryData) => {
    return request.put('/category', categoryData)
}
//删除分类
export const articleCategoryDeleteService = (id) => {
    return request.delete('/category?id='+id)
}

//文章列表查询
export const articleListService = (params) => {
    return request.get('/article', { params: params })
}
//添加文章
export const articleAddService = (articleModel)=>{
    return request.post('/article',articleModel)
}
//修改文章
export const articleUpdateService = (articleModel)=>{
    return request.put('/article',articleModel)
}
//删除文章
export const articleDeleteService = (id)=>{
    return request.delete('/article?id='+id)
}