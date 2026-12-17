package dl;

import java.time.Instant;
import java.util.Locale;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import na.sc;
import o40.w;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f17022a = new o();

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final Object a(e eVar, String str, String str2, String str3, String str4, String str5, v40.c cVar) {
        n nVar;
        h10.i iVar;
        b10.a aVar;
        h10.i iVar2;
        if (cVar instanceof n) {
            nVar = (n) cVar;
            int i11 = nVar.f17021g;
            if ((i11 & IntCompanionObject.MIN_VALUE) != 0) {
                nVar.f17021g = i11 - IntCompanionObject.MIN_VALUE;
            } else {
                nVar = new n(this, cVar);
            }
        } else {
            nVar = new n(this, cVar);
        }
        Object obj = nVar.f17019e;
        u40.a aVar2 = u40.a.f40975b;
        int i12 = nVar.f17021g;
        if (i12 == 0) {
            sc.b(obj);
            String upperCase = str.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            int iHashCode = upperCase.hashCode();
            h10.i iVar3 = h10.i.INFO;
            switch (iHashCode) {
                case 2251950:
                    upperCase.equals("INFO");
                    break;
                case 2656902:
                    iVar = !upperCase.equals("WARN") ? iVar3 : h10.i.WARN;
                    break;
                case 64921139:
                    if (upperCase.equals("DEBUG")) {
                        iVar = h10.i.DEBUG;
                    }
                    break;
                case 66247144:
                    if (upperCase.equals("ERROR")) {
                        iVar = h10.i.ERROR;
                    }
                    break;
                case 66665700:
                    if (upperCase.equals("FATAL")) {
                        iVar = h10.i.FATAL;
                    }
                    break;
                case 1069090146:
                    if (upperCase.equals("VERBOSE")) {
                        iVar = h10.i.TRACE;
                    }
                    break;
                default:
                    break;
            }
            b10.c cVar2 = new b10.c(0);
            cVar2.e("log.message", str2);
            cVar2.e("log.level", str);
            if (str3 != null) {
                cVar2.e("exception.type", str3);
            }
            if (str4 != null) {
                cVar2.e("exception.message", str4);
            }
            if (str5 != null) {
                cVar2.e("exception.stacktrace", str5);
            }
            b10.a aVarB = cVar2.b();
            nVar.f17016b = str2;
            nVar.f17017c = iVar;
            nVar.f17018d = aVarB;
            nVar.f17021g = 1;
            j jVar = (j) eVar;
            jVar.getClass();
            Object objD = j.d(jVar, nVar);
            if (objD == aVar2) {
                return aVar2;
            }
            h10.i iVar4 = iVar;
            obj = objD;
            aVar = aVarB;
            iVar2 = iVar4;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = nVar.f17018d;
            iVar2 = nVar.f17017c;
            str2 = nVar.f17016b;
            sc.b(obj);
        }
        h10.e eVar2 = (h10.e) obj;
        eVar2.f(aVar);
        eVar2.d(iVar2);
        eVar2.a(str2);
        eVar2.e(Instant.now());
        eVar2.b();
        return w.f31517a;
    }
}
