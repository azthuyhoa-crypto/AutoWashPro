let bookingData = {
    location: '',
    vehicle: '',
    combo: '',
    date: ''
};

function selectAndNext(key, value) {
    bookingData[key] = value;
    // Logic ẩn step hiện tại, hiện step tiếp theo
    const currentStep = document.querySelector('.step[style*="display: block"]');
    currentStep.style.display = 'none';

    // Tìm step tiếp theo dựa trên logic của bạn
    // Ví dụ: if (key === 'location') hiện step-2...
}