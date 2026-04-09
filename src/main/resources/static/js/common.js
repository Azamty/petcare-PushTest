/**
 * 通用API请求函数
 * 充当全局拦截器的角色
 * @param {string} url - 请求地址
 * @param {object} options - fetch配置项 (method, body等)
 * @returns {Promise}
 */
async function apiRequest(url, options = {}) {
    // 1. 获取本地存储的 Token
    const token = localStorage.getItem('token');

    // 2. 组装默认 Header
    const defaultHeaders = {
        'Content-Type': 'application/json'
    };

    // 3. 注入 Token 到 Header
    // 后端拦截器代码为 request.getHeader("token")，所以这里的 key 必须是 'token'
    if (token) {
        defaultHeaders['token'] = token;
    }

    const config = {
        ...options,
        headers: {
            ...defaultHeaders,
            ...options.headers
        }
    };

    try {
        const response = await fetch(url, config);

        // --- 全局 401 拦截处理 ---
        if (response.status === 401) {
            console.warn('Unauthorized (401) detected. Redirecting to login...');
            logout(); // 调用注销逻辑清除数据并跳转
            throw new Error('Unauthorized');
        }

        // 处理其他 HTTP 错误状态 (如 404, 500)
        if (!response.ok) {
            throw new Error(`HTTP error! status: ${response.status}`);
        }

        return await response.json(); // 解析 JSON
    } catch (error) {
        // 如果是 401 抛出的错误，这里不再 alert，避免弹窗过多
        if (error.message !== 'Unauthorized') {
            console.error('API Request Error:', error);
        }
        throw error; // 继续抛出供调用方处理
    }
}

/**
 * 初始化用户导航栏信息
 * 读取 localStorage 中的 username 并显示
 */
function initUserNavbar() {
    const username = localStorage.getItem('username');
    const avatarEl = document.querySelector('.user-avatar');

    if (avatarEl && username) {
        // 显示用户名的首字符作为头像
        avatarEl.innerText = username.charAt(0).toUpperCase();
        avatarEl.title = `当前用户: ${username} (点击注销)`;
        avatarEl.style.cursor = 'pointer';

        // 点击头像注销
        avatarEl.onclick = function() {
            if(confirm(`当前登录：${username}\n确定要退出登录吗？`)) {
                logout();
            }
        };
    }
}

/**
 * 注销登录
 * 清除所有本地存储信息并跳转登录页
 */
function logout() {
    localStorage.removeItem('token');
    localStorage.removeItem('username');
    localStorage.removeItem('userId');

    // 如果不在登录页，则跳转
    if (!window.location.href.includes('login.html')) {
        window.location.href = 'login.html';
    }
}

/**
 * 通用渲染 HTML 工具
 * @param {string} containerId - 容器ID
 * @param {string} html - HTML内容
 */
function renderHtml(containerId, html) {
    const container = document.getElementById(containerId);
    if (container) {
        container.innerHTML = html;
    }
}

// 简单的日期格式化工具
function formatDate(dateString) {
    if (!dateString) return '';
    const date = new Date(dateString);
    return date.toLocaleDateString('zh-CN', { year: 'numeric', month: 'long', day: 'numeric' });
}