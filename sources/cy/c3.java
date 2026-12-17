package cy;

import xh.ILq.ctspoNwSI;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum c3 implements com.google.protobuf.s0 {
    DATA_LOADING_STATE_UNKNOWN(0),
    f15789d(1),
    DATA_LOADING_STATE_LOADED(2),
    DATA_LOADING_STATE_FAILED(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15794b;

    c3(int i11) {
        this.f15794b = i11;
    }

    public static c3 a(int i11) {
        if (i11 == 0) {
            return DATA_LOADING_STATE_UNKNOWN;
        }
        if (i11 == 1) {
            return f15789d;
        }
        if (i11 == 2) {
            return DATA_LOADING_STATE_LOADED;
        }
        if (i11 != 3) {
            return null;
        }
        return DATA_LOADING_STATE_FAILED;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f15794b;
        }
        throw new IllegalArgumentException(ctspoNwSI.pfVTbMnpaLSEamX);
    }
}
