package br;

import com.google.protobuf.e2;
import com.google.protobuf.h0;
import com.google.protobuf.k0;
import com.google.protobuf.l0;
import com.google.protobuf.x1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class p extends l0 implements x1 {
    private static final p DEFAULT_INSTANCE;
    public static final int GENERATE_PODCAST_FIELD_NUMBER = 1;
    private static volatile e2 PARSER;
    private int valueCase_ = 0;
    private Object value_;

    static {
        p pVar = new p();
        DEFAULT_INSTANCE = pVar;
        l0.registerDefaultInstance(p.class, pVar);
    }

    public static void l(p pVar, o oVar) {
        pVar.getClass();
        oVar.getClass();
        pVar.value_ = oVar;
        pVar.valueCase_ = 1;
    }

    public static l o() {
        return (l) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    @Override // com.google.protobuf.l0
    public final Object dynamicMethod(k0 k0Var, Object obj, Object obj2) {
        e2 h0Var;
        switch (k0Var.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001<\u0000", new Object[]{"value_", "valueCase_", o.class});
            case 3:
                return new p();
            case 4:
                return new l(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (p.class) {
                    try {
                        h0Var = PARSER;
                        if (h0Var == null) {
                            h0Var = new h0(DEFAULT_INSTANCE);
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

    public final o m() {
        return this.valueCase_ == 1 ? (o) this.value_ : o.n();
    }

    public final boolean n() {
        return this.valueCase_ == 1;
    }
}
