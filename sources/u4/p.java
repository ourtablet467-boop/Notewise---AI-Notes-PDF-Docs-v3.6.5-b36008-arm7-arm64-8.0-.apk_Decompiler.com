package u4;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import na.ag;
import na.rc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f40904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x4.h f40905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b8.n f40906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Activity f40907d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f40908e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final bx.f f40909f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f40910g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o40.l f40911h;

    public p(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f40904a = context;
        this.f40905b = new x4.h(this, new l(this, 0));
        this.f40906c = new b8.n(context);
        for (Object obj : j50.k.d(new p6.g(13), context)) {
            if (((Context) obj) instanceof Activity) {
                this.f40907d = (Activity) obj;
                this.f40909f = new bx.f(4, this, false);
                this.f40910g = true;
                t0 t0Var = this.f40905b.f44998r;
                t0Var.a(new d0(t0Var));
                this.f40905b.f44998r.a(new c(this.f40904a));
                this.f40911h = rc.b(new l(this, 1));
            }
        }
        obj = null;
        this.f40907d = (Activity) obj;
        this.f40909f = new bx.f(4, this, false);
        this.f40910g = true;
        t0 t0Var2 = this.f40905b.f44998r;
        t0Var2.a(new d0(t0Var2));
        this.f40905b.f44998r.a(new c(this.f40904a));
        this.f40911h = rc.b(new l(this, 1));
    }

    public final void a(o listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        x4.h hVar = this.f40905b;
        hVar.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        hVar.f44995o.add(listener);
        p40.h hVar2 = hVar.f44987f;
        if (!hVar2.isEmpty()) {
            j jVar = (j) hVar2.last();
            listener.a(hVar.f44982a, jVar.f40877c, jVar.f40883i.a());
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final int b() {
        p40.h hVar = this.f40905b.f44987f;
        int i11 = 0;
        if (hVar != null && hVar.isEmpty()) {
            return 0;
        }
        Iterator it = hVar.iterator();
        while (true) {
            while (true) {
                if (!it.hasNext()) {
                    return i11;
                }
                if (!(((j) it.next()).f40877c instanceof c0)) {
                    i11++;
                    if (i11 < 0) {
                        throw new ArithmeticException("Count overflow has happened.");
                    }
                }
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 4, instructions: 4 */
    public final void c(int i11, Bundle from) {
        int i12;
        h0 h0Var;
        Bundle source;
        x4.h hVar = this.f40905b;
        a0 a0Var = hVar.f44987f.isEmpty() ? hVar.f44984c : ((j) hVar.f44987f.last()).f40877c;
        if (a0Var == null) {
            throw new IllegalStateException("No current destination found. Ensure a navigation graph has been set for NavController " + this + '.');
        }
        h hVarD = a0Var.d(i11);
        if (hVarD != null) {
            h0Var = hVarD.f40856b;
            i12 = hVarD.f40855a;
            Bundle from2 = hVarD.f40857c;
            if (from2 != null) {
                p40.a0.a();
                source = ag.a((o40.h[]) Arrays.copyOf(new o40.h[0], 0));
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(from2, "from");
                source.putAll(from2);
            } else {
                source = null;
            }
        } else {
            i12 = i11;
            h0Var = null;
            source = null;
        }
        if (from != null) {
            if (source == null) {
                p40.a0.a();
                source = ag.a((o40.h[]) Arrays.copyOf(new o40.h[0], 0));
                Intrinsics.checkNotNullParameter(source, "source");
            }
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(from, "from");
            source.putAll(from);
        }
        if (i12 == 0 && h0Var != null) {
            boolean z5 = h0Var.f40861d;
            int i13 = h0Var.f40860c;
            if (i13 != -1) {
                if (i13 != -1 && hVar.l(i13, z5, false)) {
                    hVar.b();
                }
                return;
            }
        }
        if (i12 == 0) {
            throw new IllegalArgumentException("Destination id == 0 can only be used in conjunction with a valid navOptions.popUpTo");
        }
        a0 a0VarC = hVar.c(i12, null);
        if (a0VarC != null) {
            hVar.k(a0VarC, source, h0Var);
            return;
        }
        int i14 = a0.f40826g;
        b8.n nVar = this.f40906c;
        String strA = y.a(nVar, i12);
        if (hVarD == null) {
            throw new IllegalArgumentException("Navigation action/destination " + strA + " cannot be found from the current destination " + a0Var);
        }
        StringBuilder sbO = df.f.o("Navigation destination ", strA, " referenced from action ");
        sbO.append(y.a(nVar, i11));
        sbO.append(" cannot be found from the current destination ");
        sbO.append(a0Var);
        throw new IllegalArgumentException(sbO.toString().toString());
    }

    public final boolean d() {
        Bundle from;
        Intent intent;
        if (b() != 1) {
            return e();
        }
        Activity activity = this.f40907d;
        Bundle extras = (activity == null || (intent = activity.getIntent()) == null) ? null : intent.getExtras();
        int[] intArray = extras != null ? extras.getIntArray("android-support-nav:controller:deepLinkIds") : null;
        x4.h hVar = this.f40905b;
        int i11 = 0;
        if (intArray == null) {
            a0 a0VarF = hVar.f();
            Intrinsics.checkNotNull(a0VarF);
            int i12 = a0VarF.f40828c.f19933a;
            for (c0 c0Var = a0VarF.f40829d; c0Var != null; c0Var = c0Var.f40829d) {
                g5.b bVar = c0Var.f40828c;
                if (c0Var.f40837h.f5455b != i12) {
                    p40.a0.a();
                    Bundle source = ag.a((o40.h[]) Arrays.copyOf(new o40.h[0], 0));
                    Intrinsics.checkNotNullParameter(source, "source");
                    if (activity != null) {
                        Intrinsics.checkNotNull(activity);
                        if (activity.getIntent() != null) {
                            Intrinsics.checkNotNull(activity);
                            if (activity.getIntent().getData() != null) {
                                Intrinsics.checkNotNull(activity);
                                Intent value = activity.getIntent();
                                Intrinsics.checkNotNullExpressionValue(value, "getIntent(...)");
                                Intrinsics.checkNotNullParameter("android-support-nav:controller:deepLinkIntent", SubscriberAttributeKt.JSON_NAME_KEY);
                                Intrinsics.checkNotNullParameter(value, "value");
                                source.putParcelable("android-support-nav:controller:deepLinkIntent", value);
                                c0 c0VarI = hVar.i();
                                Intrinsics.checkNotNull(activity);
                                Intent intent2 = activity.getIntent();
                                Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
                                Intrinsics.checkNotNullParameter(intent2, "intent");
                                z zVarL = c0VarI.l(new ko.h(intent2.getData(), intent2.getAction(), intent2.getType(), 18), c0VarI);
                                if ((zVarL != null ? zVarL.f40970c : null) != null && (from = zVarL.f40969b.a(zVarL.f40970c)) != null) {
                                    Intrinsics.checkNotNullParameter(from, "from");
                                    source.putAll(from);
                                }
                            }
                        }
                    }
                    pf.q qVar = new pf.q(this);
                    int i13 = bVar.f19933a;
                    ArrayList arrayList = (ArrayList) qVar.f35401g;
                    arrayList.clear();
                    arrayList.add(new x(i13, null));
                    if (((c0) qVar.f35400f) != null) {
                        qVar.x();
                    }
                    ((Intent) qVar.f35399e).putExtra("android-support-nav:controller:deepLinkExtras", source);
                    qVar.h().b();
                    if (activity != null) {
                        activity.finish();
                    }
                    return true;
                }
                i12 = bVar.f19933a;
            }
        } else if (this.f40908e) {
            Intrinsics.checkNotNull(activity);
            Intent value2 = activity.getIntent();
            Bundle extras2 = value2.getExtras();
            Intrinsics.checkNotNull(extras2);
            int[] intArray2 = extras2.getIntArray("android-support-nav:controller:deepLinkIds");
            Intrinsics.checkNotNull(intArray2);
            ArrayList arrayListZ = p40.i.z(intArray2);
            ArrayList parcelableArrayList = extras2.getParcelableArrayList("android-support-nav:controller:deepLinkArgs");
            if (arrayListZ.size() >= 2) {
                int iIntValue = ((Number) p40.n.p(arrayListZ)).intValue();
                if (parcelableArrayList != null) {
                }
                c0 c0VarG = hVar.g();
                Intrinsics.checkNotNullParameter(c0VarG, "<this>");
                a0 a0VarD = x4.h.d(iIntValue, c0VarG, null, false);
                if (a0VarD instanceof c0) {
                    int i14 = c0.f40836i;
                    iIntValue = oa.r0.a((c0) a0VarD).f40828c.f19933a;
                }
                a0 a0VarF2 = hVar.f();
                if (a0VarF2 != null && iIntValue == a0VarF2.f40828c.f19933a) {
                    pf.q qVar2 = new pf.q(this);
                    p40.a0.a();
                    Bundle source2 = ag.a((o40.h[]) Arrays.copyOf(new o40.h[0], 0));
                    Intrinsics.checkNotNullParameter(source2, "source");
                    Intrinsics.checkNotNull(value2);
                    Intrinsics.checkNotNullParameter("android-support-nav:controller:deepLinkIntent", SubscriberAttributeKt.JSON_NAME_KEY);
                    Intrinsics.checkNotNullParameter(value2, "value");
                    source2.putParcelable("android-support-nav:controller:deepLinkIntent", value2);
                    Bundle from2 = extras2.getBundle("android-support-nav:controller:deepLinkExtras");
                    if (from2 != null) {
                        Intrinsics.checkNotNullParameter(from2, "from");
                        source2.putAll(from2);
                    }
                    ((Intent) qVar2.f35399e).putExtra("android-support-nav:controller:deepLinkExtras", source2);
                    int size = arrayListZ.size();
                    int i15 = 0;
                    while (i15 < size) {
                        Object obj = arrayListZ.get(i15);
                        i15++;
                        int i16 = i11 + 1;
                        if (i11 < 0) {
                            p40.m.k();
                            throw null;
                        }
                        ((ArrayList) qVar2.f35401g).add(new x(((Number) obj).intValue(), parcelableArrayList != null ? (Bundle) parcelableArrayList.get(i11) : null));
                        if (((c0) qVar2.f35400f) != null) {
                            qVar2.x();
                        }
                        i11 = i16;
                    }
                    qVar2.h().b();
                    activity.finish();
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean e() {
        x4.h hVar = this.f40905b;
        if (hVar.f44987f.isEmpty()) {
            return false;
        }
        a0 a0VarF = hVar.f();
        Intrinsics.checkNotNull(a0VarF);
        return hVar.l(a0VarF.f40828c.f19933a, true, false) && hVar.b();
    }
}
