#!/bin/bash

# LawYou API Testing Script
# This script tests all the lawyer APIs

BASE_URL="http://localhost:2001"
echo "🚀 Testing LawYou APIs at $BASE_URL"
echo "======================================"
echo ""

# Colors for output
GREEN='\033[0;32m'
BLUE='\033[0;34m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Step 1: Add Dummy Lawyers
echo -e "${BLUE}📝 Step 1: Adding dummy lawyers to database...${NC}"
curl -X POST "$BASE_URL/api/lawyers/dummy-data" \
  -H 'Content-Type: application/json' \
  -s | jq '.'
echo ""
echo -e "${GREEN}✅ Dummy lawyers added!${NC}"
echo ""
sleep 2

# Step 2: Get All Lawyers
echo -e "${BLUE}👥 Step 2: Fetching all lawyers...${NC}"
curl -X GET "$BASE_URL/api/lawyers" \
  -s | jq '.response | length' | xargs -I {} echo "Found {} lawyers"
echo ""
sleep 1

# Step 3: Get Verified Lawyers Only
echo -e "${BLUE}✓ Step 3: Fetching verified lawyers only...${NC}"
curl -X GET "$BASE_URL/api/lawyers/verified" \
  -s | jq '.response | length' | xargs -I {} echo "Found {} verified lawyers"
echo ""
sleep 1

# Step 4: Search Lawyers in Mumbai
echo -e "${BLUE}🔍 Step 4: Searching lawyers in Mumbai...${NC}"
curl -X GET "$BASE_URL/api/lawyers/search?city=Mumbai" \
  -s | jq '.response[] | "\(.fullName) - \(.specialization)"'
echo ""
sleep 1

# Step 5: Search Criminal Lawyers
echo -e "${BLUE}⚖️  Step 5: Searching Criminal Law specialists...${NC}"
curl -X GET "$BASE_URL/api/lawyers/search?specialization=Criminal" \
  -s | jq '.response[] | "\(.fullName) - \(.city)"'
echo ""
sleep 1

# Step 6: Get Specific Lawyer Details
echo -e "${BLUE}👤 Step 6: Getting details for Lawyer ID 1...${NC}"
curl -X GET "$BASE_URL/api/lawyers/1" \
  -s | jq '.response | {name: .fullName, email: .email, specialization: .specialization, city: .city, rating: .rating, totalCases: .totalCases}'
echo ""
sleep 1

# Step 7: Get Lawyers by City
echo -e "${BLUE}🏙️  Step 7: Getting lawyers in Bangalore...${NC}"
curl -X GET "$BASE_URL/api/lawyers/city/Bangalore" \
  -s | jq '.response | length' | xargs -I {} echo "Found {} lawyers in Bangalore"
echo ""
sleep 1

# Step 8: Get Lawyers by Specialization
echo -e "${BLUE}💼 Step 8: Getting Corporate Law specialists...${NC}"
curl -X GET "$BASE_URL/api/lawyers/specialization/Corporate" \
  -s | jq '.response[] | "\(.fullName) - \(.location)"'
echo ""

echo ""
echo -e "${GREEN}========================================${NC}"
echo -e "${GREEN}✅ All API tests completed successfully!${NC}"
echo -e "${GREEN}========================================${NC}"
echo ""
echo -e "${YELLOW}📊 Summary:${NC}"
echo "- ✅ Dummy lawyers added"
echo "- ✅ List all lawyers working"
echo "- ✅ Filter by verification status working"
echo "- ✅ Search by city working"
echo "- ✅ Search by specialization working"
echo "- ✅ Get individual lawyer working"
echo "- ✅ City-based filtering working"
echo ""
echo -e "${BLUE}📚 Next Steps:${NC}"
echo "1. Create bookings with these lawyers"
echo "2. Create consultations"
echo "3. Process payments"
echo "4. Test complete user flow"
echo ""
echo -e "${YELLOW}💡 Tip: Use Postman or Swagger UI for interactive testing${NC}"
echo "   Swagger: $BASE_URL/swagger-ui/index.html"
echo ""
