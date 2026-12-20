package com.example.common_lib.cache;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.time.Duration;
import java.util.Optional;

@Slf4j
@Component
@RequiredArgsConstructor
public class RedisApiKeyCache implements ApiKeyCache {


    private static final String PREFIX = "apikey:";
    private static final Duration TTL = Duration.ofMinutes(5);

    private final StringRedisTemplate stringRedisTemplate;
    private final ObjectMapper objectMapper;


    @Override
    public Optional<ApiKeyCacheEntry> get(String keyId) {
      try{
          String json = stringRedisTemplate.opsForValue().get(PREFIX + keyId);
          if (json == null) {
              return Optional.empty();
          }
          return Optional.of(objectMapper.readValue(json, ApiKeyCacheEntry.class));
      }catch (Exception e){
          log.warn("get api key cache error", e);
          return Optional.empty();
      }
    }

    @Override
    public void put(String keyId, ApiKeyCacheEntry entry) {
        try {
            stringRedisTemplate.opsForValue().set(PREFIX+keyId,
                    objectMapper.writeValueAsString(entry),
                    TTL);
        } catch (Exception e) {
            log.warn("ApiKey cache put failed, keyId: {}", keyId);
        }
    }

    @Override
    public void evict(String keyId) {
        stringRedisTemplate.delete(PREFIX+keyId);
    }
}
/*
Redis CLI                     Spring Data Redis

SET key value          opsForValue().set(key, value)

GET key                    opsForValue().get(key)

INCR key                      opsForValue().increment(key)

DECR key                  opsForValue().decrement(key)

*/