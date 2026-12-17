package jw;

import android.net.Uri;
import ym.g;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements g.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f25326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f25327c;

    public /* synthetic */ c(d dVar, int i11) {
        this.f25326b = i11;
        this.f25327c = dVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // g.b
    public void onActivityResult(Object obj) {
        Uri uri = (Uri) obj;
        switch (this.f25326b) {
            case 0:
                d dVar = this.f25327c;
                dVar.I0.q0();
                dVar.G0.m0(uri, dVar.H0, dVar.I0, g.INSERT_ITEM_SOURCE_SKETCH_TOOL_DETAILS_WIDGET);
                dVar.F0();
                break;
            default:
                d dVar2 = this.f25327c;
                dVar2.I0.q0();
                dVar2.G0.m0(uri, dVar2.H0, dVar2.I0, g.INSERT_ITEM_SOURCE_SKETCH_TOOL_DETAILS_WIDGET);
                dVar2.F0();
                break;
        }
    }
}
