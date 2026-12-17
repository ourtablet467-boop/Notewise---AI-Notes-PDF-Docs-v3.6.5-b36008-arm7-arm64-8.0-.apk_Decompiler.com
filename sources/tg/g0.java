package tg;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g0 extends com.google.protobuf.l0 implements com.google.protobuf.x1 {
    private static final g0 DEFAULT_INSTANCE;
    public static final int FIELDS_FIELD_NUMBER = 1;
    private static volatile com.google.protobuf.e2 PARSER;
    private com.google.protobuf.r1 fields_ = com.google.protobuf.r1.f9995c;

    static {
        g0 g0Var = new g0();
        DEFAULT_INSTANCE = g0Var;
        com.google.protobuf.l0.registerDefaultInstance(g0.class, g0Var);
    }

    public static com.google.protobuf.r1 l(g0 g0Var) {
        com.google.protobuf.r1 r1Var = g0Var.fields_;
        if (!r1Var.f9996b) {
            g0Var.fields_ = r1Var.e();
        }
        return g0Var.fields_;
    }

    public static g0 m() {
        return DEFAULT_INSTANCE;
    }

    public static e0 r() {
        return (e0) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    @Override // com.google.protobuf.l0
    public final Object dynamicMethod(com.google.protobuf.k0 k0Var, Object obj, Object obj2) {
        com.google.protobuf.e2 h0Var;
        switch (k0Var.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"fields_", f0.f40387a});
            case 3:
                return new g0();
            case 4:
                return new e0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.protobuf.e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (g0.class) {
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

    public final int n() {
        return this.fields_.size();
    }

    public final Map o() {
        return Collections.unmodifiableMap(this.fields_);
    }

    public final l2 p(String str) {
        str.getClass();
        com.google.protobuf.r1 r1Var = this.fields_;
        if (r1Var.containsKey(str)) {
            return (l2) r1Var.get(str);
        }
        return null;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final l2 q(String str) {
        str.getClass();
        com.google.protobuf.r1 r1Var = this.fields_;
        if (r1Var.containsKey(str)) {
            return (l2) r1Var.get(str);
        }
        throw new IllegalArgumentException();
    }
}
