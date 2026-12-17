package a9;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.huawei.hms.push.constant.RemoteMessageConst;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t8.i f222c;

    public /* synthetic */ h(long j11, t8.i iVar) {
        this.f221b = j11;
        this.f222c = iVar;
    }

    @Override // a9.j, t30.a, q8.e
    public final Object apply(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.f221b));
        t8.i iVar = this.f222c;
        String str = iVar.f40154a;
        q8.d dVar = iVar.f40156c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(d9.a.a(dVar))}) < 1) {
            contentValues.put("backend_name", iVar.f40154a);
            contentValues.put(RemoteMessageConst.Notification.PRIORITY, Integer.valueOf(d9.a.a(dVar)));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }
}
