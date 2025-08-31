document.addEventListener('DOMContentLoaded', function() {
    var postBtn = document.getElementById('cat-post');
    if (postBtn) {
        postBtn.addEventListener('click', function(e) {
            e.preventDefault();
            window.location.href = '/addcat';
        });
    }
});

document.getElementById('searchBtn').addEventListener('click', function() {
    var keyword = document.getElementById('searchInput').value.trim();
    if (!keyword) {
        alert('请输入搜索内容');
        return;
    }
    window.location.href = '/HomeworkAction.do?keyword=' + encodeURIComponent(keyword);
});

document.getElementById('searchInput').addEventListener('keydown', function(e) {
    if (e.key === 'Enter') {
        e.preventDefault();
        document.getElementById('searchBtn').click();
    }
});

 const cats = [];


    for (let i = 1; i <= 30; i++) {
      	cats.push({
        id: i,
        name: `猫猫 ${i}`,
        catimage: `https://via.placeholder.com/150?text=猫猫+${i}`
      });
    }

    const catsPerPage = 8;
    let currentPage = 1;

    function rendercats(page) {
      const start = (page - 1) * catsPerPage;
      const end = start + catsPerPage;
      const pageCats = cats.slice(start, end);

      const grid = document.getElementById('catGrid');
      grid.innerHTML = '';
      pageCats.forEach(p => {
        const div = document.createElement('div');
        div.className = 'cat';
        div.innerHTML = `
          <img src="${p.catimage}" alt="${p.catname}">
          <p>${p.catname}</p>
		  <p>${p.age}</p>
		  <p>${p.place}</p>
        `;
        grid.appendChild(div);
      });
    }

    function renderPagination() {
      const totalPages = Math.ceil(cats.length / catsPerPage);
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