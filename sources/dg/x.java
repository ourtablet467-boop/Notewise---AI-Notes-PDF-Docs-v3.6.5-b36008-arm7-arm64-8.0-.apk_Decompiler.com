package dg;

import com.google.protobuf.x0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class x implements x0 {
    @Override // com.google.protobuf.x0
    public final Object a(Object obj) {
        a0 a0VarA = a0.a(((Integer) obj).intValue());
        if (a0VarA == null) {
            a0VarA = a0.SESSION_VERBOSITY_NONE;
        }
        return a0VarA;
    }
}
