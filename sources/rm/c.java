package rm;

import oa.sa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f38301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f38302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ c[] f38303d;

    static {
        c cVar = new c("SEQUENTIAL", 0);
        f38301b = cVar;
        c cVar2 = new c("PARALLEL", 1);
        f38302c = cVar2;
        c[] cVarArr = {cVar, cVar2};
        f38303d = cVarArr;
        sa.a(cVarArr);
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f38303d.clone();
    }
}
