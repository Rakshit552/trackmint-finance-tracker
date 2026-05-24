const BASE_URL = "http://localhost:8080/users";

// ================= REGISTER =================
async function registerUser() {

    const user = {
        fullName: document.getElementById("fullName").value.trim(),
        email: document.getElementById("email").value.trim(),
        password: document.getElementById("password").value.trim()
    };

    const response = await fetch(`${BASE_URL}/register`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(user)
    });

    if(response.ok){
        alert("Registration Successful");
        window.location.href = "login.html";
    } else {
        alert("Registration Failed");
    }
}

// ================= LOGIN =================
async function loginUser() {

    const user = {
        email: document.getElementById("loginEmail").value.trim(),
        password: document.getElementById("loginPassword").value.trim()
    };

    const response = await fetch(`${BASE_URL}/login`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(user)
    });

    const data = await response.json();

    // 🔥 CORRECT CHECK
    if(data && data.id){

        localStorage.setItem("user", JSON.stringify(data));
        localStorage.setItem("userId", data.id);
        localStorage.setItem("loggedIn", "true");

        alert("Login Successful");
        window.location.href = "dashboard.html";

    } else {
        alert("Invalid email or password");
    }
}

// ================= DASHBOARD =================
// async function loadDashboard() {

//     if(localStorage.getItem("loggedIn") !== "true"){
//         window.location.href = "login.html";
//         return;
//     }

//     const user = JSON.parse(localStorage.getItem("user"));
//     const userId = localStorage.getItem("userId");

//     if(user){
//         document.querySelector("h1").innerText =
//             `Welcome ${user.fullName} 👋`;
//     }

//     // ✅ FIXED API (user-based)
//     const response = await fetch(
//         `http://localhost:8080/dashboard/summary/${userId}`
//     );

//     const data = await response.json();

//     document.getElementById("totalIncome").innerText = "₹" + data.totalIncome;
//     document.getElementById("totalExpense").innerText = "₹" + data.totalExpense;
//     document.getElementById("balance").innerText = "₹" + data.balance;

//     const ctx = document.getElementById('financeChart');

//     new Chart(ctx, {
//         type: 'pie',
//         data: {
//             labels: ['Income', 'Expense'],
//             datasets: [{
//                 data: [data.totalIncome, data.totalExpense],
//                 borderWidth: 1,
//                 hoverOffset: 20
//             }]
//         }
//     });

//     loadRecentTransactions();
// }

async function loadDashboard() {

    if(localStorage.getItem("loggedIn") !== "true"){
        window.location.href = "login.html";
        return;
    }

    const user = JSON.parse(localStorage.getItem("user"));
    const userId = localStorage.getItem("userId");

    if(user){
        document.querySelector("h1").innerText =
            `Welcome ${user.fullName}`;
    }

    // Dashboard summary
    const response = await fetch(
        `http://localhost:8080/dashboard/summary/${userId}`
    );

    const data = await response.json();

    document.getElementById("totalIncome").innerText =
        "₹" + data.totalIncome;

    document.getElementById("totalExpense").innerText =
        "₹" + data.totalExpense;

    document.getElementById("balance").innerText =
        "₹" + data.balance;


    // ---------------- BUDGET SECTION ----------------
    const budgetResponse = await fetch(
        `http://localhost:8080/budget/get/${userId}`
    );

    const budgetData = await budgetResponse.json();

    if(budgetData){

        document.getElementById("budgetAmount").innerText =
            "₹" + budgetData.amount;

        let remaining = budgetData.amount - data.totalExpense;

        if(remaining >= 0){
            document.getElementById("remainingBudget").innerText =
                "₹" + remaining;
        } else {
             let exceeded = Math.abs(remaining);

    document.getElementById("remainingBudget").innerText =
        "Exceeded by ₹" + exceeded;
        }
    }
    else{
        document.getElementById("budgetAmount").innerText =
            "Not Set";

        document.getElementById("remainingBudget").innerText =
            "Not Set";
    }


    // ---------------- CHART ----------------
    const ctx = document.getElementById('financeChart');

    new Chart(ctx, {
        type: 'pie',
        data: {
            labels: ['Income', 'Expense'],
            datasets: [{
                data: [data.totalIncome, data.totalExpense],
                backgroundColor: [
                    "#00E396",
                    "#FF4560"
                ],
                borderWidth: 0
            }]
        }
    });


    const categoryResponse = await fetch(
    `http://localhost:8080/expense/category-summary/${userId}`
);

const categoryData = await categoryResponse.json();

let labels = [];
let amounts = [];

categoryData.forEach(item => {
    labels.push(item[0]);
    amounts.push(item[1]);
});

const ctx2 = document.getElementById('categoryChart');

new Chart(ctx2, {
    type: 'doughnut',
    data: {
        labels: labels,
        datasets: [{
            data: amounts,
            backgroundColor: [
"#4F46E5",
"#7C3AED",
"#0EA5E9",
"#10B981",
"#F97316",
"#E11D48"
]
        }]
    }
});

    loadRecentTransactions();
}

