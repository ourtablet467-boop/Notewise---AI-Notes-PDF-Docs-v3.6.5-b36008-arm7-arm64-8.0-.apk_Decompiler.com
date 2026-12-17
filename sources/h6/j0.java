package h6;

import oa.sa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ j0[] f22104b;

    /* JADX INFO: Fake field, exist only in values array */
    j0 EF9;

    static {
        j0[] j0VarArr = {new j0("NOT_APPLIED", 0), new j0("APPLIED_IMMEDIATELY", 1), new j0("APPLIED_FOR_NEXT_RUN", 2)};
        f22104b = j0VarArr;
        sa.a(j0VarArr);
    }

    public static j0 valueOf(String str) {
        return (j0) Enum.valueOf(j0.class, str);
    }

    public static j0[] values() {
        return (j0[]) f22104b.clone();
    }
}
