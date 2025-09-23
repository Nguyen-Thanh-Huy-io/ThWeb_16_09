<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>${category.id != null ? "Edit Category" : "Add Category"}</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-6">
            <div class="card shadow-sm">
                <div class="card-header bg-primary text-white">
                    <h4 class="mb-0">${"Add New Category"}</h4>
                </div>
                <div class="card-body">
                    <form action="<c:url value='/admin/categories/saveOrUpdate' />" method="POST">
                        <div class="mb-3">
                            <label for="id" class="form-label">Category ID</label>
                            <input type="text" class="form-control" id="id" name="id" value="${category.id}" readonly>
                        </div>
                        <div class="mb-3">
                            <label for="name" class="form-label">Category Name</label>
                            <input type="text" class="form-control" id="name" name="categoryName" value="${category.categoryName}" required>
                        </div>
                        <div class="d-flex justify-content-between">
                            <a href="<c:url value='/admin/categories' />" class="btn btn-secondary">Back to List</a>
                            <button type="submit" class="btn btn-success">Submit</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>