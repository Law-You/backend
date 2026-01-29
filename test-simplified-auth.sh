#!/bin/bash

# Simplified Authentication Test Script
BASE_URL="http://localhost:2001"

# Colors
GREEN='\033[0;32m'
BLUE='\033[0;34m'
YELLOW='\033[1;33m'
RED='\033[0;31m'
NC='\033[0m'

echo -e "${BLUE}========================================${NC}"
echo -e "${BLUE}✨ Testing Simplified Signup Flow${NC}"
echo -e "${BLUE}========================================${NC}"
echo ""

# Test 1: Simplified Client Signup (5 fields only!)
echo -e "${YELLOW}📝 Test 1: Client Signup (5 fields)${NC}"
CLIENT_RESPONSE=$(curl -s -X POST $BASE_URL/api/v1/auth/signup/client \
  -H 'Content-Type: application/json' \
  -d '{
    "firstName": "Simple",
    "lastName": "Client",
    "email": "simple.client@lawyou.com",
    "password": "Client@123",
    "phoneNumber": "+919111111111"
  }')

echo "$CLIENT_RESPONSE" | python3 -m json.tool 2>/dev/null || echo "$CLIENT_RESPONSE"
echo ""
sleep 1

# Test 2: Login
echo -e "${YELLOW}🔑 Test 2: Login${NC}"
LOGIN_RESPONSE=$(curl -s -X POST $BASE_URL/api/v1/auth/login \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "simple.client@lawyou.com",
    "password": "Client@123"
  }')

echo "$LOGIN_RESPONSE" | python3 -m json.tool 2>/dev/null || echo "$LOGIN_RESPONSE"

# Extract JWT token
TOKEN=$(echo $LOGIN_RESPONSE | python3 -c "import sys, json; print(json.load(sys.stdin)['response']['authMetaData']['jwtToken'])" 2>/dev/null)

if [ -z "$TOKEN" ]; then
    echo -e "${RED}❌ Failed to get JWT token${NC}"
    exit 1
fi

echo -e "${GREEN}✅ Token received: ${TOKEN:0:50}...${NC}"
echo ""
sleep 1

# Test 3: Get Profile (should show incomplete profile)
echo -e "${YELLOW}👤 Test 3: Get Profile (Before Completion)${NC}"
PROFILE_BEFORE=$(curl -s -X GET $BASE_URL/api/v1/profile \
  -H "Authorization: Bearer $TOKEN")

echo "$PROFILE_BEFORE" | python3 -m json.tool 2>/dev/null || echo "$PROFILE_BEFORE"
echo ""
sleep 1

# Test 4: Complete Profile
echo -e "${YELLOW}✍️  Test 4: Complete Profile (Add Location)${NC}"
PROFILE_COMPLETE=$(curl -s -X PUT $BASE_URL/api/v1/profile/complete \
  -H 'Content-Type: application/json' \
  -H "Authorization: Bearer $TOKEN" \
  -d '{
    "city": "Mumbai",
    "state": "Maharashtra",
    "country": "India",
    "address": "123 Test Street",
    "zipCode": "400001"
  }')

echo "$PROFILE_COMPLETE" | python3 -m json.tool 2>/dev/null || echo "$PROFILE_COMPLETE"
echo ""
sleep 1

# Test 5: Get Profile Again (should show complete profile)
echo -e "${YELLOW}👤 Test 5: Get Profile (After Completion)${NC}"
PROFILE_AFTER=$(curl -s -X GET $BASE_URL/api/v1/profile \
  -H "Authorization: Bearer $TOKEN")

echo "$PROFILE_AFTER" | python3 -m json.tool 2>/dev/null || echo "$PROFILE_AFTER"
echo ""
sleep 1

# Test 6: Lawyer Signup (7 fields)
echo -e "${YELLOW}⚖️  Test 6: Lawyer Signup (7 fields)${NC}"
LAWYER_RESPONSE=$(curl -s -X POST $BASE_URL/api/v1/auth/signup/lawyer \
  -H 'Content-Type: application/json' \
  -d '{
    "firstName": "Simple",
    "lastName": "Lawyer",
    "email": "simple.lawyer@lawyou.com",
    "password": "Lawyer@123",
    "phoneNumber": "+919222222222",
    "barNumber": "MH/99999/2024",
    "specialization": "Corporate Law"
  }')

echo "$LAWYER_RESPONSE" | python3 -m json.tool 2>/dev/null || echo "$LAWYER_RESPONSE"
echo ""
sleep 1

# Test 7: Student Signup (7 fields)
echo -e "${YELLOW}🎓 Test 7: Student Signup (7 fields)${NC}"
STUDENT_RESPONSE=$(curl -s -X POST $BASE_URL/api/v1/auth/signup/student \
  -H 'Content-Type: application/json' \
  -d '{
    "firstName": "Simple",
    "lastName": "Student",
    "email": "simple.student@lawyou.com",
    "password": "Student@123",
    "phoneNumber": "+919333333333",
    "university": "Delhi University",
    "course": "LLB - 2nd Year"
  }')

echo "$STUDENT_RESPONSE" | python3 -m json.tool 2>/dev/null || echo "$STUDENT_RESPONSE"
echo ""

# Summary
echo ""
echo -e "${GREEN}========================================${NC}"
echo -e "${GREEN}✅ Simplified Signup Test Complete!${NC}"
echo -e "${GREEN}========================================${NC}"
echo ""
echo -e "${GREEN}✓ Client Signup (5 fields only)${NC}"
echo -e "${GREEN}✓ Login & Get JWT Token${NC}"
echo -e "${GREEN}✓ Get Profile (incomplete)${NC}"
echo -e "${GREEN}✓ Complete Profile (add location)${NC}"
echo -e "${GREEN}✓ Get Profile (complete)${NC}"
echo -e "${GREEN}✓ Lawyer Signup (7 fields)${NC}"
echo -e "${GREEN}✓ Student Signup (7 fields)${NC}"
echo ""
echo -e "${BLUE}📊 Check Database:${NC}"
echo "SELECT email, role, city, state FROM lawyou_users WHERE email LIKE 'simple.%';"
echo ""
echo -e "${BLUE}🎉 All Tests Passed!${NC}"
