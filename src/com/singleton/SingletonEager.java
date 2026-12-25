package com.singleton;

public class SingletonEager implements SingletonProvider<SingletonEager> {
    private static final SingletonEager instance = new SingletonEager();

    private SingletonEager() {}

    public static SingletonEager getInstance() {
        return instance;
    }

    @Override
    public SingletonEager getSingletonInstance() {
        return instance;
    }
}

