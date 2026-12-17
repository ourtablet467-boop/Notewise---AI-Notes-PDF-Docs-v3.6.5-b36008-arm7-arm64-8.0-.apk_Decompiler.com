package wh;

import hd.d;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f44268b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f44269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f44270d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f44271a = new d(5);

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f44269c = iAvailableProcessors + 1;
        f44270d = (iAvailableProcessors * 2) + 1;
    }
}
