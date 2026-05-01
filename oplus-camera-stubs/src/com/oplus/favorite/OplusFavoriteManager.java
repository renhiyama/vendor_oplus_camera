package com.oplus.favorite;

public class OplusFavoriteManager {
    private static final com.oplus.favorite.OplusFavoriteManager INSTANCE = new com.oplus.favorite.OplusFavoriteManager();
    public OplusFavoriteManager() {}
    public static com.oplus.favorite.OplusFavoriteManager getInstance() { return INSTANCE; }
}
