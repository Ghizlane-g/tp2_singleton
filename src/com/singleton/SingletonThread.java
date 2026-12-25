package com.singleton;

import java.util.List;

public class SingletonThread<T> implements Runnable {

    private List<T> instances;
    private SingletonProvider<T> singleton;

    public SingletonThread(List<T> instances, SingletonProvider<T> singleton) {
        this.instances = instances;
        this.singleton = singleton;
    }

    @Override
    public void run() {
        T instance = singleton.getSingletonInstance();
        instances.add(instance);
    }
}
