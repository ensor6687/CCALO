package qe;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class Xr {
    private int UU = 0;
    public final int bU;
    public final String kU;

    public Xr(String str) {
        this.kU = str;
        this.bU = str.length();
    }

    public int hm() {
        char cCharAt = this.kU.charAt(this.UU);
        int i = this.UU;
        this.UU = (i & 1) + (i | 1);
        return (-1) - (((-1) - (((2117875020 | 1360918040) & ((~2117875020) | (~1360918040))) ^ 790707371)) | (65535 - cCharAt));
    }

    public boolean zm() {
        return this.UU < this.bU;
    }
}
