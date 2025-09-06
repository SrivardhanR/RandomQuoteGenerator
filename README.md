# Quote API with Ip Rate Limiting

## Overview
A simple Spring Boot REST API that returns a random inspirational quote. 
Each client IP is limited to 5 requests per minute. Exceeding the limit returns HTTP 429 with a message indicating when to retry.
Project github link: https://github.com/SrivardhanR/RandomQuoteGenerator

## Setup Instructions
1.Clone the repository or Download the zip file and Extract in a Folder
  git clone https://github.com/SrivardhanR/RandomQuoteGenerator.git

2.Open in IDE , Build and Run(used IntelliJ IDEA Community Edition to build the project)

## API'S/ENDPOINTS
1. GET http://localhost:8080/api/quote

## Assumptions/Design Decisions
1.Stored quotes in a List , no databse
2.Rate limiting is per IP,implemented using Bucket4j and ConcurrentHashMap
3.Logging includes Client IP and Response Status
4.Rate Limit is hardcoded for 5 req per minute
5.Used quotes from this website https://www.goodreads.com/quotes

## Testing the Endpoint
Example using curl:
curl GET http://localhost:8080/api/quote

Example response:
{
  "quote": "A friend is someone who knows all about you and still loves you. ― Elbert Hubbard"
}
Exceeding rate limit (6th request within 1 min):
{
  "error": "Rate limit exceeded. Try again in 9 seconds."
}
Example using Postman:
  Method: GET
  URL: http://localhost:8080/api/quote
  Observe HTTP status 200 for allowed requests, 429 when exceeded.

## Endpoint
GET /api/quote
Returns a JSON object with a random inspirational quote.


