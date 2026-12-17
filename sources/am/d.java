package am;

import oa.sa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ d[] f418d;

    static {
        d dVar = new d("ALIGN_BALLOON", 0);
        f416b = dVar;
        d dVar2 = new d("ALIGN_ANCHOR", 1);
        f417c = dVar2;
        d[] dVarArr = {dVar, dVar2};
        f418d = dVarArr;
        sa.a(dVarArr);
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f418d.clone();
    }
}
