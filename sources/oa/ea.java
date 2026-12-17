package oa;

import java.util.Locale;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class ea {
    public static com.google.common.util.concurrent.s0 a(int i11, String str) {
        Boolean bool = Boolean.TRUE;
        String strConcat = str.concat(" #%d");
        String.format(Locale.ROOT, strConcat, 0);
        return new com.google.common.util.concurrent.s0(new vm.a(i11), strConcat, strConcat != null ? new AtomicLong(0L) : null, bool);
    }
}
