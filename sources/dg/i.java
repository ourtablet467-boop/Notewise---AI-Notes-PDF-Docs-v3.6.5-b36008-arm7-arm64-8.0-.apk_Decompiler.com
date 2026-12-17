package dg;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public enum i implements s0 {
    APPLICATION_PROCESS_STATE_UNKNOWN(0),
    FOREGROUND(1),
    BACKGROUND(2),
    FOREGROUND_BACKGROUND(3);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16964b;

    i(int i11) {
        this.f16964b = i11;
    }

    @Override // com.google.protobuf.s0
    public final int getNumber() {
        return this.f16964b;
    }
}
