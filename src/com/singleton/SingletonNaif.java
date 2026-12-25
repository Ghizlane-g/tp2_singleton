package com.singleton;
public class SingletonNaif implements SingletonProvider<SingletonNaif> {

    private static SingletonNaif instance;

    private SingletonNaif() {}

    public static SingletonNaif getInstance() {
        if (instance == null) {
            instance = new SingletonNaif();
        }
        return instance;
    }

    @Override
    public SingletonNaif getSingletonInstance() {
        return getInstance();
    }
}
