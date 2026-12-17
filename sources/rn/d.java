package rn;

import com.google.protobuf.e2;
import com.google.protobuf.h0;
import com.google.protobuf.k0;
import com.google.protobuf.l0;
import com.google.protobuf.x1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends l0 implements x1 {
    private static final d DEFAULT_INSTANCE;
    private static volatile e2 PARSER = null;
    public static final int TIMESTAMP_FIELD_NUMBER = 3;
    public static final int USER_DATA_FIELD_NUMBER = 1;
    public static final int USER_LOCATION_FIELD_NUMBER = 2;
    private int bitField0_;
    private long timestamp_;
    private h userData_;
    private j userLocation_;

    static {
        d dVar = new d();
        DEFAULT_INSTANCE = dVar;
        l0.registerDefaultInstance(d.class, dVar);
    }

    public static void l(d dVar, long j11) {
        dVar.timestamp_ = j11;
    }

    public static void m(d dVar, h hVar) {
        dVar.getClass();
        hVar.getClass();
        dVar.userData_ = hVar;
        dVar.bitField0_ |= 1;
    }

    public static void n(d dVar, j jVar) {
        dVar.getClass();
        jVar.getClass();
        dVar.userLocation_ = jVar;
        dVar.bitField0_ |= 2;
    }

    public static d o() {
        return DEFAULT_INSTANCE;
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
                return l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u0002", new Object[]{"bitField0_", "userData_", "userLocation_", "timestamp_"});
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

    public final h p() {
        h hVarR = this.userData_;
        if (hVarR == null) {
            hVarR = h.r();
        }
        return hVarR;
    }

    public final j q() {
        j jVarP = this.userLocation_;
        if (jVarP == null) {
            jVarP = j.p();
        }
        return jVarP;
    }

    public final boolean r() {
        return (this.bitField0_ & 2) != 0;
    }
}
