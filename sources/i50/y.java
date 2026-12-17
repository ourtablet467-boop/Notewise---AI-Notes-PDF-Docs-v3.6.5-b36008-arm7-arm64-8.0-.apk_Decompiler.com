package i50;

import oa.sa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ y[] f23051b;

    /* JADX INFO: Fake field, exist only in values array */
    y EF5;

    static {
        y[] yVarArr = {new y("INVARIANT", 0), new y("IN", 1), new y("OUT", 2)};
        f23051b = yVarArr;
        sa.a(yVarArr);
    }

    public static y valueOf(String str) {
        return (y) Enum.valueOf(y.class, str);
    }

    public static y[] values() {
        return (y[]) f23051b.clone();
    }
}
