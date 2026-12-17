package dq;

import com.google.protobuf.e1;
import com.google.protobuf.e2;
import com.google.protobuf.h0;
import com.google.protobuf.k0;
import com.google.protobuf.l0;
import com.google.protobuf.x1;
import java.util.ArrayList;
import java.util.List;
import w70.kPhI.mpuninjbYrVp;
import xy.o2;
import xy.q2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends l0 implements x1 {
    public static final int BLOCKS_FIELD_NUMBER = 3;
    public static final int CREATION_TIMESTAMP_FIELD_NUMBER = 2;
    private static final d DEFAULT_INSTANCE;
    public static final int GROUPS_FIELD_NUMBER = 4;
    public static final int ID_FIELD_NUMBER = 1;
    private static volatile e2 PARSER;
    private long creationTimestamp_;
    private String id_ = mpuninjbYrVp.fKjO;
    private e1 blocks_ = l0.emptyProtobufList();
    private e1 groups_ = l0.emptyProtobufList();

    static {
        d dVar = new d();
        DEFAULT_INSTANCE = dVar;
        l0.registerDefaultInstance(d.class, dVar);
    }

    public static void l(d dVar, ArrayList arrayList) {
        e1 e1Var = dVar.blocks_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            dVar.blocks_ = l0.mutableCopy(e1Var);
        }
        com.google.protobuf.c.addAll(arrayList, dVar.blocks_);
    }

    public static void m(d dVar, Iterable iterable) {
        e1 e1Var = dVar.groups_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            dVar.groups_ = l0.mutableCopy(e1Var);
        }
        com.google.protobuf.c.addAll(iterable, dVar.groups_);
    }

    public static void n(d dVar, long j11) {
        dVar.creationTimestamp_ = j11;
    }

    public static void o(d dVar, String str) {
        dVar.getClass();
        str.getClass();
        dVar.id_ = str;
    }

    public static c s() {
        return (c) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // com.google.protobuf.l0
    public final Object dynamicMethod(k0 k0Var, Object obj, Object obj2) {
        e2 h0Var;
        switch (k0Var.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0002\u0000\u0001Ȉ\u0002\u0002\u0003\u001b\u0004\u001b", new Object[]{"id_", "creationTimestamp_", "blocks_", o2.class, "groups_", q2.class});
            case 3:
                return new d();
            case 4:
                return new c(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (d.class) {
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

    public final long getCreationTimestamp() {
        return this.creationTimestamp_;
    }

    public final String getId() {
        return this.id_;
    }

    public final int p() {
        return this.blocks_.size();
    }

    public final List q() {
        return this.blocks_;
    }

    public final e1 r() {
        return this.groups_;
    }
}
