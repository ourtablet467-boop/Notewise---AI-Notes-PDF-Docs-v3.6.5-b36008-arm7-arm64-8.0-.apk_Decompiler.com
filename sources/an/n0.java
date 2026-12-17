package an;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class n0 extends k2.a {
    private final long audioRecordingBytes;
    private final long dbBytes;
    private final long imageBytes;
    private final long pdfBytes;
    private final long totalBytes;
    private final long videoBytes;

    public n0(long j11, long j12, long j13, long j14, long j15, long j16) {
        this.dbBytes = j11;
        this.imageBytes = j12;
        this.videoBytes = j13;
        this.pdfBytes = j14;
        this.audioRecordingBytes = j15;
        this.totalBytes = j16;
    }

    public long audioRecordingBytes() {
        return this.audioRecordingBytes;
    }

    public long dbBytes() {
        return this.dbBytes;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n0) {
            n0 n0Var = (n0) obj;
            if (this.dbBytes == n0Var.dbBytes && this.imageBytes == n0Var.imageBytes && this.videoBytes == n0Var.videoBytes && this.pdfBytes == n0Var.pdfBytes && this.audioRecordingBytes == n0Var.audioRecordingBytes && this.totalBytes == n0Var.totalBytes) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j11 = this.dbBytes;
        long j12 = this.imageBytes;
        long j13 = this.videoBytes;
        long j14 = this.pdfBytes;
        long j15 = this.audioRecordingBytes;
        long j16 = this.totalBytes;
        return Long.hashCode(j16) + df.f.c(df.f.c(df.f.c(df.f.c(Long.hashCode(j11) * 31, 31, j12), 31, j13), 31, j14), 31, j15);
    }

    public long imageBytes() {
        return this.imageBytes;
    }

    public long pdfBytes() {
        return this.pdfBytes;
    }

    public final String toString() {
        Object[] objArr = {Long.valueOf(this.dbBytes), Long.valueOf(this.imageBytes), Long.valueOf(this.videoBytes), Long.valueOf(this.pdfBytes), Long.valueOf(this.audioRecordingBytes), Long.valueOf(this.totalBytes)};
        String[] strArrSplit = "dbBytes;imageBytes;videoBytes;pdfBytes;audioRecordingBytes;totalBytes".length() == 0 ? new String[0] : "dbBytes;imageBytes;videoBytes;pdfBytes;audioRecordingBytes;totalBytes".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(n0.class, sb2, "[");
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            sb2.append(strArrSplit[i11]);
            sb2.append("=");
            sb2.append(objArr[i11]);
            if (i11 != strArrSplit.length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    public long totalBytes() {
        return this.totalBytes;
    }

    public long videoBytes() {
        return this.videoBytes;
    }
}
