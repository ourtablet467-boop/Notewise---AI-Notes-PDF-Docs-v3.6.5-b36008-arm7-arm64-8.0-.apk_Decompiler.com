package br;

import com.google.protobuf.e1;
import com.google.protobuf.e2;
import com.google.protobuf.h0;
import com.google.protobuf.k0;
import com.google.protobuf.l0;
import com.google.protobuf.x1;
import oq.TPLH.OKzW;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends l0 implements x1 {
    public static final int CORRECT_OPTION_INDEX_FIELD_NUMBER = 4;
    private static final f DEFAULT_INSTANCE;
    public static final int ID_FIELD_NUMBER = 1;
    public static final int OPTION_FIELD_NUMBER = 3;
    private static volatile e2 PARSER = null;
    public static final int STEM_FIELD_NUMBER = 2;
    public static final int USER_SELECTED_OPTION_INDEX_FIELD_NUMBER = 5;
    private int bitField0_;
    private int correctOptionIndex_;
    private int userSelectedOptionIndex_;
    private String id_ = "";
    private String stem_ = "";
    private e1 option_ = l0.emptyProtobufList();

    static {
        f fVar = new f();
        DEFAULT_INSTANCE = fVar;
        l0.registerDefaultInstance(f.class, fVar);
    }

    public static void l(f fVar, Iterable iterable) {
        e1 e1Var = fVar.option_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            fVar.option_ = l0.mutableCopy(e1Var);
        }
        com.google.protobuf.c.addAll(iterable, fVar.option_);
    }

    public static void m(int i11, f fVar) {
        fVar.correctOptionIndex_ = i11;
    }

    public static void n(f fVar, String str) {
        fVar.getClass();
        str.getClass();
        fVar.id_ = str;
    }

    public static void o(f fVar, String str) {
        fVar.getClass();
        str.getClass();
        fVar.stem_ = str;
    }

    public static void p(int i11, f fVar) {
        fVar.bitField0_ |= 1;
        fVar.userSelectedOptionIndex_ = i11;
    }

    public static e w() {
        return (e) DEFAULT_INSTANCE.createBuilder();
    }

    public final String getId() {
        return this.id_;
    }

    public final String getStem() {
        return this.stem_;
    }

    public final int q() {
        return this.correctOptionIndex_;
    }

    public final String r(int i11) {
        return (String) this.option_.get(i11);
    }

    public final int s() {
        return this.option_.size();
    }

    public final e1 t() {
        return this.option_;
    }

    public final int u() {
        return this.userSelectedOptionIndex_;
    }

    public final boolean v() {
        return (this.bitField0_ & 1) != 0;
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
                return l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003Ț\u0004\u0004\u0005င\u0000", new Object[]{OKzW.KimqeufYG, "id_", "stem_", "option_", "correctOptionIndex_", "userSelectedOptionIndex_"});
            case 3:
                return new f();
            case 4:
                return new e(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (f.class) {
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
}
