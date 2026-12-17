package p50;

import oa.sa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f34282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f34283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f34284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ a[] f34285e;

    static {
        a aVar = new a("SUSPEND", 0);
        f34282b = aVar;
        a aVar2 = new a("DROP_OLDEST", 1);
        f34283c = aVar2;
        a aVar3 = new a("DROP_LATEST", 2);
        f34284d = aVar3;
        a[] aVarArr = {aVar, aVar2, aVar3};
        f34285e = aVarArr;
        sa.a(aVarArr);
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f34285e.clone();
    }
}
