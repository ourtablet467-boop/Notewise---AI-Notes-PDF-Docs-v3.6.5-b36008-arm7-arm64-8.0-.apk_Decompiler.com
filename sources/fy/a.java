package fy;

import com.huawei.hms.mlsdk.common.internal.client.event.MonitorResult;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f19527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f19528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f19529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ a[] f19530e;

    static {
        a aVar = new a("EMPTY", 0);
        f19527b = aVar;
        a aVar2 = new a("MIXED_MIME_TYPE", 1);
        f19528c = aVar2;
        a aVar3 = new a(MonitorResult.SUCCESS, 2);
        f19529d = aVar3;
        f19530e = new a[]{aVar, aVar2, aVar3};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f19530e.clone();
    }
}
