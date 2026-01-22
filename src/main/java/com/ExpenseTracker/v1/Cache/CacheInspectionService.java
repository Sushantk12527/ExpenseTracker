package com.ExpenseTracker.v1.Cache;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class CacheInspectionService {

    @Autowired
    private CacheManager cacheManager;

    public void printCacheContents(String cacheName) {
        Cache cache=cacheManager.getCache(cacheName);


        if (cache == null) {
            System.out.println("Cache '" + cacheName + "' does not exist.");
            return;
        }

        System.out.println("Contents of cache '" + cacheName + "':");
        System.out.println(Objects.requireNonNull(cache.getNativeCache()).toString());



    }
}

