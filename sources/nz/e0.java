package nz;

import com.google.protobuf.e2;
import com.google.protobuf.x1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class e0 extends com.google.protobuf.l0 implements x1 {
    private static final e0 DEFAULT_INSTANCE;
    public static final int LAST_RECONCILIATION_TIMESTAMP_FIELD_NUMBER = 1;
    public static final int NEXT_CURSOR_START_AFTER_TIMESTAMP_FIELD_NUMBER = 2;
    private static volatile e2 PARSER;
    private int bitField0_;
    private long lastReconciliationTimestamp_;
    private long nextCursorStartAfterTimestamp_;

    static {
        e0 e0Var = new e0();
        DEFAULT_INSTANCE = e0Var;
        com.google.protobuf.l0.registerDefaultInstance(e0.class, e0Var);
    }

    public static void l(e0 e0Var, long j11) {
        e0Var.bitField0_ |= 1;
        e0Var.lastReconciliationTimestamp_ = j11;
    }

    public static void m(e0 e0Var, long j11) {
        e0Var.bitField0_ |= 2;
        e0Var.nextCursorStartAfterTimestamp_ = j11;
    }

    public static e0 n() {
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"bitField0_", "lastReconciliationTimestamp_", "nextCursorStartAfterTimestamp_"});
            case 3:
                return new e0();
            case 4:
                return new d0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (e0.class) {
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

    public final long o() {
        return this.lastReconciliationTimestamp_;
    }

    public final long p() {
        return this.nextCursorStartAfterTimestamp_;
    }
}
