package com.singleton;

public class SingletonBillPugh implements SingletonProvider<SingletonBillPugh> {

    private SingletonBillPugh() {}

    private static class Holder {
        private static final SingletonBillPugh INSTANCE = new SingletonBillPugh();
    }

    public static SingletonBillPugh getInstance() {
        return Holder.INSTANCE;
    }

    @Override
    public SingletonBillPugh getSingletonInstance() {
        return Holder.INSTANCE;
    }
}
