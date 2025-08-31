document.addEventListener('DOMContentLoaded', function() {
    var copyBtn = document.getElementById('copyContact');
    var contactText = document.getElementById('contactText');
    if (copyBtn && contactText) {
        copyBtn.addEventListener('click', function() {
            var text = contactText.textContent;
            navigator.clipboard.writeText(text).then(function() {
                copyBtn.textContent = '已复制';
                setTimeout(function() {
                    copyBtn.textContent = '复制';
                }, 1200);
            });
        });
    }
});
