package dz;

import com.google.protobuf.e2;
import com.google.protobuf.h0;
import com.google.protobuf.k0;
import com.google.protobuf.l0;
import com.google.protobuf.x1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends l0 implements x1 {
    public static final int AFTER_PAGE_ID_FIELD_NUMBER = 4;
    public static final int AT_BEGINNING_FIELD_NUMBER = 2;
    public static final int AT_END_FIELD_NUMBER = 3;
    private static final b DEFAULT_INSTANCE;
    public static final int NOTE_ID_FIELD_NUMBER = 1;
    private static volatile e2 PARSER;
    private Object type_;
    private int typeCase_ = 0;
    private String noteId_ = "";

    static {
        b bVar = new b();
        DEFAULT_INSTANCE = bVar;
        l0.registerDefaultInstance(b.class, bVar);
    }

    public static void l(b bVar, String str) {
        bVar.getClass();
        str.getClass();
        bVar.typeCase_ = 4;
        bVar.type_ = str;
    }

    public static void m(b bVar) {
        bVar.typeCase_ = 2;
        bVar.type_ = Boolean.TRUE;
    }

    public static void n(b bVar) {
        bVar.typeCase_ = 3;
        bVar.type_ = Boolean.TRUE;
    }

    public static void o(b bVar, String str) {
        bVar.getClass();
        str.getClass();
        bVar.noteId_ = str;
    }

    public static b q() {
        return DEFAULT_INSTANCE;
    }

    public static a v() {
        return (a) DEFAULT_INSTANCE.createBuilder();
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
                return l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002:\u0000\u0003:\u0000\u0004Ȼ\u0000", new Object[]{"type_", "typeCase_", "noteId_"});
            case 3:
                return new b();
            case 4:
                return new a(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (b.class) {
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

    public final String getNoteId() {
        return this.noteId_;
    }

    public final String p() {
        return this.typeCase_ == 4 ? (String) this.type_ : "";
    }

    public final int r() {
        int i11 = this.typeCase_;
        if (i11 == 0) {
            return 4;
        }
        if (i11 == 2) {
            return 1;
        }
        if (i11 != 3) {
            return i11 != 4 ? 0 : 3;
        }
        return 2;
    }

    public final boolean s() {
        return this.typeCase_ == 4;
    }

    public final boolean t() {
        return this.typeCase_ == 2;
    }

    public final boolean u() {
        return this.typeCase_ == 3;
    }
}
