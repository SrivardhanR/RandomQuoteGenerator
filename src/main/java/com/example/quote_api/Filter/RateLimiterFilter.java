package com.example.quote_api.Filter;

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.ConsumptionProbe;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.Duration;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class RateLimiterFilter extends OncePerRequestFilter {

    private final Map<String, Bucket> ipAddress = new ConcurrentHashMap<>();
    private Logger logger = LoggerFactory.getLogger(RateLimiterFilter.class);

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String ip = request.getRemoteAddr();
        Bucket bucket = ipAddress.computeIfAbsent(ip , k->
                Bucket.builder()
                        .addLimit(limit -> limit.capacity(5).refillGreedy(5,Duration.ofMinutes(1)))
                        .build());
        ConsumptionProbe consumptionProbe = bucket.tryConsumeAndReturnRemaining(1);
        if(consumptionProbe.isConsumed()){
            filterChain.doFilter(request,response);
            logger.info("Client Ip: {} Response Status: {} ",ip,response.getStatus());
        }else{
            long waitTime = consumptionProbe.getNanosToWaitForRefill() / (long)1e9;
            response.setStatus(429);
            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");
            String json = String.format("{\"error\": \"Rate limit exceeded. Try again in %d seconds.\"}",waitTime);
            response.getWriter().write(json);
            response.getWriter().flush();
            logger.info("Client Ip: {} Response Status: {} ",ip,response.getStatus());
            return;
        }
    }
    // Initial static implementation kept for reference.
//    @Override
//    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
//        String ip = request.getRemoteAddr();
//        if(ipAddress.containsKey(ip)){
//            Bucket bucket = ipAddress.get(ip);
//            if(bucket.tryConsume(1)){
//                filterChain.doFilter(request,response);
//                logger.info("Client Ip: {} Response Status: {} ",ip,response.getStatus());
//            }else{
//                response.setStatus(429);
//                response.getWriter().write("{\"error\": \"Rate limit exceeded. Try again in X seconds.\"}");
//                response.getWriter().flush();
//                logger.info("Client Ip: {} Response Status: {} ",ip,response.getStatus());
//                return;
//            }
//        }else{
//            ipAddress.put(ip, Bucket.
//                    builder().
//                    addLimit(limit -> limit.capacity(5).refillGreedy(5,Duration.ofMinutes(1))).
//                    build());
//            Bucket bucket = ipAddress.get(ip);
//            if(bucket.tryConsume(1)){
//                filterChain.doFilter(request,response);
//                logger.info("Client Ip: {} Response Status: {}",ip,response.getStatus());
//            }
//        }
//    }
}
