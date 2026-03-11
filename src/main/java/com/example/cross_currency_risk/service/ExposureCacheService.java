package com.example.cross_currency_risk.service;


import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class ExposureCacheService {

    private static final  String KEY="EXPOSURE_USD";

    private final RedisTemplate<String,Object> redisTemplate;

    public ExposureCacheService(RedisTemplate<String,Object> redisTemplate){
        this.redisTemplate=redisTemplate;
    }

    public double getExposure(){
        Object val = redisTemplate.opsForValue().get(KEY);
        return val == null ? 0.0:(double) val;
    }

    public void updateExposure(double exposureUsd){
        redisTemplate.opsForValue().set(KEY,exposureUsd);
    }
}
