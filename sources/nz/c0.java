package nz;

import com.google.protobuf.e2;
import com.google.protobuf.r1;
import com.google.protobuf.x1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c0 extends com.google.protobuf.l0 implements x1 {
    private static final c0 DEFAULT_INSTANCE;
    private static volatile e2 PARSER = null;
    public static final int PER_COLLECTION_SYNC_SETTINGS_FIELD_NUMBER = 1;
    private r1 perCollectionSyncSettings_ = r1.f9995c;

    static {
        c0 c0Var = new c0();
        DEFAULT_INSTANCE = c0Var;
        com.google.protobuf.l0.registerDefaultInstance(c0.class, c0Var);
    }

    public static r1 l(c0 c0Var) {
        r1 r1Var = c0Var.perCollectionSyncSettings_;
        if (!r1Var.f9996b) {
            c0Var.perCollectionSyncSettings_ = r1Var.e();
        }
        return c0Var.perCollectionSyncSettings_;
    }

    public static c0 m() {
        return DEFAULT_INSTANCE;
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"perCollectionSyncSettings_", b0.f31087a});
            case 3:
                return new c0();
            case 4:
                return new a0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (c0.class) {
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

    public final e0 n(String str, e0 e0Var) {
        r1 r1Var = this.perCollectionSyncSettings_;
        return r1Var.containsKey(str) ? (e0) r1Var.get(str) : e0Var;
    }
}
