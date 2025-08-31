// listcat.js - 管理页面前端交互

document.addEventListener('DOMContentLoaded', function() {
    // 删除按钮事件
    document.querySelectorAll('.delete-btn').forEach(function(btn) {
        btn.addEventListener('click', function() {
            var catId = btn.getAttribute('data-id');
            if (confirm('确定要删除这只猫猫吗？')) {
                fetch('/deletecat/' + catId, {
                    method: 'POST'
                }).then(function(res) {
                    if (res.ok) {
                        location.reload();
                    } else {
                        alert('删除失败');
                    }
                });
            }
        });
    });
    // 编辑按钮跳转已由a标签实现，无需JS
});
