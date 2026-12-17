package h5;

import android.content.Context;
import android.content.Intent;
import java.io.File;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f21846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f21847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q5.b f21848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f2.d f21849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f21850e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f21851f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final y f21852g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Executor f21853h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Executor f21854i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Intent f21855j;
    public final boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f21856l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Set f21857m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f21858n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final File f21859o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Callable f21860p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final List f21861q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final List f21862r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f21863s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final p5.b f21864t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final t40.i f21865u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f21866v;

    public c(Context context, String str, q5.b bVar, f2.d migrationContainer, List list, boolean z5, y journalMode, Executor queryExecutor, Executor transactionExecutor, Intent intent, boolean z11, boolean z12, Set set, String str2, File file, Callable callable, List typeConverters, List autoMigrationSpecs, boolean z13, p5.b bVar2, t40.i iVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(migrationContainer, "migrationContainer");
        Intrinsics.checkNotNullParameter(journalMode, "journalMode");
        Intrinsics.checkNotNullParameter(queryExecutor, "queryExecutor");
        Intrinsics.checkNotNullParameter(transactionExecutor, "transactionExecutor");
        Intrinsics.checkNotNullParameter(typeConverters, "typeConverters");
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        this.f21846a = context;
        this.f21847b = str;
        this.f21848c = bVar;
        this.f21849d = migrationContainer;
        this.f21850e = list;
        this.f21851f = z5;
        this.f21852g = journalMode;
        this.f21853h = queryExecutor;
        this.f21854i = transactionExecutor;
        this.f21855j = intent;
        this.k = z11;
        this.f21856l = z12;
        this.f21857m = set;
        this.f21858n = str2;
        this.f21859o = file;
        this.f21860p = callable;
        this.f21861q = typeConverters;
        this.f21862r = autoMigrationSpecs;
        this.f21863s = z13;
        this.f21864t = bVar2;
        this.f21865u = iVar;
        this.f21866v = true;
    }
}