// ================= RECENT TRANSACTIONS =================
async function loadRecentTransactions(){

    const userId = localStorage.getItem("userId");

    const incomeResponse = await fetch(`http://localhost:8080/income/all/${userId}`);
    const expenseResponse = await fetch(`http://localhost:8080/expense/all/${userId}`);

    const incomes = await incomeResponse.json();
    const expenses = await expenseResponse.json();

    let html = "";

    incomes.slice(-3).reverse().forEach(income => {
        html += `
        <div class="transaction income">
            + ${income.source} - ₹${income.amount}
        </div>`;
    });

    expenses.slice(-3).reverse().forEach(expense => {
        html += `
        <div class="transaction expense">
            - ${expense.category} - ₹${expense.amount}
        </div>`;
    });

    document.getElementById("recentTransactions").innerHTML = html;
}

// AUTO LOAD DASHBOARD
if(window.location.pathname.includes("dashboard.html")){
    loadDashboard();
}

// ================= ADD INCOME =================
async function addIncome(){

    const userId = localStorage.getItem("userId");

    const income = {
        amount: document.getElementById("incomeAmount").value,
        source: document.getElementById("source").value,
        description: document.getElementById("incomeDescription").value
    };

    await fetch(`http://localhost:8080/income/add/${userId}`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(income)
    });

    alert("Income Added Successfully");
    window.location.href = "dashboard.html";
}

// ================= ADD EXPENSE =================
async function addExpense(){

    const userId = localStorage.getItem("userId");

    const expense = {
        amount: document.getElementById("expenseAmount").value,
        category: document.getElementById("category").value,
        description: document.getElementById("expenseDescription").value
    };

    const response = await fetch(`http://localhost:8080/expense/add/${userId}`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(expense)
    });

    if(response.ok){
        alert("Expense Added Successfully");
        window.location.href = "dashboard.html";
    } else {
        alert("Error adding expense");
    }
}

// ================= INCOME HISTORY =================
async function loadIncomeHistory(){

    const userId = localStorage.getItem("userId");

    const response = await fetch(`http://localhost:8080/income/all/${userId}`);
    const data = await response.json();

    let table = "";

    data.forEach(income => {
        table += `
        <tr>
            <td>${new Date(income.date).toLocaleDateString()}</td>
            <td>₹${income.amount}</td>
            <td>${income.source}</td>
            <td>${income.description}</td>
            <td>
                <button onclick="deleteIncome(${income.id})">Delete</button>
            </td>
        </tr>`;
    });

    document.getElementById("incomeTable").innerHTML = table;
}

// ================= EXPENSE HISTORY =================
async function loadExpenseHistory(){

    const userId = localStorage.getItem("userId");

    const response = await fetch(`http://localhost:8080/expense/all/${userId}`);
    const data = await response.json();

    let table = "";

    data.forEach(expense => {
        table += `
        <tr>
            <td>${new Date(expense.date).toLocaleDateString()}</td>
            <td>₹${expense.amount}</td>
            <td>${expense.category}</td>
            <td>${expense.description}</td>
            <td>
                <button onclick="deleteExpense(${expense.id})">Delete</button>
            </td>
        </tr>`;
    });

    document.getElementById("expenseTable").innerHTML = table;
}

