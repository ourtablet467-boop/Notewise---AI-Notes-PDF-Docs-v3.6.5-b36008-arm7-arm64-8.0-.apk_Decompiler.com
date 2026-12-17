package r5;

import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteQuery;
import com.google.firebase.firestore.FirebaseFirestore;
import kotlin.jvm.internal.Intrinsics;
import re.g0;
import re.h0;
import te.c0;
import we.k;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements d50.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f37679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f37680c;

    public /* synthetic */ a(Object obj, int i11) {
        this.f37679b = i11;
        this.f37680c = obj;
    }

    @Override // d50.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.f37679b) {
            case 0:
                q5.e eVar = (q5.e) this.f37680c;
                SQLiteQuery sQLiteQuery = (SQLiteQuery) obj4;
                Intrinsics.checkNotNull(sQLiteQuery);
                eVar.i(new i(sQLiteQuery));
                return new SQLiteCursor((SQLiteCursorDriver) obj2, (String) obj3, sQLiteQuery);
            default:
                h0 h0Var = (h0) this.f37680c;
                k kVar = (k) obj;
                FirebaseFirestore firebaseFirestore = h0Var.f38104d;
                c0 c0Var = h0Var.f38103c;
                boolean z5 = c0Var.f40275e;
                ie.d dVar = c0Var.f40276f;
                return new re.g(new g0(firebaseFirestore, kVar.f44214a, kVar, z5, dVar.f23347b.a(kVar.f44214a)), (re.f) obj2, ((Integer) obj3).intValue(), ((Integer) obj4).intValue());
        }
    }
}
