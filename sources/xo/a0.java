package xo;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum a0 implements s0 {
    f45290c(0),
    CONVERSION_STATE_UPLOADING(1),
    CONVERSION_STATE_PROCESSING(2),
    CONVERSION_STATE_DOWNLOADING(3),
    CONVERSION_STATE_COMPLETED(4),
    CONVERSION_STATE_ERROR(5),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f45298b;

    a0(int i11) {
        this.f45298b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f45298b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
