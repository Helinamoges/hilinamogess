ShapeTool SOAP Web Service

##  Project Overview
ShapeTool is a contract-first SOAP Web Service developed using Java 21, Spring Boot 3.5.13, and Spring Web Services (Spring-WS).  
It calculates the area of five geometric shapes:
- Circle  
- Square  
- Rectangle  
- Triangle  
- Parallelogram  

This project demonstrates SOAP-based communication using XML, XSD, and WSDL in a service-oriented architecture.



 Technologies Used
- Java 21  
- Spring Boot 3.5.13  
- Spring Web Services (Spring-WS)  
- XML Schema Definition (XSD)  
- SOAP (Document/Literal Style)  



# Service Features

Shapes Supported
- Circle (radius)
- Square (side)
- Rectangle (length, width)
- Triangle (base, height)
- Parallelogram (base, height)

---

# XML Schema Design
- Target Namespace: http://example.com/demo
- Uses elementFormDefault="qualified"
- Each shape has:
  - Request element
  - Response element

Example:
- `circleAreaRequest → circleAreaResponse`

---

## Input Validation
All inputs use a custom type:

# PositiveDouble
- Allows only values > 0
- Prevents invalid inputs at XML level
- Automatically triggers SOAP faults for invalid data

---

# WSDL Information
- Port Type: `ShapeToolPort`
- Operations:
  - circleArea
  - squareArea
  - rectangleArea
  - triangleArea
  - parallelogramArea

### Service URLs
- SOAP Endpoint: `http://localhost:8080/ws`
- WSDL: `http://localhost:8080/ws/shapeTool.wsdl`

#  Validation Layers
1.  XSD Validation
   - Ensures only valid positive numbers are accepted
   - Rejects invalid XML before processing

2. Endpoint Validation
   - Provides detailed error messages
   - Improves user-friendly fault handling

#  How to Run
1. Clone the repository  
2. Open in IntelliJ / Eclipse  
3. Run Spring Boot application  
4. Access WSDL in browser: `http://localhost:8080/ws/shapeTool.wsdl`
  
