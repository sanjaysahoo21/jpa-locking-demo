#!/bin/bash
URL=$1
PRODUCT_ID=$2
QUANTITY=$3
REQUESTS=$4

if [ "$#" -ne 4 ]; then
    echo "Usage: $0 <URL> <PRODUCT_ID> <QUANTITY> <REQUESTS>"
    echo "Example: $0 http://localhost:8080/api/orders/optimistic 1 1 10"
    exit 1
fi

echo "Starting $REQUESTS concurrent requests to $URL"

for i in $(seq 1 $REQUESTS)
do
  # Fire requests in the background
  curl -s -X POST -H "Content-Type: application/json" \
       -d "{\"productId\": $PRODUCT_ID, \"quantity\": $QUANTITY, \"userId\": $i}" \
       $URL &
done

wait # Wait for all background jobs to finish
echo ""
echo "All requests completed."
