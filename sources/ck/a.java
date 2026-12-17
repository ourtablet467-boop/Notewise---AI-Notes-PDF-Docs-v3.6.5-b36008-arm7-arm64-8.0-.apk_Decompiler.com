package ck;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    private Float accuracy;

    /* JADX INFO: renamed from: bg, reason: collision with root package name */
    private Boolean f4282bg;
    private Double lat;
    private Double log;
    private Long timeStamp;
    private Integer type;

    public final Float getAccuracy() {
        return this.accuracy;
    }

    public final Boolean getBg() {
        return this.f4282bg;
    }

    public final Double getLat() {
        return this.lat;
    }

    public final Double getLog() {
        return this.log;
    }

    public final Long getTimeStamp() {
        return this.timeStamp;
    }

    public final Integer getType() {
        return this.type;
    }

    public final void setAccuracy(Float f10) {
        this.accuracy = f10;
    }

    public final void setBg(Boolean bool) {
        this.f4282bg = bool;
    }

    public final void setLat(Double d11) {
        this.lat = d11;
    }

    public final void setLog(Double d11) {
        this.log = d11;
    }

    public final void setTimeStamp(Long l11) {
        this.timeStamp = l11;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public String toString() {
        return "LocationPoint{lat=" + this.lat + ", log=" + this.log + ", accuracy=" + this.accuracy + ", type=" + this.type + ", bg=" + this.f4282bg + ", timeStamp=" + this.timeStamp + '}';
    }
}
