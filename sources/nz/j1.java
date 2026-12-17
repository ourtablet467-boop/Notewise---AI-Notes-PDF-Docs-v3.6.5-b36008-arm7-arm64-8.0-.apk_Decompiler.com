package nz;

import com.google.protobuf.e2;
import com.google.protobuf.x1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class j1 extends com.google.protobuf.l0 implements x1 {
    private static final j1 DEFAULT_INSTANCE;
    public static final int LAST_USED_TIMESTAMP_FIELD_NUMBER = 1;
    private static volatile e2 PARSER = null;
    public static final int SYSTEM_STICKER_ID_FIELD_NUMBER = 2;
    private long lastUsedTimestamp_;
    private String systemStickerId_ = "";

    static {
        j1 j1Var = new j1();
        DEFAULT_INSTANCE = j1Var;
        com.google.protobuf.l0.registerDefaultInstance(j1.class, j1Var);
    }

    public static void l(j1 j1Var, long j11) {
        j1Var.lastUsedTimestamp_ = j11;
    }

    public static void m(j1 j1Var, String str) {
        j1Var.getClass();
        str.getClass();
        j1Var.systemStickerId_ = str;
    }

    public static i1 p() {
        return (i1) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    @Override // com.google.protobuf.l0
    public final Object dynamicMethod(com.google.protobuf.k0 k0Var, Object obj, Object obj2) {
        e2 h0Var;
        switch (k0Var.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002Ȉ", new Object[]{"lastUsedTimestamp_", "systemStickerId_"});
            case 3:
                return new j1();
            case 4:
                return new i1(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (j1.class) {
                    try {
                        h0Var = PARSER;
                        if (h0Var == null) {
                            h0Var = new com.google.protobuf.h0(DEFAULT_INSTANCE);
                            PARSER = h0Var;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return h0Var;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final long n() {
        return this.lastUsedTimestamp_;
    }

    public final String o() {
        return this.systemStickerId_;
    }
}
