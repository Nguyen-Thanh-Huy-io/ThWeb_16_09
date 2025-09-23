<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Category Info</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-5">
    <div class="card shadow-sm">
        <div class="card-header bg-info text-white">
            <h4 class="mb-0">Category Info</h4>
        </div>
        <div class="card-body">
            <p><strong>ID:</strong> ${category.id}</p>
            <p><strong>Name:</strong> ${category.categoryName}</p>
            <div class="mt-3">
                <a href="<c:url value='/admin/categories' />" class="btn btn-secondary">Back to List</a>
                <a href="<c:url value='/admin/categories/edit/${category.id}' />" class="btn btn-warning">Edit</a>
            </div>
        </div>
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>