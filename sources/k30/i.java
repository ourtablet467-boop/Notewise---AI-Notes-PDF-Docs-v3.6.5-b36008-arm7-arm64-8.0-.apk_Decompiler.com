package k30;

import b3.i1;
import c30.n;
import io.ably.lib.rest.Auth;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f25779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Logger f25780d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f25781a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f25782b;

    static {
        i1 i1VarA = c30.d.a();
        f25779c = new a(new c30.c(), new c30.d((c30.b) i1VarA.f2197d, (g) i1VarA.f2198e, i1VarA.f2196c), g.f25777a, 2000);
        f25780d = Logger.getLogger(i.class.getName());
    }

    public i(ArrayList arrayList) {
        n[] nVarArrValues = n.values();
        if (nVarArrValues.length <= 0) {
            this.f25782b = arrayList;
        } else {
            n nVar = nVarArrValues[0];
            c30.d.a();
            throw null;
        }
    }

    public final List a(g30.b bVar, u20.a aVar) {
        Logger logger;
        int i11;
        String str = bVar.f19863b;
        n nVar = bVar.f19866e;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f25782b;
        int size = arrayList2.size();
        int i12 = 0;
        int i13 = 0;
        while (true) {
            logger = f25780d;
            if (i13 >= size) {
                break;
            }
            Object obj = arrayList2.get(i13);
            i13++;
            a aVar2 = (a) obj;
            c30.c cVar = aVar2.f25766a;
            c30.b bVar2 = aVar2.f25767b.f3971a;
            char cCharAt = Auth.WILDCARD_CLIENTID.charAt(i12);
            ArrayList arrayList3 = arrayList2;
            if (cCharAt == '*' || cCharAt == '?') {
                StringBuilder sb2 = new StringBuilder();
                char cCharAt2 = Auth.WILDCARD_CLIENTID.charAt(0);
                if (cCharAt2 == '*' || cCharAt2 == '?') {
                    if (cCharAt2 == '*') {
                        sb2.append(".*");
                    } else {
                        sb2.append(".");
                    }
                    i11 = -1;
                } else {
                    i11 = 0;
                }
                if (i11 != -1) {
                    sb2.append(Pattern.quote(Auth.WILDCARD_CLIENTID.substring(i11)));
                }
                Pattern.compile(sb2.toString());
            }
            if (((e30.b) bVar2).a(bVar)) {
                arrayList.add(aVar2);
            } else {
                logger.log(Level.WARNING, "View aggregation " + e30.a.a(bVar2) + " is incompatible with instrument " + str + " of type " + nVar);
            }
            size = size;
            arrayList2 = arrayList3;
            i12 = 0;
        }
        if (!arrayList.isEmpty()) {
            return Collections.unmodifiableList(arrayList);
        }
        a aVar3 = (a) this.f25781a.get(nVar);
        Objects.requireNonNull(aVar3);
        c30.b bVar3 = aVar3.f25767b.f3971a;
        if (!((e30.b) bVar3).a(bVar)) {
            logger.log(Level.WARNING, "Instrument default aggregation " + e30.a.a(bVar3) + " is incompatible with instrument " + str + " of type " + nVar);
            aVar3 = f25779c;
        }
        bVar.f19868g.getClass();
        return Collections.singletonList(aVar3);
    }
}
