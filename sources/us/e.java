package us;

import com.google.protobuf.e2;
import com.google.protobuf.h0;
import com.google.protobuf.k0;
import com.google.protobuf.l0;
import com.google.protobuf.x1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends l0 implements x1 {
    private static final e DEFAULT_INSTANCE;
    private static volatile e2 PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 1;
    private int type_;

    static {
        e eVar = new e();
        DEFAULT_INSTANCE = eVar;
        l0.registerDefaultInstance(e.class, eVar);
    }

    public static void l(e eVar, c cVar) {
        eVar.getClass();
        eVar.type_ = cVar.getNumber();
    }

    public static d n() {
        return (d) DEFAULT_INSTANCE.createBuilder();
    }

    public static e o(byte[] bArr) {
        return (e) l0.parseFrom(DEFAULT_INSTANCE, bArr);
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
                return l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f", new Object[]{"type_"});
            case 3:
                return new e();
            case 4:
                return new d(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (e.class) {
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

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final c m() {
        c cVar;
        switch (this.type_) {
            case 0:
                cVar = c.PREMIUM_FEATURE_TYPE_UNKNOWN;
                break;
            case 1:
                cVar = c.PREMIUM_FEATURE_TYPE_AI_IMAGE_BACKGROUND_REMOVAL;
                break;
            case 2:
                cVar = c.PREMIUM_FEATURE_TYPE_MANY_PAGES;
                break;
            case 3:
                cVar = c.PREMIUM_FEATURE_TYPE_MANY_NOTES;
                break;
            case 4:
                cVar = c.PREMIUM_FEATURE_TYPE_HOLD_TO_DRAW;
                break;
            case 5:
                cVar = c.PREMIUM_FEATURE_TYPE_SCRIBBLE_TO_ERASE;
                break;
            case 6:
                cVar = c.PREMIUM_FEATURE_TYPE_IMPORT_INTO_EXISTING_NOTE;
                break;
            case 7:
                cVar = c.PREMIUM_FEATURE_TYPE_SHARE_NOTE;
                break;
            case 8:
                cVar = c.PREMIUM_FEATURE_TYPE_BULK_EXPORT;
                break;
            case 9:
                cVar = c.PREMIUM_FEATURE_TYPE_RULER;
                break;
            case 10:
                cVar = c.PREMIUM_FEATURE_TYPE_IMPORT_MORE_FORMATS;
                break;
            case 11:
                cVar = c.PREMIUM_FEATURE_TYPE_EXPORT_NO_WATERMARK;
                break;
            case 12:
                cVar = c.PREMIUM_FEATURE_TYPE_ADVANCED_NOTEWISE_AI;
                break;
            case 13:
                cVar = c.PREMIUM_FEATURE_TYPE_AI_INSIGHT;
                break;
            case 14:
                cVar = c.PREMIUM_FEATURE_TYPE_OCR;
                break;
            case 15:
                cVar = c.PREMIUM_FEATURE_TYPE_VIDEO_WIDGET;
                break;
            default:
                cVar = null;
                break;
        }
        if (cVar == null) {
            cVar = c.UNRECOGNIZED;
        }
        return cVar;
    }
}
