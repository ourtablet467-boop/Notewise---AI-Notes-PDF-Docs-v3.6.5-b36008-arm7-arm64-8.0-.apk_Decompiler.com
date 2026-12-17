package am;

import oa.sa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ s[] f481b;

    /* JADX INFO: Fake field, exist only in values array */
    s EF9;

    static {
        s[] sVarArr = {new s("START", 0), new s("END", 1), new s("TOP", 2), new s("BOTTOM", 3)};
        f481b = sVarArr;
        sa.a(sVarArr);
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) f481b.clone();
    }
}
