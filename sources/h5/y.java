package h5;

import oa.sa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y f22005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final y f22006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final y f22007d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ y[] f22008e;

    static {
        y yVar = new y("AUTOMATIC", 0);
        f22005b = yVar;
        y yVar2 = new y("TRUNCATE", 1);
        f22006c = yVar2;
        y yVar3 = new y("WRITE_AHEAD_LOGGING", 2);
        f22007d = yVar3;
        y[] yVarArr = {yVar, yVar2, yVar3};
        f22008e = yVarArr;
        sa.a(yVarArr);
    }

    public static y valueOf(String str) {
        return (y) Enum.valueOf(y.class, str);
    }

    public static y[] values() {
        return (y[]) f22008e.clone();
    }
}
