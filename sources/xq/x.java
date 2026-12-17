package xq;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.pairip.VMRunner;
import com.yygg.note.app.note.NoteActivity;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class x extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ NoteActivity f45551b;

    public /* synthetic */ x(NoteActivity noteActivity, int i11) {
        this.f45550a = i11;
        this.f45551b = noteActivity;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        VMRunner.invoke("WsmHtxKMqbeYXK9m", new Object[]{this, context, intent});
    }
}
