<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>AutoWash Pro - Sạch xe - Đẹp xe - An tâm mỗi ngày</title>
    <!-- Nhúng Font chữ Roboto -->
    <link href="https://fonts.googleapis.com/css2?family=Roboto:wght@300;400;500;700&display=swap" rel="stylesheet">
    <!-- Nhúng file CSS tự định nghĩa -->
    <link rel="stylesheet" href="home.css">
</head>
<body>

    <!-- ================= HEADER ================= -->
    <header class="main-header">
        <div class="header-container">
            <div class="logo-area">
                <!-- Tham chiếu verbatim logo (có thể thay bằng image_381f17.png nếu là logo) -->
                <img src="image_381f17.png" alt="AutoWash Pro Logo" class="logo-img">
                <div class="logo-text">
                    <span class="brand-name">AutoWash <span class="brand-pro">Pro</span></span>
                    <span class="brand-slogan">Sạch xe - Đẹp xe - An tâm mỗi ngày</span>
                </div>
            </div>
            <nav class="main-nav">
                <a href="#" class="nav-link active">Giới Thiệu</a>
                <a href="#" class="nav-link">Dịch Vụ</a>
                <a href="#" class="nav-link">Đặt Lịch Nhanh</a>
                <a href="#" class="nav-link">Liên Hệ</a>
                <a href="#" class="nav-link">Tra Cứu Đặt Lịch</a>
            </nav>
            <div class="auth-buttons">
                <button class="btn btn-outline">Đăng Nhập</button>
                <button class="btn btn-solid">Đăng Ký</button>
            </div>
        </div>
    </header>

    <!-- ================= HERO SECTION & BANNER ================= -->
    <section class="hero-section">
        <div class="hero-container">
            <div class="hero-content">
                <h1 class="hero-title">Rửa xe chuyên nghiệp<br><span class="highlight">Sạch từ ngoài – Sáng từ trong</span></h1>
                <p class="hero-subtitle">AutoWash Pro mang đến dịch vụ rửa xe hiện đại, nhanh chóng và tận tâm. Đặt lịch dễ dàng – Không chờ đợi – Phục vụ tận nơi.</p>
                <div class="hero-cta">
                    <button class="btn btn-solid btn-lg" onclick="scrollToBooking()">Đặt Lịch Ngay</button>
                    <button class="btn btn-outline btn-lg">Tra Cứu Đặt Lịch</button>
                </div>
                <div class="commitments">
                    <div class="commit-item">
                        <span class="commit-icon">🛡️</span>
                        <div>
                            <strong>An toàn cho xe</strong>
                            <p>Sản phẩm cao cấp</p>
                        </div>
                    </div>
                    <div class="commit-item">
                        <span class="commit-icon">⏱️</span>
                        <div>
                            <strong>Tiết kiệm thời gian</strong>
                            <p>Đặt lịch trong 2 phút</p>
                        </div>
                    </div>
                    <div class="commit-item">
                        <span class="commit-icon">🏅</span>
                        <div>
                            <strong>Chất lượng đảm bảo</strong>
                            <p>Quy trình Tiêu Chuẩn</p>
                        </div>
                    </div>
                    <div class="commit-item">
                        <span class="commit-icon">🎧</span>
                        <div>
                            <strong>Hỗ trợ tận tâm</strong>
                            <p>7:00 - 21:00 mỗi ngày</p>
                        </div>
                    </div>
                </div>
            </div>
            <div class="hero-image-wrapper">
                <!-- Tham chiếu hình ảnh chiếc xe đỏ đang rửa bằng bọt tuyết -->
                <img src="image_382279.jpg" alt="Professional Car Wash" class="hero-img-car">
            </div>
        </div>
    </section>

    <!-- ================= QUY TRÌNH 4 BƯỚC ================= -->
    <section class="process-section">
        <div class="section-badge">QUY TRÌNH LÀM VIỆC</div>
        <h2 class="section-title">Quy trình 4 bước đơn giản</h2>
        <p class="section-subtitle">Nhanh chóng – Minh bạch – Chuyên nghiệp</p>
        <hr class="title-divider">

        <div class="process-container" style="background-image: url('image_382242.png');">
            <div class="process-step">
                <div class="step-number">01</div>
                <div class="step-icon-circle">📅</div>
                <h3>Đặt lịch hẹn</h3>
                <p>Chọn gói dịch vụ, thời gian và địa điểm phù hợp</p>
            </div>
            <div class="process-step">
                <div class="step-number">02</div>
                <div class="step-icon-circle">🔍</div>
                <h3>Kiểm tra xe</h3>
                <p>Kỹ thuật viên kiểm tra xe</p>
            </div>
            <div class="process-step">
                <div class="step-number">03</div>
                <div class="step-icon-circle">🔫</div>
                <h3>Rửa và chăm sóc xe</h3>
                <p>Tiến hành rửa xe bằng thiết bị hiện đại và sản phẩm cao cấp</p>
            </div>
            <div class="process-step">
                <div class="step-number">04</div>
                <div class="step-icon-circle">✅</div>
                <h3>Kiểm tra và giao xe</h3>
                <p>Kiểm tra chất lượng và bàn giao xe sạch sẽ cho khách hàng</p>
            </div>
        </div>
    </section>

    <!-- ================= KHU VỰC ĐẶT LỊCH CHÍNH (6 BƯỚC SPA) ================= -->
    <section id="booking-section" class="booking-section">
        <div class="booking-header">
            <h2 class="section-title">GÓI COMBO RỬA & CHĂM SÓC XE</h2>
            <hr class="title-divider">
            <p class="section-subtitle">Hãy lựa chọn combo để tiết kiệm nhiều hơn</p>
        </div>

        <div class="booking-wizard-card">
            
            <!-- STEP 1: SELECT LOCATION -->
            <div id="step-1" class="wizard-step active">
                <div class="step-heading">
                    <div class="step-badge">1/6</div>
                    <div>
                        <h3>Select location</h3>
                        <p>Select Location Below</p>
                    </div>
                </div>
                <div class="grid-4-cols">
                    <div class="card-option" onclick="selectLocation('AutoWash Quận 2')">AutoWash Quận 2</div>
                    <div class="card-option" onclick="selectLocation('AutoWash Quận 9')">AutoWash Quận 9</div>
                    <div class="card-option" onclick="selectLocation('AutoWash GÒ VẤP')">AutoWash GÒ VẤP</div>
                    <div class="card-option" onclick="selectLocation('AutoWash Quận 7')">AutoWash Quận 7</div>
                </div>
            </div>

            <!-- STEP 2: VEHICLE TYPE -->
            <div id="step-2" class="wizard-step">
                <div class="step-heading">
                    <div class="step-badge">2/6</div>
                    <div>
                        <h3>Vehicle Type</h3>
                        <p>Select your vehicle type</p>
                    </div>
                </div>
                <div class="grid-4-cols">
                    <div class="card-option vehicle-card" onclick="selectVehicle('Small', 0)">
                        <img src="image_381f79.png" alt="Small Car">
                        <span>Small</span>
                    </div>
                    <div class="card-option vehicle-card" onclick="selectVehicle('Medium', 0)">
                        <img src="image_381f71.png" alt="Medium Car">
                        <span>Medium</span>
                    </div>
                    <div class="card-option vehicle-card" onclick="selectVehicle('Large', 0)">
                        <img src="image_381f53.png" alt="Large Car">
                        <span>Large</span>
                    </div>
                    <div class="card-option vehicle-card" onclick="selectVehicle('X-Large', 0)">
                        <!-- Giả định file hình ảnh xe cuối cùng tương ứng -->
                        <img src="image_382224.png" alt="X-Large Car">
                        <span>X-Large</span>
                    </div>
                </div>
                <button class="btn btn-back" onclick="prevStep(1)">Quay lại</button>
            </div>

            <!-- STEP 3: WASH PACKAGES -->
            <div id="step-3" class="wizard-step">
                <div class="step-heading">
                    <div class="step-badge">3/6</div>
                    <div>
                        <h3>Wash packages</h3>
                        <p>choose the best wash package for your vehicle.</p>
                    </div>
                </div>
                <div class="grid-3-cols">
                    <!-- COMBO 1 -->
                    <div class="combo-package-card">
                        <h4 class="combo-title">COMBO 1</h4>
                        <div class="combo-price">1499000<span>VND</span></div>
                        <div class="combo-time">⏱️ 4h 30min</div>
                        <ul class="combo-features">
                            <li>Rửa xe nhiều bước</li>
                            <li>Rửa gầm xe chi tiết</li>
                            <li>Hút bụi & lau dọn nội thất</li>
                            <li>Phủ dầu bảo vệ gầm</li>
                            <li>Vệ Sinh khoang Động cơ chi tiết</li>
                            <li>Khử mùi, diệt khuẩn bằng công nghệ Ozone</li>
                            <li>Tẩy keo & nhựa đường</li>
                            <li>Loại bỏ bụi sắt, kim loại trên xe</li>
                            <li>Khử trùng bề mặt nội thất ô tô bằng tia UVC</li>
                            <li>Dưỡng nhựa, ron của cao su</li>
                        </ul>
                        <button class="btn btn-solid w-100" onclick="selectPackage('COMBO 1', 1499000, '4h 30m')">Book Now</button>
                    </div>
                    <!-- COMBO 2 -->
                    <div class="combo-package-card">
                        <h4 class="combo-title">COMBO 2</h4>
                        <div class="combo-price">1799000<span>VND</span></div>
                        <div class="combo-time">⏱️ 3h</div>
                        <ul class="combo-features">
                            <li>Rửa xe nhiều bước</li>
                            <li>Rửa gầm xe chi tiết</li>
                            <li>Hút bụi & lau dọn nội thất</li>
                            <li>Phủ dầu bảo vệ gầm</li>
                            <li>Vệ Sinh nội thất xe tiêu chuẩn Super Clean</li>
                            <li>Khử mùi, diệt khuẩn bằng công nghệ Ozone</li>
                            <li>Tẩy keo & nhựa đường</li>
                            <li>Loại bỏ bụi sắt, kim loại trên xe</li>
                            <li>Khử trùng bề mặt nội thất ô tô bằng tia UVC</li>
                            <li>Dưỡng nhựa, ron của cao su</li>
                        </ul>
                        <button class="btn btn-solid w-100" onclick="selectPackage('COMBO 2', 1799000, '3h')">Book Now</button>
                    </div>
                    <!-- COMBO 3 -->
                    <div class="combo-package-card">
                        <h4 class="combo-title">COMBO 3</h4>
                        <div class="combo-price">2299000<span>VND</span></div>
                        <div class="combo-time">⏱️ 4h 30min</div>
                        <ul class="combo-features">
                            <li>Rửa xe nhiều bước</li>
                            <li>Rửa gầm xe chi tiết</li>
                            <li>Hút bụi & lau dọn nội thất</li>
                            <li>Phủ dầu bảo vệ gầm</li>
                            <li>Vệ Sinh nội thất xe tiêu chuẩn Super Clean</li>
                            <li>Vệ Sinh khoang Động cơ chi tiết</li>
                            <li>Khử mùi, diệt khuẩn bằng công nghệ Ozone</li>
                            <li>Tẩy keo & nhựa đường</li>
                            <li>Loại bỏ bụi sắt, kim loại trên xe</li>
                            <li>Khử trùng bề mặt nội thất ô tô bằng tia UVC</li>
                            <li>Dưỡng nhựa, ron của cao su</li>
                        </ul>
                        <button class="btn btn-solid w-100" onclick="selectPackage('COMBO 3', 2299000, '4h 30m')">Book Now</button>
                    </div>
                </div>
                <button class="btn btn-back" onclick="prevStep(2)">Quay lại</button>
            </div>

            <!-- STEP 4: SERVICE SELECTION -->
            <div id="step-4" class="wizard-step">
                <div class="step-heading">
                    <div class="step-badge">4/6</div>
                    <div>
                        <h3>Service selection</h3>
                        <p>choose available service form the lists below.</p>
                    </div>
                </div>
                
                <div class="services-list-container">
                    <!-- Dịch vụ 1 -->
                    <div class="service-row-item">
                        <div class="service-info-col">
                            <strong>Phủ gầm xe ô tô chống gỉ, hạn chế ồn</strong>
                            <span class="more-link">more....</span>
                        </div>
                        <div class="service-time-col">⏱️ 1h</div>
                        <div class="service-price-col">250,000VND</div>
                        <div><button class="btn btn-outline-select" onclick="toggleExtraService(this, 'Phủ gầm xe', 250000)">SELECT</button></div>
                    </div>
                    <!-- Dịch vụ 2 (Bản mở rộng details mẫu) -->
                    <div class="service-row-item expanded">
                        <div class="service-info-col">
                            <strong>Rửa xe nhiều bước</strong> <span class="more-link">less....</span>
                            <div class="service-detail-text">
                                + Tiếp nhận xe và chuẩn bị dụng cụ + Khử trùng, diệt khuẩn bề mặt nội thất ô tô bằng công nghệ tia UV-C cao cấp...
                            </div>
                        </div>
                        <div class="service-time-col">⏱️ 1h</div>
                        <div class="service-price-col">250,000VND</div>
                        <div><button class="btn btn-outline-select selected-btn" onclick="toggleExtraService(this, 'Rửa xe nhiều bước', 250000)">SELECT</button></div>
                    </div>
                    <!-- Dịch vụ 3 -->
                    <div class="service-row-item">
                        <div class="service-info-col">
                            <strong>Rửa gầm xe chi tiết</strong><span class="more-link">more....</span>
                        </div>
                        <div class="service-time-col">⏱️ 1h</div>
                        <div class="service-price-col">250,000VND</div>
                        <div><button class="btn btn-outline-select" onclick="toggleExtraService(this, 'Rửa gầm chi tiết', 250000)">SELECT</button></div>
                    </div>
                </div>

                <div class="wizard-actions">
                    <button class="btn btn-back" onclick="prevStep(3)">Quay lại</button>
                    <button class="btn btn-solid" onclick="goToStep(5)">Tiếp tục</button>
                </div>
            </div>

            <!-- STEP 5: SELECT DATE & TIME -->
            <div id="step-5" class="wizard-step">
                <div class="step-heading">
                    <div class="step-badge">5/6</div>
                    <div>
                        <h3>Select date and time</h3>
                        <p>select date and time for your appointment</p>
                    </div>
                </div>

                <div class="calendar-wrapper">
                    <div class="calendar-month-header">
                        <button class="cal-nav-btn">←</button>
                        <span>Tháng 6 2026</span>
                        <button class="cal-nav-btn">→</button>
                    </div>
                    
                    <div class="calendar-grid-timeline">
                        <!-- Cột Ngày 10 -->
                        <div class="calendar-column">
                            <div class="day-header active-day">10 <span>T4</span></div>
                            <div class="time-slots">
                                <button onclick="selectDateTime('10/06', '07:30')">07:30</button>
                                <button onclick="selectDateTime('10/06', '08:00')">08:00</button>
                                <button onclick="selectDateTime('10/06', '08:30')">08:30</button>
                                <button onclick="selectDateTime('10/06', '09:00')">09:00</button>
                                <div class="more-slot">More...</div>
                            </div>
                        </div>
                        <!-- Cột Ngày 11 -->
                        <div class="calendar-column">
                            <div class="day-header">11 <span>T5</span></div>
                            <div class="time-slots">
                                <button onclick="selectDateTime('11/06', '07:30')">07:30</button>
                                <button onclick="selectDateTime('11/06', '08:00')">08:00</button>
                                <button onclick="selectDateTime('11/06', '08:30')">08:30</button>
                                <button onclick="selectDateTime('11/06', '09:00')">09:00</button>
                                <div class="more-slot">More...</div>
                            </div>
                        </div>
                        <!-- Cột Ngày 12 -->
                        <div class="calendar-column">
                            <div class="day-header">12 <span>T6</span></div>
                            <div class="time-slots">
                                <button onclick="selectDateTime('12/06', '07:30')">07:30</button>
                                <button onclick="selectDateTime('12/06', '08:00')">08:00</button>
                                <button onclick="selectDateTime('12/06', '08:30')">08:30</button>
                                <button onclick="selectDateTime('12/06', '09:00')">09:00</button>
                                <div class="more-slot">More...</div>
                            </div>
                        </div>
                    </div>
                </div>
                <button class="btn btn-back" onclick="prevStep(4)">Quay lại</button>
            </div>

            <!-- STEP 6: BOOKING SUMMARY & DETAILS -->
            <div id="step-6" class="wizard-step">
                <div class="step-heading">
                    <div class="step-badge">5/6</div> <!-- Theo đúng text hiển thị trong ảnh mẫu UI thực tế -->
                    <div>
                        <h3>Booking summary</h3>
                        <p>Enter your contact details and review your boking</p>
                    </div>
                </div>

                <!-- Thẻ tóm tắt phía trên -->
                <div class="summary-top-cards">
                    <div class="sum-box">
                        <span class="sum-icon">📅</span>
                        <div>
                            <span class="sum-val" id="sum-date">?</span>
                            <p>Your Appointment Date</p>
                        </div>
                    </div>
                    <div class="sum-box">
                        <span class="sum-icon">⏱️</span>
                        <div>
                            <span class="sum-val" id="sum-time">?</span>
                            <p>Your Appointment Time</p>
                        </div>
                    </div>
                    <div class="sum-box">
                        <span class="sum-icon">⏳</span>
                        <div>
                            <span class="sum-val" id="sum-duration">0 h 0 min</span>
                            <p>Duration</p>
                        </div>
                    </div>
                    <div class="sum-box">
                        <span class="sum-icon">✔️</span>
                        <div>
                            <span class="sum-val" id="sum-total">0 vnd</span>
                            <p>Total Price</p>
                        </div>
                    </div>
                </div>

                <!-- Form điền thông tin -->
                <div class="summary-form-container">
                    <div class="form-row-2">
                        <div class="form-group">
                            <label>First name *</label>
                            <input type="text" id="cust-fname" value="Nhat">
                        </div>
                        <div class="form-group">
                            <label>Last name *</label>
                            <input type="text" id="cust-lname" value="Hoang Minh">
                        </div>
                    </div>
                    <div class="form-group">
                        <label>Street *</label>
                        <input type="text" id="cust-street">
                    </div>
                    <div class="form-row-2">
                        <div class="form-group">
                            <label>Your email *</label>
                            <input type="email" id="cust-email">
                        </div>
                        <div class="form-group">
                            <label>Your Number *</label>
                            <input type="text" id="cust-phone">
                        </div>
                    </div>
                    <div class="form-group">
                        <label>Vehicle Make and Model *</label>
                        <input type="text" id="cust-vehicle-model" value="Tesla Model 3">
                    </div>
                    <div class="form-group">
                        <label>Message*</label>
                        <textarea id="cust-message" rows="3"></textarea>
                    </div>
                    <div class="form-group">
                        <label>Payment type</label>
                        <select id="cust-payment">
                            <option value="Cash">Cash</option>
                            <option value="Card">Card</option>
                        </select>
                    </div>
                </div>

                <div class="summary-footer-notice">
                    Quý khách vui lòng kiểm tra email để nhận thông tin. VinaWash có thể gọi điện xác nhận lịch hẹn nếu cần thiết.<br>
                    <strong>❤️Chúc bạn một ngày tốt lành❤️</strong>
                </div>

                <div class="text-center" style="margin-top: 20px;">
                    <button class="btn btn-solid btn-lg" onclick="submitBookingFinal()">Confirm Booking</button>
                </div>
                <button class="btn btn-back" onclick="prevStep(5)" style="margin-top: 20px;">Quay lại</button>
            </div>

        </div>
    </section>

    <!-- ================= SECTION GIỚI THIỆU LỢI ÍCH CẠNH TRANH ================= -->
    <section class="benefits-section">
        <div class="benefits-container">
            <div class="benefits-img-side">
                <!-- Tham chiếu hình ảnh anh kỹ thuật viên đang cười rạng rỡ Lau Xe -->
                <img src="image_381f35.jpg" alt="Our Quality Team" class="technician-img">
            </div>
            <div class="benefits-text-side">
                <div class="benefit-block">
                    <h3>Chất Lượng</h3>
                    <p>Chất lượng dịch vụ là mục tiêu hướng đến của AutoWash trong việc cung cấp dịch vụ rửa xe và chăm sóc xe chuyên nghiệp.</p>
                </div>
                <div class="benefit-block">
                    <h3>Tiện Lợi</h3>
                    <p>Với hệ thống rửa xe tự động hiệu quả và chuyên nghiệp nhất Việt Nam. Chúng tôi tự tin cung cấp dịch vụ rửa xe nhanh nhất cho khách hàng, cũng như rút ngắn thời gian detailing theo xu hướng thế giới như "quick detailing" mà nước ngoài đang hướng tới.</p>
                </div>
                <div class="benefit-block">
                    <h3>Chất Lượng</h3>
                    <p>Các nhân viên rửa xe và detailers của AutoWash được đào tạo những kỹ năng trong nghề với nhiều cập nhật kiến thức mới nhất. Ngoài ra, thân thiện, vui vẻ của nhân viên AutoWash đối với khách hàng sẽ mang đến cho bạn những trải nghiệm tuyệt vời nhất.</p>
                </div>
                <div class="benefit-block">
                    <h3>Giá Trị Dịch Vụ</h3>
                    <p>Chúng tôi cung cấp rất nhiều dịch vụ đáp ứng nhu cầu của khách hàng với giá cả phù hợp. Ngoài ra, chúng tôi còn cung cấp rất nhiều combo rửa xe và chăm sóc xe nhằm mang đến giá trị dịch vụ lớn nhất cho quý khách.</p>
                </div>
            </div>
        </div>
    </section>

    <!-- ================= BANNER ĐĂNG KÝ THÀNH VIÊN TÍCH ĐIỂM ================= -->
    <section class="loyalty-section">
        <div class="loyalty-container">
            <div class="loyalty-info">
                <h2>Đặt lịch không cần tài khoản -<br><span class="highlight-cyan">Nhưng đăng ký để nhận nhiều quyền lợi hơn</span></h2>
                <p class="loyalty-desc">Khách vãng lai vẫn có thể đặt lịch nhanh chóng. Đăng ký tài khoản để trải nghiệm nhiều tiện ích và ưu đãi thiết thực, mang lại giá trị lâu dài cho bạn.</p>
                
                <div class="loyalty-badge-tag">Khách có thể đặt lịch nhanh</div>
                
                <div class="benefits-mini-grid">
                    <div class="mini-item">
                        <strong>Tích điểm sau mỗi lần rửa</strong>
                        <p>Tích lũy điểm và đổi quà hoặc giảm giá hấp dẫn</p>
                    </div>
                    <div class="mini-item">
                        <strong>Giảm giá theo hạng thành viên</strong>
                        <p>Càng lên hạng cao, ưu đãi càng lớn</p>
                    </div>
                    <div class="mini-item">
                        <strong>Lưu xe và đặt lịch nhanh hơn</strong>
                        <p>Lưu thông tin xe và địa điểm đặt lịch trong vài giây</p>
                    </div>
                    <div class="mini-item">
                        <strong>Nhận ưu đãi & thông báo cá nhân hóa</strong>
                        <p>Ưu đãi phù hợp, đúng thời điểm bạn cần</p>
                    </div>
                </div>
                <div class="loyalty-actions">
                    <button class="btn btn-solid">Đăng ký tài khoản</button>
                    <button class="btn btn-outline" onclick="scrollToBooking()">Đặt lịch ngay</button>
                </div>
            </div>
            
            <!-- Mô phỏng app UI thành viên bên phải -->
            <div class="mockup-app-card">
                <div class="user-profile-header">
                    <div class="avatar-circle">👤</div>
                    <div>
                        <p class="greeting">Chào Mừng,</p>
                        <h4 class="profile-name">Như Phượng</h4>
                    </div>
                    <div class="rank-badge">Hạng Gold</div>
                </div>
                <div class="points-card">
                    <p>Điểm hiện có</p>
                    <h3>1.280 <span>điểm</span></h3>
                    <div class="progress-bar-container">
                        <div class="progress-fill" style="width: 65%;"></div>
                    </div>
                    <div class="progress-text">
                        <span>Còn 720 điểm để lên Hạng Platinum</span>
                        <span>2.000 điểm</span>
                    </div>
                </div>
                <div class="coupon-box">
                    <div class="coupon-icon">🎟️</div>
                    <div class="coupon-details">
                        <h5>Giảm 15%</h5>
                        <p>Cho dịch vụ combo 1</p>
                        <span class="expiry">HSD: 30/7/2026</span>
                    </div>
                    <span class="arrow-next">→</span>
                </div>
                <div class="my-car-section">
                    <p class="section-label">Xe của tôi</p>
                    <div class="car-card-item">
                        <span class="car-icon">🚗</span>
                        <div>
                            <strong>Toyota Camry</strong>
                            <p class="car-plate">30F-11111 <span class="badge-default">Mặc định</span></p>
                        </div>
                        <span class="arrow-next">→</span>
                    </div>
                </div>
                <button class="quick-book-app-btn" onclick="scrollToBooking()"><span>➕</span> Đặt lịch nhanh <span>→</span></button>
            </div>
        </div>
    </section>

    <!-- ================= FOOTER THÔNG TIN LIÊN HỆ ================= -->
    <footer class="main-footer">
        <div class="footer-grid">
            <div class="footer-col">
                <div class="footer-icon-title">📞 <span>Hotline</span></div>
                <p class="tel-link">0999318999</p>
                <p class="tel-link">0999318999</p>
            </div>
            <div class="footer-col">
                <div class="footer-icon-title">🗺️ <span>Địa chỉ</span></div>
                <ul class="address-list">
                    <li><strong>CN1:</strong> Số 95 Lê Thị Chợ, phường Phú Thuận, quận 7, TPHCM</li>
                    <li><strong>CN2:</strong> 87 Bờ Bao Tân Thắng, phường Sơn Kỳ, quận Tân Phú, TPHCM</li>
                    <li><strong>CN3:</strong> 77 Đường Đỗ Xuân Hợp, Phước Long B, quận 9, TP. Thủ Đức, TPHCM</li>
                    <li><strong>CN4:</strong> 84 Cù Lao, P.2, quận Phú Nhuận, TPHCM</li>
                </ul>
            </div>
            <div class="footer-col">
                <div class="footer-icon-title">🕒 <span>Giờ làm việc</span></div>
                <p>Thứ Hai – Chủ Nhật: 7:00 – 18:00</p>
            </div>
        </div>
    </footer>

    <!-- ================= CORE LOGIC JAVASCRIPT ================= -->
    <script>
        // Khởi tạo Object global lưu giữ toàn bộ thông tin đặt lịch
        const bookingState = {
            location: null,
            vehicleType: null,
            washPackage: null,
            packagePrice: 0,
            duration: '0 h 0 min',
            extraServices: [],
            extraServicesPrice: 0,
            appointmentDate: null,
            appointmentTime: null,
            totalPrice: 0
        };

        // Điều hướng Step ẩn hiện
        function goToStep(stepNum) {
            // Ẩn tất cả các step
            document.querySelectorAll('.wizard-step').forEach(step => {
                step.classList.remove('active');
            });
            // Hiển thị step mong muốn
            const nextStep = document.getElementById('step-' + stepNum);
            if(nextStep) {
                nextStep.classList.add('active');
            }
            
            // Nếu nhảy đến bước 6, tiến hành render dữ liệu tóm tắt lên giao diện
            if(stepNum === 6) {
                renderSummary();
            }
        }

        function prevStep(prevNum) {
            goToStep(prevNum);
        }

        function scrollToBooking() {
            document.getElementById('booking-section').scrollIntoView({ behavior: 'smooth' });
        }

        // Logic Xử lý Chọn Bước 1: Location
        function selectLocation(locName) {
            bookingState.location = locName;
            // Highlight cấu trúc card active
            event.currentTarget.parentElement.querySelectorAll('.card-option').forEach(el => el.classList.remove('selected'));
            event.currentTarget.classList.add('selected');
            
            setTimeout(() => goToStep(2), 250);
        }

        // Logic Xử lý Chọn Bước 2: Vehicle Type
        function selectVehicle(vType) {
            bookingState.vehicleType = vType;
            event.currentTarget.parentElement.querySelectorAll('.card-option').forEach(el => el.classList.remove('selected'));
            event.currentTarget.classList.add('selected');
            
            setTimeout(() => goToStep(3), 250);
        }

        // Logic Xử lý Chọn Bước 3: Gói Wash Package
        function selectPackage(pName, price, durationStr) {
            bookingState.washPackage = pName;
            bookingState.packagePrice = price;
            bookingState.duration = durationStr;
            calculateTotal();
            
            goToStep(4);
        }

        // Logic Xử lý Chọn Bước 4: Dịch vụ bổ sung thêm (Chọn được nhiều cái)
        function toggleExtraService(buttonEl, serviceName, price) {
            const index = bookingState.extraServices.findIndex(item => item.name === serviceName);
            
            if(index > -1) {
                // Đã có thì xóa đi
                bookingState.extraServices.splice(index, 1);
                bookingState.extraServicesPrice -= price;
                buttonEl.classList.remove('selected-btn');
                buttonEl.textContent = "SELECT";
            } else {
                // Chưa có thì đẩy vào mảng
                bookingState.extraServices.push({name: serviceName, price: price});
                bookingState.extraServicesPrice += price;
                buttonEl.classList.add('selected-btn');
                buttonEl.textContent = "SELECTED";
            }
            calculateTotal();
        }

        // Logic Xử lý Chọn Bước 5: Ngày giờ cụ thể
        function selectDateTime(dateStr, timeStr) {
            bookingState.appointmentDate = dateStr;
            bookingState.appointmentTime = timeStr;
            
            goToStep(6);
        }

        // Hàm tính toán tổng tiền tự động
        function calculateTotal() {
            bookingState.totalPrice = bookingState.packagePrice + bookingState.extraServicesPrice;
        }

        // Đổ dữ liệu ra Step 6 Summary
        function renderSummary() {
            document.getElementById('sum-date').textContent = bookingState.appointmentDate ? bookingState.appointmentDate + "/2026" : '?';
            document.getElementById('sum-time').textContent = bookingState.appointmentTime ? bookingState.appointmentTime : '?';
            document.getElementById('sum-duration').textContent = bookingState.duration;
            document.getElementById('sum-total').textContent = bookingState.totalPrice.toLocaleString('vi-VN') + " vnd";
        }

        // Gửi dữ liệu qua API hoặc Form Submit cuối cùng
        function submitBookingFinal() {
            // Đọc thông tin từ Form
            const customer = {
                firstName: document.getElementById('cust-fname').value,
                lastName: document.getElementById('cust-lname').value,
                street: document.getElementById('cust-street').value,
                email: document.getElementById('cust-email').value,
                phone: document.getElementById('cust-phone').value,
                carModel: document.getElementById('cust-vehicle-model').value,
                message: document.getElementById('cust-message').value,
                payment: document.getElementById('cust-payment').value
            };

            const fullPayload = {
                bookingDetails: bookingState,
                customerDetails: customer
            };

            console.log("DỮ LIỆU ĐẶT LỊCH GỬI LÊN SERVER: ", fullPayload);
            alert("Xác nhận thành công! Hệ thống đang xử lý đơn đặt lịch của bạn.");
            
            // Bạn có thể tích hợp AJAX Fetch tại đây gửi về Java Servlet Controller:
            /*
            fetch('/api/booking', {
                method: 'POST',
                headers: {'Content-Type': 'application/json'},
                body: JSON.stringify(fullPayload)
            }).then(res => res.json()).then(data => {...});
            */
        }
    </script>
</body>
</html>