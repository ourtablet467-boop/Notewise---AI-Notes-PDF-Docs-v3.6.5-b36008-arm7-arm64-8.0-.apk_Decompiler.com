package u40;

import oa.sa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f40975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f40976c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f40977d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ a[] f40978e;

    static {
        a aVar = new a("COROUTINE_SUSPENDED", 0);
        f40975b = aVar;
        a aVar2 = new a("UNDECIDED", 1);
        f40976c = aVar2;
        a aVar3 = new a("RESUMED", 2);
        f40977d = aVar3;
        a[] aVarArr = {aVar, aVar2, aVar3};
        f40978e = aVarArr;
        sa.a(aVarArr);
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f40978e.clone();
    }
}
