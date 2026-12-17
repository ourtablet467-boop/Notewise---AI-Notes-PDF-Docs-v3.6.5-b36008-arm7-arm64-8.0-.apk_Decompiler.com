package am;

import oa.sa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y f496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ y[] f497c;

    static {
        y yVar = new y("START", 0);
        f496b = yVar;
        y[] yVarArr = {yVar, new y("END", 1), new y("TOP", 2), new y("BOTTOM", 3)};
        f497c = yVarArr;
        sa.a(yVarArr);
    }

    public static y valueOf(String str) {
        return (y) Enum.valueOf(y.class, str);
    }

    public static y[] values() {
        return (y[]) f497c.clone();
    }
}
