<form action="${pageContext.request.contextPath}/uploadExcel" method="post" enctype="multipart/form-data">
    <label>Select Excel File:</label>
    <input type="file" name="file" accept=".xlsx,.xls" required />
    <input type="submit" value="Upload" />
</form>


<c:if test="${not empty message}">
    <p style="color: green;">${message}</p>
</c:if>
<c:if test="${not empty error}">
    <p style="color: red;">${error}</p>
</c:if>
