import request from '@/utils/request'

export const create = (classes) => {
  return request.post('/clazzs', classes)
}

export const deleteById = (id) => {
  return request.delete(`/clazzs/${id}`)
}

export const updateById = (classes) => {
  return request.put('/clazzs', classes)
}

export const selectById = (id) => {
  return request.get(`/clazzs/${id}`)
}

export const page = ({ name, begin, end, page, pageSize }) => {
  return request({
    url: '/clazzs',
    method: 'get',
    params: {
      name,
      begin,
      end,
      page,
      pageSize
    }
  })
}
