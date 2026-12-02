package com.example.productservice.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

public final class LearningCacheManager implements CacheManager {

    private final CacheManager delegate;
    private final Map<String, Cache> loggingCaches = new ConcurrentHashMap<>();

    public LearningCacheManager(CacheManager delegate) {
        this.delegate = delegate;
    }

    @Override
    public Cache getCache(String name) {
        Cache cache = delegate.getCache(name);
        if (cache == null) {
            return null;
        }
        return loggingCaches.computeIfAbsent(name, ignored -> new LearningCache(cache));
    }

    @Override
    public Collection<String> getCacheNames() {
        return delegate.getCacheNames();
    }

    @Slf4j
    private static final class LearningCache implements Cache {

        private final Cache delegate;

        private LearningCache(Cache delegate) {
            this.delegate = delegate;
        }

        @Override
        public String getName() {
            return delegate.getName();
        }

        @Override
        public Object getNativeCache() {
            return delegate.getNativeCache();
        }

        @Override
        public ValueWrapper get(Object key) {
            ValueWrapper value = delegate.get(key);
            logLookup(key, value != null);
            return value;
        }

        @Override
        public <T> T get(Object key, Class<T> type) {
            T value = delegate.get(key, type);
            logLookup(key, value != null);
            return value;
        }

        @Override
        public <T> T get(Object key, Callable<T> valueLoader) {
            AtomicBoolean loaded = new AtomicBoolean();
            T value = delegate.get(key, () -> {
                loaded.set(true);
                return valueLoader.call();
            });
            logLookup(key, !loaded.get());
            return value;
        }

        @Override
        public void put(Object key, Object value) {
            delegate.put(key, value);
        }

        @Override
        public void evict(Object key) {
            delegate.evict(key);
        }

        @Override
        public void clear() {
            delegate.clear();
        }

        private void logLookup(Object key, boolean hit) {
            log.debug("Cache {} {} for key {}", getName(), hit ? "hit" : "miss", key);
        }
    }
}
