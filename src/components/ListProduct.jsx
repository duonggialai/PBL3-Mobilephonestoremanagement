import React, { useEffect, useState } from 'react';
import productServices from '../services/ProductServices';
import BoxProduct from './BoxProduct';
import '../styles/Home.css';

const ListProduct = () => {
  const [products, setProducts] = useState([]);
  const [currentPage, setCurrentPage] = useState(1);
  const productsPerPage = 10;
  const [sortPrice, setSortPrice] = useState('');

  useEffect(() => {
    const fetchDataProduct = async () => {
      try {
        const res = await productServices.getAllProduct();
        setProducts(res.products || res);
      } catch (error) {
        console.error("Lỗi khi fetch sản phẩm:", error);
      }
    };

    fetchDataProduct();
  }, []);

  const sortedProducts = React.useMemo(() => {
    if (sortPrice === 'asc') {
      return [...products].sort((a, b) => a.price - b.price);
    } else if (sortPrice === 'desc') {
      return [...products].sort((a, b) => b.price - a.price);
    }
    return products;
  }, [products, sortPrice]);

  const totalPages = Math.ceil(sortedProducts.length / productsPerPage);
  const indexOfLastProduct = currentPage * productsPerPage;
  const indexOfFirstProduct = indexOfLastProduct - productsPerPage;
  const currentProducts = sortedProducts.slice(indexOfFirstProduct, indexOfLastProduct);

  const handleClickPage = (page) => {
    setCurrentPage(page);
  };

  const handlePrev = () => {
    if (currentPage > 1) setCurrentPage(currentPage - 1);
  };

  const handleNext = () => {
    if (currentPage < totalPages) setCurrentPage(currentPage + 1);
  };

  const getPageNumbers = () => {
    const pages = [];
    const maxVisible = 4;

    let start = Math.max(1, currentPage - Math.floor(maxVisible / 2));
    let end = start + maxVisible - 1;

    if (end > totalPages) {
      end = totalPages;
      start = Math.max(1, end - maxVisible + 1);
    }

    for (let i = start; i <= end; i++) {
      pages.push(i);
    }

    return [...new Set(pages)];
  };

  return (
    <div>
      <div style={{ margin: '20px', paddingLeft: '50px' }}>
        <label htmlFor="sortPrice" style={{ marginRight: '10px', fontWeight: 'bold' }}>Sắp xếp theo giá:</label>
        <select
          id="sortPrice"
          value={sortPrice}
          onChange={(e) => {
            setSortPrice(e.target.value);
            setCurrentPage(1); 
          }}
        >
          <option value="">-- Mặc định --</option>
          <option value="asc">Giá từ thấp đến cao</option>
          <option value="desc">Giá từ cao đến thấp</option>
        </select>
      </div>

      <div className="products-list">
        {currentProducts.map(product => (
          <BoxProduct key={product.id} product={product} />
        ))}
      </div>

      <div className="pagination">
        <button onClick={handlePrev} disabled={currentPage === 1}>«</button>

        {getPageNumbers().map(page => (
          <button
            key={page}
            onClick={() => handleClickPage(page)}
            className={currentPage === page ? 'active' : ''}
          >
            {page}
          </button>
        ))}

        {totalPages > 4 && !getPageNumbers().includes(totalPages - 1) && <span>...</span>}
        {totalPages > 4 && !getPageNumbers().includes(totalPages) && (
          <button onClick={() => setCurrentPage(totalPages)}>{totalPages}</button>
        )}

        <button onClick={handleNext} disabled={currentPage === totalPages}>»</button>
      </div>
    </div>
  );
};

export default ListProduct;
