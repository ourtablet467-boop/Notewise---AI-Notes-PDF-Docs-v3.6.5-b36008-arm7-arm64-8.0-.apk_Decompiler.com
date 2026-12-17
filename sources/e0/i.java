package e0;

import android.view.ViewGroup;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f17456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f17457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f17458d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m f17459e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public HashMap f17460f;

    public i() {
        l lVar = new l();
        lVar.f17511a = 0;
        lVar.f17512b = 0;
        lVar.f17513c = 1.0f;
        lVar.f17514d = Float.NaN;
        this.f17456b = lVar;
        k kVar = new k();
        kVar.f17502a = -1;
        kVar.f17503b = 0;
        kVar.f17504c = -1;
        kVar.f17505d = Float.NaN;
        kVar.f17506e = Float.NaN;
        kVar.f17507f = Float.NaN;
        kVar.f17508g = -1;
        kVar.f17509h = null;
        kVar.f17510i = -1;
        this.f17457c = kVar;
        j jVar = new j();
        jVar.f17462a = false;
        jVar.f17468d = -1;
        jVar.f17470e = -1;
        jVar.f17472f = -1.0f;
        jVar.f17474g = true;
        jVar.f17476h = -1;
        jVar.f17478i = -1;
        jVar.f17480j = -1;
        jVar.k = -1;
        jVar.f17482l = -1;
        jVar.f17484m = -1;
        jVar.f17486n = -1;
        jVar.f17488o = -1;
        jVar.f17490p = -1;
        jVar.f17491q = -1;
        jVar.f17492r = -1;
        jVar.f17493s = -1;
        jVar.f17494t = -1;
        jVar.f17495u = -1;
        jVar.f17496v = -1;
        jVar.f17497w = 0.5f;
        jVar.f17498x = 0.5f;
        jVar.f17499y = null;
        jVar.f17500z = -1;
        jVar.A = 0;
        jVar.B = 0.0f;
        jVar.C = -1;
        jVar.D = -1;
        jVar.E = -1;
        jVar.F = 0;
        jVar.G = 0;
        jVar.H = 0;
        jVar.I = 0;
        jVar.J = 0;
        jVar.K = 0;
        jVar.L = 0;
        jVar.M = IntCompanionObject.MIN_VALUE;
        jVar.N = IntCompanionObject.MIN_VALUE;
        jVar.O = IntCompanionObject.MIN_VALUE;
        jVar.P = IntCompanionObject.MIN_VALUE;
        jVar.Q = IntCompanionObject.MIN_VALUE;
        jVar.R = IntCompanionObject.MIN_VALUE;
        jVar.S = IntCompanionObject.MIN_VALUE;
        jVar.T = -1.0f;
        jVar.U = -1.0f;
        jVar.V = 0;
        jVar.W = 0;
        jVar.X = 0;
        jVar.Y = 0;
        jVar.Z = 0;
        jVar.f17463a0 = 0;
        jVar.f17465b0 = 0;
        jVar.f17467c0 = 0;
        jVar.f17469d0 = 1.0f;
        jVar.f17471e0 = 1.0f;
        jVar.f17473f0 = -1;
        jVar.f17475g0 = 0;
        jVar.f17477h0 = -1;
        jVar.f17483l0 = false;
        jVar.f17485m0 = false;
        jVar.f17487n0 = true;
        jVar.f17489o0 = 0;
        this.f17458d = jVar;
        m mVar = new m();
        mVar.f17516a = 0.0f;
        mVar.f17517b = 0.0f;
        mVar.f17518c = 0.0f;
        mVar.f17519d = 1.0f;
        mVar.f17520e = 1.0f;
        mVar.f17521f = Float.NaN;
        mVar.f17522g = Float.NaN;
        mVar.f17523h = -1;
        mVar.f17524i = 0.0f;
        mVar.f17525j = 0.0f;
        mVar.k = 0.0f;
        mVar.f17526l = false;
        mVar.f17527m = 0.0f;
        this.f17459e = mVar;
        this.f17460f = new HashMap();
    }

    public final void a(d dVar) {
        j jVar = this.f17458d;
        dVar.f17396e = jVar.f17476h;
        dVar.f17398f = jVar.f17478i;
        dVar.f17400g = jVar.f17480j;
        dVar.f17402h = jVar.k;
        dVar.f17404i = jVar.f17482l;
        dVar.f17406j = jVar.f17484m;
        dVar.k = jVar.f17486n;
        dVar.f17408l = jVar.f17488o;
        dVar.f17410m = jVar.f17490p;
        dVar.f17412n = jVar.f17491q;
        dVar.f17414o = jVar.f17492r;
        dVar.f17420s = jVar.f17493s;
        dVar.f17421t = jVar.f17494t;
        dVar.f17422u = jVar.f17495u;
        dVar.f17423v = jVar.f17496v;
        ((ViewGroup.MarginLayoutParams) dVar).leftMargin = jVar.F;
        ((ViewGroup.MarginLayoutParams) dVar).rightMargin = jVar.G;
        ((ViewGroup.MarginLayoutParams) dVar).topMargin = jVar.H;
        ((ViewGroup.MarginLayoutParams) dVar).bottomMargin = jVar.I;
        dVar.A = jVar.R;
        dVar.B = jVar.Q;
        dVar.f17425x = jVar.N;
        dVar.f17427z = jVar.P;
        dVar.E = jVar.f17497w;
        dVar.F = jVar.f17498x;
        dVar.f17416p = jVar.f17500z;
        dVar.f17418q = jVar.A;
        dVar.f17419r = jVar.B;
        dVar.G = jVar.f17499y;
        dVar.T = jVar.C;
        dVar.U = jVar.D;
        dVar.I = jVar.T;
        dVar.H = jVar.U;
        dVar.K = jVar.W;
        dVar.J = jVar.V;
        dVar.W = jVar.f17483l0;
        dVar.X = jVar.f17485m0;
        dVar.L = jVar.X;
        dVar.M = jVar.Y;
        dVar.P = jVar.Z;
        dVar.Q = jVar.f17463a0;
        dVar.N = jVar.f17465b0;
        dVar.O = jVar.f17467c0;
        dVar.R = jVar.f17469d0;
        dVar.S = jVar.f17471e0;
        dVar.V = jVar.E;
        dVar.f17392c = jVar.f17472f;
        dVar.f17388a = jVar.f17468d;
        dVar.f17390b = jVar.f17470e;
        ((ViewGroup.MarginLayoutParams) dVar).width = jVar.f17464b;
        ((ViewGroup.MarginLayoutParams) dVar).height = jVar.f17466c;
        String str = jVar.k0;
        if (str != null) {
            dVar.Y = str;
        }
        dVar.Z = jVar.f17489o0;
        dVar.setMarginStart(jVar.K);
        dVar.setMarginEnd(jVar.J);
        dVar.a();
    }

    public final Object clone() {
        i iVar = new i();
        j jVar = iVar.f17458d;
        jVar.getClass();
        j jVar2 = this.f17458d;
        jVar.f17462a = jVar2.f17462a;
        jVar.f17464b = jVar2.f17464b;
        jVar.f17466c = jVar2.f17466c;
        jVar.f17468d = jVar2.f17468d;
        jVar.f17470e = jVar2.f17470e;
        jVar.f17472f = jVar2.f17472f;
        jVar.f17474g = jVar2.f17474g;
        jVar.f17476h = jVar2.f17476h;
        jVar.f17478i = jVar2.f17478i;
        jVar.f17480j = jVar2.f17480j;
        jVar.k = jVar2.k;
        jVar.f17482l = jVar2.f17482l;
        jVar.f17484m = jVar2.f17484m;
        jVar.f17486n = jVar2.f17486n;
        jVar.f17488o = jVar2.f17488o;
        jVar.f17490p = jVar2.f17490p;
        jVar.f17491q = jVar2.f17491q;
        jVar.f17492r = jVar2.f17492r;
        jVar.f17493s = jVar2.f17493s;
        jVar.f17494t = jVar2.f17494t;
        jVar.f17495u = jVar2.f17495u;
        jVar.f17496v = jVar2.f17496v;
        jVar.f17497w = jVar2.f17497w;
        jVar.f17498x = jVar2.f17498x;
        jVar.f17499y = jVar2.f17499y;
        jVar.f17500z = jVar2.f17500z;
        jVar.A = jVar2.A;
        jVar.B = jVar2.B;
        jVar.C = jVar2.C;
        jVar.D = jVar2.D;
        jVar.E = jVar2.E;
        jVar.F = jVar2.F;
        jVar.G = jVar2.G;
        jVar.H = jVar2.H;
        jVar.I = jVar2.I;
        jVar.J = jVar2.J;
        jVar.K = jVar2.K;
        jVar.L = jVar2.L;
        jVar.M = jVar2.M;
        jVar.N = jVar2.N;
        jVar.O = jVar2.O;
        jVar.P = jVar2.P;
        jVar.Q = jVar2.Q;
        jVar.R = jVar2.R;
        jVar.S = jVar2.S;
        jVar.T = jVar2.T;
        jVar.U = jVar2.U;
        jVar.V = jVar2.V;
        jVar.W = jVar2.W;
        jVar.X = jVar2.X;
        jVar.Y = jVar2.Y;
        jVar.Z = jVar2.Z;
        jVar.f17463a0 = jVar2.f17463a0;
        jVar.f17465b0 = jVar2.f17465b0;
        jVar.f17467c0 = jVar2.f17467c0;
        jVar.f17469d0 = jVar2.f17469d0;
        jVar.f17471e0 = jVar2.f17471e0;
        jVar.f17473f0 = jVar2.f17473f0;
        jVar.f17475g0 = jVar2.f17475g0;
        jVar.f17477h0 = jVar2.f17477h0;
        jVar.k0 = jVar2.k0;
        int[] iArr = jVar2.f17479i0;
        if (iArr == null || jVar2.f17481j0 != null) {
            jVar.f17479i0 = null;
        } else {
            jVar.f17479i0 = Arrays.copyOf(iArr, iArr.length);
        }
        jVar.f17481j0 = jVar2.f17481j0;
        jVar.f17483l0 = jVar2.f17483l0;
        jVar.f17485m0 = jVar2.f17485m0;
        jVar.f17487n0 = jVar2.f17487n0;
        jVar.f17489o0 = jVar2.f17489o0;
        k kVar = iVar.f17457c;
        kVar.getClass();
        k kVar2 = this.f17457c;
        kVar2.getClass();
        kVar.f17502a = kVar2.f17502a;
        kVar.f17504c = kVar2.f17504c;
        kVar.f17506e = kVar2.f17506e;
        kVar.f17505d = kVar2.f17505d;
        l lVar = this.f17456b;
        int i11 = lVar.f17511a;
        l lVar2 = iVar.f17456b;
        lVar2.f17511a = i11;
        lVar2.f17513c = lVar.f17513c;
        lVar2.f17514d = lVar.f17514d;
        lVar2.f17512b = lVar.f17512b;
        m mVar = iVar.f17459e;
        mVar.getClass();
        m mVar2 = this.f17459e;
        mVar2.getClass();
        mVar.f17516a = mVar2.f17516a;
        mVar.f17517b = mVar2.f17517b;
        mVar.f17518c = mVar2.f17518c;
        mVar.f17519d = mVar2.f17519d;
        mVar.f17520e = mVar2.f17520e;
        mVar.f17521f = mVar2.f17521f;
        mVar.f17522g = mVar2.f17522g;
        mVar.f17523h = mVar2.f17523h;
        mVar.f17524i = mVar2.f17524i;
        mVar.f17525j = mVar2.f17525j;
        mVar.k = mVar2.k;
        mVar.f17526l = mVar2.f17526l;
        mVar.f17527m = mVar2.f17527m;
        iVar.f17455a = this.f17455a;
        return iVar;
    }
}
