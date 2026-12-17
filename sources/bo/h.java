package bo;

import com.google.protobuf.e1;
import com.google.protobuf.e2;
import com.google.protobuf.x1;
import java.util.ArrayList;
import java.util.List;
import xy.o2;
import xy.q2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends com.google.protobuf.l0 implements x1 {
    public static final int BLOCKS_FIELD_NUMBER = 1;
    private static final h DEFAULT_INSTANCE;
    public static final int GROUPS_FIELD_NUMBER = 2;
    private static volatile e2 PARSER;
    private e1 blocks_ = com.google.protobuf.l0.emptyProtobufList();
    private e1 groups_ = com.google.protobuf.l0.emptyProtobufList();

    static {
        h hVar = new h();
        DEFAULT_INSTANCE = hVar;
        com.google.protobuf.l0.registerDefaultInstance(h.class, hVar);
    }

    public static void l(h hVar, ArrayList arrayList) {
        e1 e1Var = hVar.blocks_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            hVar.blocks_ = com.google.protobuf.l0.mutableCopy(e1Var);
        }
        com.google.protobuf.c.addAll(arrayList, hVar.blocks_);
    }

    public static void m(h hVar, Iterable iterable) {
        e1 e1Var = hVar.groups_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            hVar.groups_ = com.google.protobuf.l0.mutableCopy(e1Var);
        }
        com.google.protobuf.c.addAll(iterable, hVar.groups_);
    }

    public static void n(h hVar) {
        hVar.getClass();
        hVar.blocks_ = com.google.protobuf.l0.emptyProtobufList();
    }

    public static h p() {
        return DEFAULT_INSTANCE;
    }

    public static g r() {
        return (g) DEFAULT_INSTANCE.createBuilder();
    }

    public static h s(byte[] bArr) {
        return (h) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr);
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001b\u0002\u001b", new Object[]{"blocks_", o2.class, "groups_", q2.class});
            case 3:
                return new h();
            case 4:
                return new g(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (h.class) {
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

    public final List o() {
        return this.blocks_;
    }

    public final e1 q() {
        return this.groups_;
    }
}
