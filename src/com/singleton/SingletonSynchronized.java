package com.singleton;

public class SingletonSynchronized implements SingletonProvider<SingletonSynchronized> {

    private static SingletonSynchronized instance;

    private SingletonSynchronized() {}

    public static synchronized SingletonSynchronized getInstance() {
        if (instance == null) {
            instance = new SingletonSynchronized();
        }
        return instance;
    }

    @Override
    public SingletonSynchronized getSingletonInstance() {
        return getInstance();
    }
}
