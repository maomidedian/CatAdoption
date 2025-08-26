    const products = [];

    // 模拟 30 个商品
    for (let i = 1; i <= 30; i++) {
      products.push({
        id: i,
        name: `商品 ${i}`,
        image: `https://via.placeholder.com/150?text=商品+${i}`
      });
    }

    const productsPerPage = 8;
    let currentPage = 1;

    function renderProducts(page) {
      const start = (page - 1) * productsPerPage;
      const end = start + productsPerPage;
      const pageProducts = products.slice(start, end);

      const grid = document.getElementById('productGrid');
      grid.innerHTML = '';
      pageProducts.forEach(p => {
        const div = document.createElement('div');
        div.className = 'product';
        div.innerHTML = `
          <img src="${p.image}" alt="${p.name}">
          <p>${p.name}</p>
        `;
        grid.appendChild(div);
      });
    }

    function renderPagination() {
      const totalPages = Math.ceil(products.length / productsPerPage);
      const pagination = document.getElementById('pagination');
      pagination.innerHTML = '';

      for (let i = 1; i <= totalPages; i++) {
        const btn = document.createElement('button');
        btn.textContent = i;
        if (i === currentPage) btn.classList.add('active');
        btn.addEventListener('click', () => {
          currentPage = i;
          renderProducts(currentPage);
          renderPagination();
        });
        pagination.appendChild(btn);
      }
    }

    // 初始化
    renderProducts(currentPage);
    renderPagination();