package com.singleton;

public interface SingletonProvider<T> {
    T getSingletonInstance();
}