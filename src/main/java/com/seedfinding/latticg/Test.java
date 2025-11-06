package com.seedfinding.latticg;

import com.seedfinding.latticg.math.component.BigVector;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Random;

public class Test {
    public static void main(String[] args) throws IOException {
        final float EPSILON = 0x1.0p-24f;

        JavaRandomReverser reverser = new JavaRandomReverser(new ArrayList<>());
        Random rand = new Random((0x6042a6de96aL * 0xe7a191a625d9L + 0x6d6acc228a56L) ^ 0x5deece66dL);
        float firstPitch = (rand.nextFloat() - rand.nextFloat()) * 0.2f + 1;
        for (int i = 0; i < 200; i++) {
            rand.nextInt();
        }
        float secondPitch = (rand.nextFloat() - rand.nextFloat()) * 0.2f + 1;

        float firstFloatMin = (firstPitch - 1) * 5 - (5 * EPSILON);
        float firstFloatMax = (firstPitch - 1) * 5 + (5 * EPSILON);
        float secondFloatMin = (secondPitch - 1) * 5 - (5 * EPSILON);
        float secondFloatMax = (secondPitch - 1) * 5 + (5 * EPSILON);
        System.out.println(firstFloatMin + ", " + firstFloatMax + ", " + secondFloatMin + ", " + secondFloatMax);
        reverser.addNextFloatDifferenceCalls(firstFloatMin, firstFloatMax, true, true, false);
        reverser.addUnmeasuredSeeds(200);
        reverser.addNextFloatDifferenceCalls(secondFloatMin, secondFloatMax, true, true, false);
        reverser.findAllValidSeeds().forEach(System.out::println);

//        try (PrintWriter bw = new PrintWriter(new FileWriter(new File("villager_lattice_data.csv")))) {
//            bw.println("l00,l01,l02,l10,l11,l12,l20,l21,l22,li00,li01,li02,li10,li11,li12,li20,li21,li22,o1,o2");
//            for (int ticks = 80; ticks <= 1080; ticks++) {
//                JavaRandomReverser reverser = new JavaRandomReverser(new ArrayList<>());
//                int calls = ticks * 2;
//                reverser.addNextFloatDifferenceCalls(0.5f - (5 * EPSILON), 0.5f + (5 * EPSILON), true, true, false);
//                reverser.addUnmeasuredSeeds(calls);
//                reverser.addNextFloatDifferenceCalls(0.5f - (5 * EPSILON), 0.5f + (5 * EPSILON), true, true, false);
//                RandomReverser.GenerationInfo generationInfo = reverser.createGenerationInfo();
//                generationInfo.offset = new BigVector(generationInfo.offset.get(1), generationInfo.offset.get(2));
//                bw.println(generationInfo.toString().replaceAll("[{} ]", ""));
//            }
//        }

    }
}
