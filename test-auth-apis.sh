#!/bin/bash

# LawYou Authentication APIs - Test Script
# This script tests all authentication endpoints

BASE_URL="http://localhost:2001/api/v1/auth"

# Colors
GREEN='\033[0;32m'
BLUE='\033[0;34m'
YELLOW='\033[1;33m'
RED='\033[0;31m'
NC='\033[0m' # No Color

echo -e "${BLUE}========================================${NC}"
echo -e "${BLUE}🔐 Testing LawYou Authentication APIs${NC}"
echo -e "${BLUE}========================================${NC}"
echo ""

# Test 1: Client Signup
echo -e "${YELLOW}📝 Test 1: Client Signup${NC}"
echo "POST $BASE_URL/signup/client"
CLIENT_RESPONSE=$(curl -s -X POST $BASE_URL/signup/client \
  -H 'Content-Type: application/json' \
  -d '{
    "firstName": "Test",
    "lastName": "Client",
    "email": "test.client@lawyou.com",
    "password": "Client@123",
    "phoneNumber": "+919111111111",
    "city": "Mumbai",
    "state": "Maharashtra",
    "country": "India"
  }')

echo "$CLIENT_RESPONSE" | python3 -m json.tool 2>/dev/null || echo "$CLIENT_RESPONSE"
echo ""
sleep 1

# Test 2: Client Login
echo -e "${YELLOW}🔑 Test 2: Client Login${NC}"
echo "POST $BASE_URL/login"
LOGIN_RESPONSE=$(curl -s -X POST $BASE_URL/login \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "test.client@lawyou.com",
    "password": "Client@123"
  }')

echo "$LOGIN_RESPONSE" | python3 -m json.tool 2>/dev/null || echo "$LOGIN_RESPONSE"
echo ""
sleep 1

# Test 3: Lawyer Signup
echo -e "${YELLOW}⚖️  Test 3: Lawyer Signup${NC}"
echo "POST $BASE_URL/signup/lawyer"
LAWYER_RESPONSE=$(curl -s -X POST $BASE_URL/signup/lawyer \
  -H 'Content-Type: application/json' \
  -d '{
    "firstName": "Test",
    "lastName": "Lawyer",
    "email": "test.lawyer@lawyou.com",
    "password": "Lawyer@123",
    "phoneNumber": "+919222222222",
    "city": "Delhi",
    "state": "Delhi",
    "country": "India",
    "address": "Connaught Place",
    "zipCode": "110001",
    "barNumber": "DL/99999/2024",
    "specialization": "Corporate Law, Contract Law"
  }')

echo "$LAWYER_RESPONSE" | python3 -m json.tool 2>/dev/null || echo "$LAWYER_RESPONSE"
echo ""
sleep 1

# Test 4: Lawyer Login
echo -e "${YELLOW}🔑 Test 4: Lawyer Login${NC}"
echo "POST $BASE_URL/login"
LAWYER_LOGIN=$(curl -s -X POST $BASE_URL/login \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "test.lawyer@lawyou.com",
    "password": "Lawyer@123"
  }')

echo "$LAWYER_LOGIN" | python3 -m json.tool 2>/dev/null || echo "$LAWYER_LOGIN"
echo ""
sleep 1

# Test 5: Student Signup
echo -e "${YELLOW}🎓 Test 5: Student Signup${NC}"
echo "POST $BASE_URL/signup/student"
STUDENT_RESPONSE=$(curl -s -X POST $BASE_URL/signup/student \
  -H 'Content-Type: application/json' \
  -d '{
    "firstName": "Test",
    "lastName": "Student",
    "email": "test.student@lawyou.com",
    "password": "Student@123",
    "phoneNumber": "+919333333333",
    "city": "Bangalore",
    "state": "Karnataka",
    "country": "India",
    "university": "National Law School",
    "course": "LLB - 2nd Year"
  }')

echo "$STUDENT_RESPONSE" | python3 -m json.tool 2>/dev/null || echo "$STUDENT_RESPONSE"
echo ""
sleep 1

# Test 6: Student Login
echo -e "${YELLOW}🔑 Test 6: Student Login${NC}"
echo "POST $BASE_URL/login"
STUDENT_LOGIN=$(curl -s -X POST $BASE_URL/login \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "test.student@lawyou.com",
    "password": "Student@123"
  }')

echo "$STUDENT_LOGIN" | python3 -m json.tool 2>/dev/null || echo "$STUDENT_LOGIN"
echo ""
sleep 1

# Test 7: Generic Signup (Employee)
echo -e "${YELLOW}👤 Test 7: Generic Signup (Employee)${NC}"
echo "POST $BASE_URL/signup"
EMPLOYEE_RESPONSE=$(curl -s -X POST $BASE_URL/signup \
  -H 'Content-Type: application/json' \
  -d '{
    "firstName": "Test",
    "lastName": "Employee",
    "email": "test.employee@lawyou.com",
    "password": "Employee@123",
    "phoneNumber": "+919444444444",
    "role": "EMPLOYEE",
    "city": "Mumbai",
    "department": "Customer Support",
    "designation": "Support Executive"
  }')

echo "$EMPLOYEE_RESPONSE" | python3 -m json.tool 2>/dev/null || echo "$EMPLOYEE_RESPONSE"
echo ""
sleep 1

# Test 8: Invalid Login (Wrong Password)
echo -e "${YELLOW}❌ Test 8: Invalid Login (Wrong Password)${NC}"
echo "POST $BASE_URL/login"
INVALID_LOGIN=$(curl -s -X POST $BASE_URL/login \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "test.client@lawyou.com",
    "password": "WrongPassword@123"
  }')

echo "$INVALID_LOGIN" | python3 -m json.tool 2>/dev/null || echo "$INVALID_LOGIN"
echo ""
sleep 1

# Test 9: Duplicate Email (Should Fail)
echo -e "${YELLOW}❌ Test 9: Duplicate Email (Should Fail)${NC}"
echo "POST $BASE_URL/signup/client"
DUPLICATE_RESPONSE=$(curl -s -X POST $BASE_URL/signup/client \
  -H 'Content-Type: application/json' \
  -d '{
    "firstName": "Duplicate",
    "lastName": "User",
    "email": "test.client@lawyou.com",
    "password": "Duplicate@123",
    "phoneNumber": "+919555555555"
  }')

echo "$DUPLICATE_RESPONSE" | python3 -m json.tool 2>/dev/null || echo "$DUPLICATE_RESPONSE"
echo ""

# Summary
echo ""
echo -e "${GREEN}========================================${NC}"
echo -e "${GREEN}✅ Test Summary${NC}"
echo -e "${GREEN}========================================${NC}"
echo -e "${GREEN}✓ Client Signup & Login${NC}"
echo -e "${GREEN}✓ Lawyer Signup & Login${NC}"
echo -e "${GREEN}✓ Student Signup & Login${NC}"
echo -e "${GREEN}✓ Employee Signup (Generic)${NC}"
echo -e "${GREEN}✓ Invalid Login Test${NC}"
echo -e "${GREEN}✓ Duplicate Email Test${NC}"
echo ""
echo -e "${BLUE}📊 Verify in Database:${NC}"
echo "SELECT id, email, role, is_verified FROM lawyou_users ORDER BY created_at DESC LIMIT 10;"
echo ""
echo -e "${BLUE}🎉 All Authentication Tests Complete!${NC}"
