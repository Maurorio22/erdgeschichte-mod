package com.erdgeschichte.worldgen.feature;

/** Einfaches, nur von Weltkoordinaten und Seed abhängiges 2D-Wertrauschen (stetig über Chunkgrenzen hinweg). */
final class Noise2D {
    private Noise2D() {}

    private static double hash(long seed, int salt, int ix, int iz) {
        long h = seed ^ (salt * 0x9E3779B97F4A7C15L) ^ (ix * 0xC2B2AE3D27D4EB4FL) ^ (iz * 0x165667B19E3779F9L);
        h ^= h >>> 33; h *= 0xff51afd7ed558ccdL;
        h ^= h >>> 33; h *= 0xc4ceb9fe1a85ec53L;
        h ^= h >>> 33;
        return (h >>> 11) * (1.0 / (1L << 53));
    }

    private static double smooth(double t) {
        return t * t * (3.0 - 2.0 * t);
    }

    /** Wert zwischen 0 und 1; scale = Zellgröße in Blöcken. */
    static double value(long seed, int salt, int x, int z, int scale) {
        int gx = Math.floorDiv(x, scale), gz = Math.floorDiv(z, scale);
        double fx = smooth((x - gx * scale) / (double) scale);
        double fz = smooth((z - gz * scale) / (double) scale);
        double a = hash(seed, salt, gx, gz), b = hash(seed, salt, gx + 1, gz);
        double c = hash(seed, salt, gx, gz + 1), d = hash(seed, salt, gx + 1, gz + 1);
        double top = a + (b - a) * fx, bottom = c + (d - c) * fx;
        return top + (bottom - top) * fz;
    }
}
