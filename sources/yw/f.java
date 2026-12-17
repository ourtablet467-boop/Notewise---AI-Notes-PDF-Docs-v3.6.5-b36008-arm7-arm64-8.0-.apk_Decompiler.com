package yw;

import com.huawei.hms.mlsdk.common.internal.client.event.MonitorResult;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f47162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f47163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f47164d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ f[] f47165e;

    static {
        f fVar = new f(MonitorResult.SUCCESS, 0);
        f47162b = fVar;
        f fVar2 = new f("MULTIPLE_FONTS", 1);
        f47163c = fVar2;
        f fVar3 = new f("FAILURE", 2);
        f47164d = fVar3;
        f47165e = new f[]{fVar, fVar2, fVar3};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f47165e.clone();
    }
}
