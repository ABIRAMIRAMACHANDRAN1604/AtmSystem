<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
    <title>ATM System</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f4f4;
            margin: 0;
            padding: 20px;
        }
        .container {
            max-width: 900px;
            margin: 0 auto;
            background-color: #fff;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 0 15px rgba(0,0,0,0.1);
        }
        h1 {
            text-align: center;
            color: #2c3e50;
        }
        .form-section {
            background-color: #f9f9f9;
            padding: 20px;
            margin-bottom: 20px;
            border: 1px solid #ddd;
            border-radius: 8px;
        }
        .form-section h2, .form-section h3 {
            margin-top: 0;
            color: #34495e;
        }
        input[type="text"], input[type="number"] {
            padding: 8px;
            margin: 5px 0 15px 0;
            width: 100%;
            max-width: 300px;
            border: 1px solid #ccc;
            border-radius: 4px;
        }
        input[type="submit"] {
            background-color: #3498db;
            color: #fff;
            padding: 10px 20px;
            border: none;
            border-radius: 5px;
            cursor: pointer;
        }
        input[type="submit"]:hover {
            background-color: #2980b9;
        }
        .success {
            color: #27ae60;
            background-color: #d5f4e6;
            padding: 10px;
            border-radius: 5px;
            margin-bottom: 15px;
        }
        .error {
            color: #c0392b;
            background-color: #fadbd8;
            padding: 10px;
            border-radius: 5px;
            margin-bottom: 15px;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 15px;
        }
        th, td {
            text-align: left;
            padding: 12px;
            border-bottom: 1px solid #ddd;
        }
        th {
            background-color: #ecf0f1;
        }
    </style>
</head>
<body>
<div class="container">
    <h1>🏦 ATM Management System</h1>

    <c:if test="${not empty message}">
        <div class="success">${message}</div>
    </c:if>
    <c:if test="${not empty error}">
        <div class="error">${error}</div>
    </c:if>

    <c:if test="${not empty balance}">
        <h3>💰 Current Balance: $<fmt:formatNumber value="${balance}" pattern="#,##0.00"/></h3>
    </c:if>

    <div class="form-section">
        <h2>Create Account</h2>
        <form action="${pageContext.request.contextPath}/atm/create-account" method="post">
            Account Number: <input type="text" name="accountNumber" required><br>
            Initial Balance: <input type="number" name="initialBalance" step="0.01" min="0" required><br>
            <input type="submit" value="Create Account">
        </form>
    </div>

    <div class="form-section">
        <h2>Create Card</h2>
        <form action="${pageContext.request.contextPath}/atm/create-card" method="post">
            Account ID: <input type="number" name="accountId" required><br>
            Card Number: <input type="text" name="cardNumber" required><br>
            <input type="submit" value="Create Card">
        </form>
    </div>

    <div class="form-section">
        <h2>Transactions</h2>
        <form action="${pageContext.request.contextPath}/atm/deposit" method="post">
            <h3>Deposit</h3>
            Card Number: <input type="text" name="cardNumber" required><br>
            Amount: <input type="number" name="amount" step="0.01" min="0.01" required><br>
            <input type="submit" value="Deposit">
        </form>

        <form action="${pageContext.request.contextPath}/atm/withdraw" method="post">
            <h3>Withdraw</h3>
            Card Number: <input type="text" name="cardNumber" required><br>
            Amount: <input type="number" name="amount" step="0.01" min="0.01" required><br>
            <input type="submit" value="Withdraw">
        </form>

        <form action="${pageContext.request.contextPath}/atm/balance" method="post">
            <h3>Check Balance</h3>
            Card Number: <input type="text" name="cardNumber" required><br><br>
            <input type="submit" value="Check Balance">
        </form>
    </div>

    <c:if test="${not empty transactions}">
        <div class="form-section">
            <h2>Recent Transactions</h2>
            <table>
                <tr>
                    <th>Type</th>
                    <th>Amount</th>
                    <th>Date/Time</th>
                </tr>
                <c:forEach var="transaction" items="${transactions}">
                    <tr>
                        <td>${transaction.type}</td>
                        <td>$<fmt:formatNumber value="${transaction.amount}" pattern="#,##0.00"/></td>
                        <td><fmt:formatDate value="${transaction.timestampAsDate}" pattern="yyyy-MM-dd HH:mm:ss"/></td>
                    </tr>
                </c:forEach>
            </table>
        </div>
    </c:if>

    <c:if test="${empty transactions}">
        <div class="form-section">
            <p>No recent transactions available.</p>
        </div>
    </c:if>
</div>
</body>
</html>
