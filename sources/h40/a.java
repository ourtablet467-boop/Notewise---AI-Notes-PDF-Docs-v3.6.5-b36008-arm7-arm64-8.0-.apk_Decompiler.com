package h40;

import java.io.File;
import java.io.FileFilter;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements FileFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Pattern f21801a;

    public a(Pattern pattern) {
        this.f21801a = pattern;
    }

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        return this.f21801a.matcher(file.getName()).matches();
    }
}