// ================= LOGOUT =================
function logout() {
    localStorage.removeItem("user");
    localStorage.removeItem("userId");
    localStorage.removeItem("loggedIn");

    alert("Logged out successfully!");
    window.location.href = "index.html";
}

if(window.location.pathname.includes("income-history.html")){
    loadIncomeHistory();
}

if(window.location.pathname.includes("expense-history.html")){
    loadExpenseHistory();
}


// function searchIncome(){

//     let input = document.getElementById("searchIncome").value.toLowerCase();
//     let rows = document.querySelectorAll("#incomeTable tr");

//     rows.forEach(row => {
//         let source = row.cells[2].innerText.toLowerCase();

//         if(source.includes(input)){
//             row.style.display = "";
//         } else {
//             row.style.display = "none";
//         }
//     });
// }

function searchIncome(){

    let input = document.getElementById("searchIncome").value.toLowerCase();
    let rows = document.querySelectorAll("#incomeTable tr");

    let total = 0;

    rows.forEach(row => {

        let source = row.cells[2].innerText.toLowerCase();
        let amount = parseFloat(row.cells[1].innerText.replace("₹","")) || 0;

        if(source.includes(input)){
            row.style.display = "";
            total += amount;
        } else {
            row.style.display = "none";
        }
    });

    document.getElementById("incomeTotalBox").innerText =
        input
        ? `Total Income (${input}): ₹${total}`
        : "";
}



// function searchExpense(){

//     let input = document.getElementById("searchCategory").value.toLowerCase();
//     let rows = document.querySelectorAll("#expenseTable tr");

//     rows.forEach(row => {

//         // Category is in 3rd column (index 2)
//         let category = row.cells[2].innerText.toLowerCase();

//         if(category.includes(input)){
//             row.style.display = "";
//         } else {
//             row.style.display = "none";
//         }
//     });
// }

function searchExpense(){

    let input = document.getElementById("searchCategory").value.toLowerCase();
    let rows = document.querySelectorAll("#expenseTable tr");

    let total = 0;

    rows.forEach(row => {

        let category = row.cells[2].innerText.toLowerCase();
        let amount = parseFloat(row.cells[1].innerText.replace("₹","")) || 0;

        if(category.includes(input)){
            row.style.display = "";
            total += amount;
        } else {
            row.style.display = "none";
        }
    });

    document.getElementById("expenseTotalBox").innerText =
        input
        ? `Total Expense (${input}): ₹${total}`
        : "";
}

async function deleteExpense(id) {
    try {
        const response = await fetch(`http://localhost:8080/expense/delete/${id}`, {
            method: "DELETE"
        });

        if(response.ok){
            alert("Expense deleted successfully");
            
            // reload table
            loadExpenseHistory();
        } else {
            alert("Failed to delete expense");
        }

    } catch(error){
        console.log(error);
        alert("Something went wrong");
    }
}

async function deleteIncome(id) {
    try {
        const response = await fetch(`http://localhost:8080/income/delete/${id}`, {
            method: "DELETE"
        });

        if(response.ok){
            alert("Income deleted successfully");
            
            // reload table
            loadIncomeHistory();
        } else {
            alert("Failed to delete income");
        }

    } catch(error){
        console.log(error);
        alert("Something went wrong");
    }
}

async function setBudget(){

    const userId = localStorage.getItem("userId");
    const amount = document.getElementById("budgetInput").value;

    const response = await fetch(
        `http://localhost:8080/budget/set/${userId}?amount=${amount}`,
        {
            method: "POST"
        }
    );

    if(response.ok){
        alert("Budget Set Successfully");
        loadDashboard();
    }
}

async function loadCurrentBudget(){

    const userId = localStorage.getItem("userId");

    const response = await fetch(
        `http://localhost:8080/budget/get/${userId}`
    );

    const data = await response.json();

    if(data){
        document.getElementById("currentBudgetDisplay").innerText =
            "Current Budget: ₹" + data.amount;
    }
    else{
        document.getElementById("currentBudgetDisplay").innerText =
            "No budget set for this month";
    }
}

if(window.location.pathname.includes("budget.html")){
    loadCurrentBudget();
}