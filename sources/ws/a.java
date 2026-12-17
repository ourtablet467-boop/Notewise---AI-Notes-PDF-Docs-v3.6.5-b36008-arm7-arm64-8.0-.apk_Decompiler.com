package ws;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f44524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f44525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f44526d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f44527e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ a[] f44528f;

    static {
        a aVar = new a(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0);
        f44524b = aVar;
        a aVar2 = new a("TOO_MANY_VIEWERS", 1);
        f44525c = aVar2;
        a aVar3 = new a("TOO_MANY_EDITORS", 2);
        f44526d = aVar3;
        a aVar4 = new a("TOO_LARGE_PDF_FOR_PUBLIC_SHARING", 3);
        f44527e = aVar4;
        f44528f = new a[]{aVar, aVar2, aVar3, aVar4};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f44528f.clone();
    }
}
