import axios from 'axios';

const API_BASE = '/api/reviews/product';

const reviewService = {
    getAllReviews: async () =>{
        const res = await axios.get(API_BASE);
        return res.data;
    },
    getReviewById: async(id) =>{
        const res = await axios.get(`${API_BASE}/${id}`);
        return res.data;
    },
    addReview: async (review) => {
    const res = await axios.post('/api/reviews', review, { headers: { Authorization: `Bearer ${localStorage.getItem('authToken')}` } });
    return res.data;
  },

  updateReview: async (id, review) => {
    const res = await axios.put(`/api/reviews/${id}`, review, { headers: { Authorization: `Bearer ${localStorage.getItem('authToken')}` } });
    return res.data;
  },

  deleteReview: async (id) => {
    const res = await axios.delete(`/api/reviews/${id}`, { headers: { Authorization: `Bearer ${localStorage.getItem('authToken')}` } });
    return res.data;
  }

};
export default reviewService;
