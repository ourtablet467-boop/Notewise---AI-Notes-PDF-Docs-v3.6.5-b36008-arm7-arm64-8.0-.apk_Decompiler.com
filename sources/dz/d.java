package dz;

import com.google.protobuf.e2;
import com.google.protobuf.h0;
import com.google.protobuf.k0;
import com.google.protobuf.l0;
import com.google.protobuf.x1;
import cy.o3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends l0 implements x1 {
    private static final d DEFAULT_INSTANCE;
    public static final int HAS_TOO_MANY_PAGES_FIELD_NUMBER = 4;
    public static final int NOTE_INFO_FIELD_NUMBER = 2;
    public static final int PAGE_COUNT_TO_INSERT_FIELD_NUMBER = 3;
    private static volatile e2 PARSER = null;
    public static final int TARGET_FIELD_NUMBER = 1;
    private int bitField0_;
    private boolean hasTooManyPages_;
    private o3 noteInfo_;
    private int pageCountToInsert_;
    private b target_;

    static {
        d dVar = new d();
        DEFAULT_INSTANCE = dVar;
        l0.registerDefaultInstance(d.class, dVar);
    }

    public static void l(d dVar, boolean z5) {
        dVar.hasTooManyPages_ = z5;
    }

    public static void m(d dVar, o3 o3Var) {
        dVar.getClass();
        o3Var.getClass();
        dVar.noteInfo_ = o3Var;
        dVar.bitField0_ |= 2;
    }

    public static void n(d dVar, int i11) {
        dVar.pageCountToInsert_ = i11;
    }

    public static void o(d dVar, b bVar) {
        dVar.getClass();
        bVar.getClass();
        dVar.target_ = bVar;
        dVar.bitField0_ |= 1;
    }

    public static c s() {
        return (c) DEFAULT_INSTANCE.createBuilder();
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
                return l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u0004\u0004\u0007", new Object[]{"bitField0_", "target_", "noteInfo_", "pageCountToInsert_", "hasTooManyPages_"});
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

    public final boolean p() {
        return this.hasTooManyPages_;
    }

    public final int q() {
        return this.pageCountToInsert_;
    }

    public final b r() {
        b bVarQ = this.target_;
        if (bVarQ == null) {
            bVarQ = b.q();
        }
        return bVarQ;
    }
}
