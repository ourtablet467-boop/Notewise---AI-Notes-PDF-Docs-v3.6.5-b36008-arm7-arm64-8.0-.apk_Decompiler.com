package im;

import oa.sa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f23450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f23451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ i[] f23452d;

    static {
        i iVar = new i("ASC", 0);
        f23450b = iVar;
        i iVar2 = new i("DESC", 1);
        f23451c = iVar2;
        i[] iVarArr = {iVar, iVar2};
        f23452d = iVarArr;
        sa.a(iVarArr);
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f23452d.clone();
    }
}
