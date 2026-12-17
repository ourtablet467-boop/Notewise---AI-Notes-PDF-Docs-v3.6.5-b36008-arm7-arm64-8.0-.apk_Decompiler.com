package com.yygg.note.app.api.dto.proto;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum d0 implements com.google.protobuf.s0 {
    WIRE_DEVICE_PLATFORM_UNKNOWN(0),
    WIRE_DEVICE_PLATFORM_IOS(1),
    WIRE_DEVICE_PLATFORM_ANDROID(2),
    UNRECOGNIZED(-1);

    public static final int WIRE_DEVICE_PLATFORM_ANDROID_VALUE = 2;
    public static final int WIRE_DEVICE_PLATFORM_IOS_VALUE = 1;
    public static final int WIRE_DEVICE_PLATFORM_UNKNOWN_VALUE = 0;
    private static final com.google.protobuf.t0 internalValueMap = new com.google.protobuf.t0() { // from class: com.yygg.note.app.api.dto.proto.d0.a
        public d0 findValueByNumber(int i11) {
            return d0.forNumber(i11);
        }
    };
    private final int value;

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class b implements com.google.protobuf.u0 {
        static final com.google.protobuf.u0 INSTANCE = new b();

        private b() {
        }

        @Override // com.google.protobuf.u0
        public boolean isInRange(int i11) {
            return d0.forNumber(i11) != null;
        }
    }

    d0(int i11) {
        this.value = i11;
    }

    public static d0 forNumber(int i11) {
        if (i11 == 0) {
            return WIRE_DEVICE_PLATFORM_UNKNOWN;
        }
        if (i11 == 1) {
            return WIRE_DEVICE_PLATFORM_IOS;
        }
        if (i11 != 2) {
            return null;
        }
        return WIRE_DEVICE_PLATFORM_ANDROID;
    }

    public static com.google.protobuf.t0 internalGetValueMap() {
        return internalValueMap;
    }

    public static com.google.protobuf.u0 internalGetVerifier() {
        return b.INSTANCE;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static d0 valueOf(int i11) {
        return forNumber(i11);
    }
}
