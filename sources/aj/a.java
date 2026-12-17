package aj;

import oa.sa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum a {
    Fire(2),
    Android(1),
    Huawei(13);

    private static final /* synthetic */ w40.a $ENTRIES = sa.a(values());
    private final int value;

    a(int i11) {
        this.value = i11;
    }

    public static w40.a getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
