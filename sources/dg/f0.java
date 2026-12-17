package dg;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public enum f0 implements s0 {
    SOURCE_UNKNOWN(0),
    FL_LEGACY_V1(1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16952b;

    f0(int i11) {
        this.f16952b = i11;
    }

    @Override // com.google.protobuf.s0
    public final int getNumber() {
        return this.f16952b;
    }
}
