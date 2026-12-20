package com.example.common_lib.cache;

import java.util.Optional;

public interface ApiKeyCache {

    Optional<ApiKeyCacheEntry> get(String keyId);

    void put(String keyId, ApiKeyCacheEntry entry);

    void evict(String keyId);
}

//this interface, it can be implemented any of the caching service that we are using redis etc.


//steps to use: redis or any other service: for caching, idempotency,rate-limiting :
/*
1. create class or record to be stored
2. create it's  interface
3.OPtional step: create it's custom logic class if required
3. then it's implementation class of specific service provider with implementing inteface*/
