package com.singleton;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        // Les 5 Singletons
        List<SingletonProvider<?>> singletons = List.of(
                SingletonNaif::getInstance,
                SingletonEager::getInstance,
                SingletonSynchronized::getInstance,
                SingletonDCL::getInstance,
                SingletonBillPugh::getInstance
        );

        String[] names = {
                "Naif", "Eager", "Synchronized", "DCL", "Bill Pugh"
        };

        // Boucle sur les 5 implémentations
        for (int i = 0; i < singletons.size(); i++) {

            System.out.println("\n===== " + names[i] + " =====");

            // 5 répétitions
            for (int test = 1; test <= 5; test++) {

                List<Object> instances = new CopyOnWriteArrayList<>();
                List<Thread> threads = new ArrayList<>();

                long start = System.nanoTime();

                // Créer 1000 Virtual Threads
                for (int j = 0; j < 1000; j++) {

                    SingletonProvider<?> singleton = singletons.get(i);

                    Thread thread = Thread.ofVirtual().start(() -> {
                        Object instance = singleton.getSingletonInstance();
                        instances.add(instance);
                    });

                    threads.add(thread);
                }

                // Attendre la fin des 1000 threads
                for (Thread thread : threads) {
                    thread.join();
                }

                long end = System.nanoTime();

                // Compter les instances distinctes
                Set<Object> uniqueInstances =
                        Collections.newSetFromMap(new IdentityHashMap<>());

                uniqueInstances.addAll(instances);

                System.out.println("Test : " + test);
                System.out.println("Instances distinctes : " + uniqueInstances.size());
                System.out.println("Temps : " + (end - start) / 1_000_000 + " ms");
            }
        }
    }
}