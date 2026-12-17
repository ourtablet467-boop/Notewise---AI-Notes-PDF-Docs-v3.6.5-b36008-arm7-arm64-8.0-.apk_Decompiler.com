package x00;

import io.realm.v1;
import java.util.regex.Pattern;
import r60.u;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f44784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public v1 f44785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f44786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f44787d;

    public final String a(Pattern pattern) {
        i iVar = this.f44784a;
        iVar.f44799h = this.f44787d;
        String strC = iVar.c(pattern);
        this.f44787d = this.f44784a.f44799h;
        return strC;
    }

    public abstract v1 b();

    public final char c() {
        i iVar = this.f44784a;
        iVar.f44799h = this.f44787d;
        return iVar.d();
    }

    public abstract char d();

    public final void e() {
        i iVar = this.f44784a;
        iVar.f44799h = this.f44787d;
        iVar.c(i.f44788l);
        this.f44787d = this.f44784a.f44799h;
    }

    public final u f(String str) {
        this.f44784a.getClass();
        return new u(str);
    }
}
