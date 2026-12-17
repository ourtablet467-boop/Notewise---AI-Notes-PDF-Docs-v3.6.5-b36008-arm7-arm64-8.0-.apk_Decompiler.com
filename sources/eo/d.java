package eo;

import java.util.Locale;
import oa.bc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f18168d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f18169e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final px.d f18170f;

    public d(String str, String str2, String str3, Integer num, long j11, px.d dVar) {
        this.f18165a = str;
        this.f18166b = str2;
        this.f18167c = str3;
        this.f18168d = num;
        this.f18169e = j11;
        this.f18170f = dVar;
    }

    public final String toString() {
        return String.format(Locale.getDefault(), "RMLocalOcrQueue [%s]: note-%s, pdf-%s, page-%d", bc.i(this.f18170f), this.f18166b, this.f18167c, this.f18168d);
    }
}
