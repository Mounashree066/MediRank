const BASE_URL = 'http://localhost:8081/api';

// Auth APIs
async function registerUser(data) {
    const response = await fetch(`${BASE_URL}/auth/register`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(data)
    });
    return response.json();
}

async function loginUser(data) {
    const response = await fetch(`${BASE_URL}/auth/login`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(data)
    });
    return response.json();
}

// Hospital APIs
async function searchHospitals(state, disease) {
    let url = `${BASE_URL}/hospitals/search?state=${state}`;
    if (disease) url += `&disease=${disease}`;
    const response = await fetch(url);
    return response.json();
}

async function getRankedHospitals() {
    const response = await fetch(`${BASE_URL}/hospitals/ranked`);
    return response.json();
}

async function getHospitalById(id) {
    const response = await fetch(`${BASE_URL}/hospitals/${id}`);
    return response.json();
}

async function addHospital(data) {
    const token = localStorage.getItem('token');
    const response = await fetch(`${BASE_URL}/hospitals/add`, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
            'Authorization': `Bearer ${token}`
        },
        body: JSON.stringify(data)
    });
    return response.json();
}

// Disease APIs
async function getAllDiseases() {
    const response = await fetch(`${BASE_URL}/diseases/all`);
    return response.json();
}

// Doctor APIs
async function getDoctorsByHospital(hospitalId) {
    const token = localStorage.getItem('token');
    const response = await fetch(
        `${BASE_URL}/doctors/hospital/${hospitalId}`, {
        headers: { 'Authorization': `Bearer ${token}` }
    });
    return response.json();
}

async function addDoctor(data) {
    const token = localStorage.getItem('token');
    const response = await fetch(`${BASE_URL}/doctors/add`, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
            'Authorization': `Bearer ${token}`
        },
        body: JSON.stringify(data)
    });
    return response.json();
}

// Appointment APIs
async function bookAppointment(data) {
    const token = localStorage.getItem('token');
    const response = await fetch(`${BASE_URL}/appointments/book`, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
            'Authorization': `Bearer ${token}`
        },
        body: JSON.stringify(data)
    });
    return response.json();
}

async function getMyAppointments(patientId) {
    const token = localStorage.getItem('token');
    const response = await fetch(
        `${BASE_URL}/appointments/patient/${patientId}`, {
        headers: { 'Authorization': `Bearer ${token}` }
    });
    return response.json();
}

// Review APIs
async function addReview(data) {
    const token = localStorage.getItem('token');
    const response = await fetch(`${BASE_URL}/reviews/add`, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
            'Authorization': `Bearer ${token}`
        },
        body: JSON.stringify(data)
    });
    return response.json();
}

async function getReviewsByHospital(hospitalId) {
    const response = await fetch(
        `${BASE_URL}/reviews/hospital/${hospitalId}`);
    return response.json();
}

// Bed APIs
async function getBedsByHospital(hospitalId) {
    const response = await fetch(
        `${BASE_URL}/beds/hospital/${hospitalId}`);
    return response.json();
}

// Helper functions
function saveUserToStorage(data) {
    localStorage.setItem('token', data.token);
    localStorage.setItem('userEmail', data.email);
    localStorage.setItem('userName', data.name);
    localStorage.setItem('userRole', data.role);
    if (data.userId) {
        localStorage.setItem('userId', data.userId);
    }
}

function getUserFromStorage() {
    return {
        token: localStorage.getItem('token'),
        email: localStorage.getItem('userEmail'),
        name: localStorage.getItem('userName'),
        role: localStorage.getItem('userRole')
    };
}

function isLoggedIn() {
    return localStorage.getItem('token') !== null;
}

function logout() {
    localStorage.clear();
    window.location.href = 'index.html';
}

function requireLogin() {
    if (!isLoggedIn()) {
        window.location.href = 'login.html';
        return false;
    }
    return true;
}