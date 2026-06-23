<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>AutoWash Pro - Địa Chỉ Liên Hệ</title>
        <%-- Chỉ dùng iter1.css, không cần home.css --%>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/iter1.css">
    </head>
    <body>

        <%-- ================================================================
             HEADER
             Nếu muốn dùng lại header chung: <%@ include file="common/header.jsp" %>
             Nhưng vì chưa có file đó → dùng thẳng HTML dưới đây
             ================================================================ --%>
        <header class="header">

            <%-- Logo + slogan --%>
            <div class="brand">
                <div class="logo">&#128663; AutoWash Pro</div>
                <div class="slogan">Sạch xe - Đẹp xe - An tâm mỗi ngày</div>
            </div>

            <%-- Navigation --%>
            <nav class="header-nav">
                <a href="${pageContext.request.contextPath}/pages/public-home.jsp">Giới Thiệu</a>
                <a href="${pageContext.request.contextPath}/pages/public-home.jsp#booking">Dịch Vụ</a>
                <a href="${pageContext.request.contextPath}/pages/public-home.jsp#booking">Đặt Lịch Nhanh</a>
                <a href="contact" class="nav-active">Liên Hệ</a>
                <a href="#">Tra Cứu Đặt Lịch</a>
            </nav>

            <%-- Nút Đăng Nhập / Đăng Ký --%>
            <div class="auth">
                <a href="${pageContext.request.contextPath}/pages/login.jsp" class="btn-outline">Đăng Nhập</a>
                <a href="${pageContext.request.contextPath}/pages/register.jsp" class="btn-primary">Đăng Ký</a>
            </div>

        </header>


        <%-- ================================================================
             HERO SECTION - Banner ảnh xe làm nền
             background-image đặt inline để dễ đổi ảnh sau này
             ================================================================ --%>
        <section class="hero"
                 style="background-image: url('${pageContext.request.contextPath}/assets/img/red_car_splash.jpg');">
            <div class="hero-box">
                <span class="badge">AutoWash Pro</span>
                <h1>Địa chỉ liên hệ</h1>
                <p>Nhanh chóng – Minh bạch – Chuyên nghiệp</p>
            </div>
        </section>


        <%-- ================================================================
             CONTACT INFO - 3 thẻ: Hotline | Địa chỉ | Giờ làm việc

     TODO Backend (nếu cần load động từ DB):
     - Tạo ContactServlet → forward sang contact.jsp với attribute
     - Ví dụ: request.setAttribute("branches", branchList);
     - Dùng JSTL: <c:forEach var="b" items="${branches}">
     ================================================================ --%>
        <section class="contact-info">

            <%-- Thẻ 1: Hotline --%>
            <div class="contact-card">
                <h2><span class="icon">&#128222;</span> Hotline</h2>
                <%--
                    TODO: Nếu số hotline lưu trong DB hoặc config:
                    <p>${config.hotline}</p>
                --%>
                <p>0899 318 999</p>
                <p>0899 318 999</p>
            </div>

            <%-- Thẻ 2: Địa chỉ các chi nhánh --%>
            <div class="contact-card">
                <h2><span class="icon">&#128205;</span> Địa chỉ</h2>
                <%--
                    TODO: Load từ DB bảng Branch
                    <c:forEach var="b" items="${branches}">
                        <p><strong>${b.code}:</strong> ${b.address}</p>
                    </c:forEach>
                --%>
                <p><strong>CN1:</strong> Số 95 Lê Thị Chợ, phường Phú Thuận, quận 7, TPHCM</p>
                <p><strong>CN2:</strong> 87 Bờ Bao Tân Thắng, phường Sơn Kỳ, quận Tân Phú, TPHCM</p>
                <p><strong>CN3:</strong> 77 Đường Đỗ Xuân Hợp, Phước Long B, quận 9, TP. Thủ Đức, TPHCM</p>
                <p><strong>CN4:</strong> 84 Cù Lao, P.2, quận Phú Nhuận, TPHCM</p>
            </div>

            <%-- Thẻ 3: Giờ làm việc --%>
            <div class="contact-card">
                <h2><span class="icon">&#128336;</span> Giờ làm việc</h2>
                <p>Thứ Hai - Chủ Nhật</p>
                <p>07:00 - 18:00</p>
            </div>

        </section>


        <%-- ================================================================
             FOOTER
             ================================================================ --%>
        <footer class="footer">
            By Group 2 &copy;2026 AutoWash – Hệ thống rửa xe và chăm sóc xe chuyên nghiệp
        </footer>

    </body>
</html>
