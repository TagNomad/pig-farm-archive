package com.example.pigfarm.common;

public final class PageUtils {
    private PageUtils() {
    }

    public static int normalizePage(Integer page) {
        return page == null || page < 1 ? 1 : page;
    }

    public static int normalizeSize(Integer size) {
        if (size == null || size < 1) {
            return 10;
        }
        return Math.min(size, 100);
    }

    public static int offset(int page, int size) {
        return (page - 1) * size;
    }
}
