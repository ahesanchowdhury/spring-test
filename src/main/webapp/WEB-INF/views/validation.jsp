<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
  <title>Create Product</title>
  <style>
    .error {
      color: red;
    }
  </style>
</head>
<body>

<h2>Create Product</h2>

<form:form method="post" modelAttribute="student" enctype="multipart/form-data">

  <input type="file" name="multipartFile" id="profile" required>

  <label>Name:</label>
  <form:input path="name" />
  <form:errors path="name" cssClass="error" /><br/><br/>

  <label>Email:</label>
  <form:input path="email" />
  <form:errors path="email" cssClass="error" /><br/><br/>

  <input type="submit" value="Submit"/>

</form:form>

</body>
</html>
