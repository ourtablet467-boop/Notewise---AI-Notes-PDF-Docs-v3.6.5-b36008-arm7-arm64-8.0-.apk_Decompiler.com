package va;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Pair;
import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class w0 extends n1 {
    public static final Pair B = new Pair("", 0L);
    public final lo.e0 A;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SharedPreferences f42947e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SharedPreferences f42948f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public j6.d f42949g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final r2.h1 f42950h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ae.s f42951i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f42952j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f42953l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final r2.h1 f42954m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final v0 f42955n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ae.s f42956o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final lo.e0 f42957p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final v0 f42958q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final r2.h1 f42959r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final r2.h1 f42960s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f42961t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final v0 f42962u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final v0 f42963v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final r2.h1 f42964w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ae.s f42965x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ae.s f42966y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final r2.h1 f42967z;

    public w0(h1 h1Var) {
        super(h1Var);
        this.f42954m = new r2.h1(this, "session_timeout", com.huawei.hms.network.ai.a0.f11187f);
        this.f42955n = new v0(this, "start_new_session", true);
        this.f42959r = new r2.h1(this, "last_pause_time", 0L);
        this.f42960s = new r2.h1(this, "session_id", 0L);
        this.f42956o = new ae.s(this, "non_personalized_ads");
        this.f42957p = new lo.e0(this, "last_received_uri_timestamps_by_source");
        this.f42958q = new v0(this, "allow_remote_dynamite", false);
        this.f42950h = new r2.h1(this, "first_open_time", 0L);
        p9.e0.d("app_install_time");
        this.f42951i = new ae.s(this, "app_instance_id");
        this.f42962u = new v0(this, "app_backgrounded", false);
        this.f42963v = new v0(this, "deep_link_retrieval_complete", false);
        this.f42964w = new r2.h1(this, "deep_link_retrieval_attempts", 0L);
        this.f42965x = new ae.s(this, "firebase_feature_rollouts");
        this.f42966y = new ae.s(this, "deferred_attribution_cache");
        this.f42967z = new r2.h1(this, "deferred_attribution_cache_timestamp", 0L);
        this.A = new lo.e0(this, "default_event_parameters");
    }

    @Override // va.n1
    public final boolean G() {
        return true;
    }

    public final SharedPreferences J() {
        F();
        H();
        p9.e0.g(this.f42947e);
        return this.f42947e;
    }

    public final SharedPreferences K() {
        F();
        H();
        if (this.f42948f == null) {
            h1 h1Var = (h1) this.f21090c;
            String strValueOf = String.valueOf(h1Var.f42613b.getPackageName());
            o0 o0Var = h1Var.f42618g;
            h1.m(o0Var);
            m0 m0Var = o0Var.f42765p;
            String strConcat = strValueOf.concat("_preferences");
            m0Var.b(strConcat, "Default prefs file");
            this.f42948f = h1Var.f42613b.getSharedPreferences(strConcat, 0);
        }
        return this.f42948f;
    }

    public final SparseArray L() {
        Bundle bundleJ = this.f42957p.J();
        int[] intArray = bundleJ.getIntArray("uriSources");
        long[] longArray = bundleJ.getLongArray("uriTimestamps");
        if (intArray == null || longArray == null) {
            return new SparseArray();
        }
        if (intArray.length != longArray.length) {
            o0 o0Var = ((h1) this.f21090c).f42618g;
            h1.m(o0Var);
            o0Var.f42758h.a("Trigger URI source and timestamp array lengths do not match");
            return new SparseArray();
        }
        SparseArray sparseArray = new SparseArray();
        for (int i11 = 0; i11 < intArray.length; i11++) {
            sparseArray.put(intArray[i11], Long.valueOf(longArray[i11]));
        }
        return sparseArray;
    }

    public final s1 M() {
        F();
        return s1.c(J().getInt("consent_source", 100), J().getString("consent_settings", "G1"));
    }

    public final void N(boolean z5) {
        F();
        o0 o0Var = ((h1) this.f21090c).f42618g;
        h1.m(o0Var);
        o0Var.f42765p.b(Boolean.valueOf(z5), "App measurement setting deferred collection");
        SharedPreferences.Editor editorEdit = J().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z5);
        editorEdit.apply();
    }

    public final boolean O(long j11) {
        return j11 - this.f42954m.g() > this.f42959r.g();
    }
}
